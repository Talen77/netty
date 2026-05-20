package com.talen.source;

import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import io.netty.handler.logging.LoggingHandler;

public class TestBacklogServer {
    public static void main(String[] args) {
        new ServerBootstrap()
                .group(new NioEventLoopGroup())
                .option(ChannelOption.SO_BACKLOG,2)
                // 全连接队列满了，但要注意，netty 的处理连接能力很强，来一个就会 accept() 一次，仅当 accept 处理不了才会加入全连接队列。
                // 所以不能说开三个客户端就让 netty 触发全连接队列已满的报错
                // 真正调用 accept 方法是在 EventLoop 里，我们只需找到对应的源码加上断点，不让他 accept，就能触发全连接队列满。
                .channel(NioServerSocketChannel.class)
                .childHandler(new ChannelInitializer<SocketChannel>() {
                    @Override
                    protected void initChannel(SocketChannel ch) throws Exception {
                        ch.pipeline().addLast(new LoggingHandler());
                    }
                }).bind(8080);
    }
}
