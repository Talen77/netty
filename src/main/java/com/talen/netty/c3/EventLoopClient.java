package com.talen.netty.c3;

import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.handler.codec.string.StringEncoder;
import lombok.extern.slf4j.Slf4j;

import java.net.InetSocketAddress;

@Slf4j
public class EventLoopClient {
    public static void main(String[] args) throws InterruptedException {
        // 2. 带有 Future，Promise 的类型都是和异步方法配套使用，用来处理结果
        ChannelFuture channelFuture = new Bootstrap()
                .group(new NioEventLoopGroup())
                .channel(NioSocketChannel.class)
                .handler(new ChannelInitializer<NioSocketChannel>() {
                    // 连接建立后被调用
                    @Override
                    protected void initChannel(NioSocketChannel nioSocketChannel) throws Exception {
                        nioSocketChannel.pipeline().addLast(new StringEncoder());
                    }
                })
                // 1. 连接到服务器
                // 异步非阻塞，main 发起了调用，真正执行 connect 的是 NioEventLoopGroup 中的一个 nio 线程
                .connect(new InetSocketAddress("localhost", 8080));// 1s 后建立好
        /*// 2.1 使用 sync 方法同步处理结果,谁发起的调用谁来等结果
        channelFuture.sync(); // 阻塞住当前线程，直到 nio 线程连接建立完毕
        // 没有 sync，main 无阻塞的向下执行获取 channel
        Channel channel = channelFuture.channel();
        log.debug("{}",channel);
        // 2. 向服务器发送数据
        channel.writeAndFlush("hello,world");*/

        // 2.2 使用 addListener（回调对象） 方法异步处理结果，发起调用的线程把活全交给另一个线程处理
        channelFuture.addListener(new ChannelFutureListener() {
            @Override
            // 在 nio 线程建立好之后，会调用 operationComplete
            public void operationComplete(ChannelFuture channelFuture) throws Exception {
                Channel channel = channelFuture.channel();
                log.debug("{}",channel);
                channel.writeAndFlush("hello,world");
            }
        });
    }
}
