package com.talen.advance.c2;

import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.*;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import io.netty.handler.codec.http.*;
import io.netty.handler.logging.LogLevel;
import io.netty.handler.logging.LoggingHandler;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.LoggerFactory;

import static io.netty.handler.codec.http.HttpHeaderNames.CONTENT_LENGTH;

/** 匿名 Handler 内勿引用 Lombok 生成的 private static log，易触发 synthetic 与增量编译不一致。 */
@Slf4j
public class TestHttp {
    public static void main(String[] args) {
        NioEventLoopGroup boss = new NioEventLoopGroup();
        NioEventLoopGroup worker = new NioEventLoopGroup();
        try {
            ServerBootstrap serverBootstrap = new ServerBootstrap();
            serverBootstrap.channel(NioServerSocketChannel.class);
            serverBootstrap.group(boss, worker);
            serverBootstrap.childHandler(new ChannelInitializer<SocketChannel>() {
                @Override
                protected void initChannel(SocketChannel ch) throws Exception {
                    ch.pipeline().addLast(new LoggingHandler(LogLevel.DEBUG));

                    // Http 协议 比 Redis 复杂度多，但 Http 编解码器已经被 Netty 实现好，只需要简单配置，一行代码搞定
                    ch.pipeline().addLast(new HttpServerCodec());// Codec 代表 解码 + 编码

//                    ch.pipeline().addLast(new ChannelInboundHandlerAdapter() {
//                        @Override
//                        public void channelRead(ChannelHandlerContext ctx, Object msg) throws Exception {
//                            log.debug("{}", msg.getClass());
//                            if (msg instanceof HttpRequest) {
//                                // 请求行，请求头
//
//                            } else if (msg instanceof HttpContent) {
//                                //请求体
//
//                            }
//                        }
//                    });

                    // SimpleChannelInboundHandler 可以根据消息的类型进行区分，选择性处理
                    ch.pipeline().addLast(new SimpleChannelInboundHandler<HttpRequest>() {
                        @Override
                        protected void channelRead0(ChannelHandlerContext ctx, HttpRequest msg) throws Exception {
                            // 获取请求（此处勿用外层 log，避免 access$0 NoSuchMethodError）
                            LoggerFactory.getLogger(TestHttp.class).debug(msg.uri());

                            // 返回响应
                            DefaultFullHttpResponse response =
                                    new DefaultFullHttpResponse(msg.protocolVersion(), HttpResponseStatus.OK);

                            byte[] bytes = "<h1>Hello, world!</h1>".getBytes();

                            // 加一个响应头，告诉浏览器响应有多长，别让浏览器一直转
                            response.headers().setInt(CONTENT_LENGTH, bytes.length);

                            // content 类型就是一个 ByteBuf
                            response.content().writeBytes(bytes);

                            // 写回响应，写回 channel
                            ctx.writeAndFlush(response);
                        }
                    });

                }
            });
            ChannelFuture channelFuture = serverBootstrap.bind(8080).sync();
            channelFuture.channel().closeFuture().sync();
        } catch (InterruptedException e) {
            log.error("server error", e);
        } finally {
            boss.shutdownGracefully();
            worker.shutdownGracefully();
        }
    }
}
