package com.talen.netty.c3;

import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.handler.codec.string.StringDecoder;
import io.netty.handler.codec.string.StringEncoder;
import io.netty.handler.logging.LogLevel;
import io.netty.handler.logging.LoggingHandler;
import lombok.extern.slf4j.Slf4j;

import java.net.InetSocketAddress;
import java.util.Scanner;

@Slf4j
public class CloseFutureClient {
    public static void main(String[] args) throws InterruptedException {
        NioEventLoopGroup group = new NioEventLoopGroup();
        ChannelFuture channelFuture = new Bootstrap()
                .group(group)
                .channel(NioSocketChannel.class)
                .handler(new ChannelInitializer<Channel>() {
                    @Override
                    protected void initChannel(Channel ch) throws Exception {
                        // 出站先经 StringEncoder 得到 ByteBuf，LoggingHandler 才会打 hex 块
//                        ch.pipeline().addLast(new LoggingHandler(LogLevel.DEBUG));
                        ch.pipeline().addLast(new StringEncoder());
                    }
                })
                .connect(new InetSocketAddress("127.0.0.1", 8080));
        System.out.println(channelFuture.getClass());
        Channel channel = channelFuture.sync().channel();
        log.debug("{}",channel);
        new Thread(()->{
            Scanner scanner = new Scanner(System.in);
            while(true){
                String line = scanner.nextLine();
                if(line.equals("q")){
                    channel.close();// close 异步操作 1s 之后才真正关闭
                    //log.debug("处理关闭后的操作");// 不能在这里善后
                    break;
                }
                channel.writeAndFlush(line);
            }
        },"input").start();

        // 获取 CloseFuture 对象，1）同步处理关闭；2）异步处理关闭
        ChannelFuture closeFuture = channel.closeFuture();
//        System.out.println("waiting for close");
//        closeFuture.sync();
//        log.debug("处理关闭后的操作");
        closeFuture.addListener((ChannelFutureListener) future -> {// ChannelFutureListener 是单抽象方法，可以简化为 lamda 表达式
                log.debug("处理关闭后的操作");
                group.shutdownGracefully();//
        });
    }
}
