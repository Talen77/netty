package com.talen.netty.c3;

import io.netty.channel.EventLoop;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.util.concurrent.DefaultEventExecutor;
import io.netty.util.concurrent.DefaultPromise;
import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.ExecutionException;
@Slf4j
public class NettyPromise {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        // 1. 准备 EventLoop 对象
        EventLoop eventLoop = new NioEventLoopGroup().next();
        // 2. 可以主动创建 Promise 对象,本质是一个结果容器
        DefaultPromise<Integer> promise = new DefaultPromise<Integer>(eventLoop);

        new Thread(()->{
            // 3. 任意一个线程执行计算，计算完毕像 promise 填充结果
            log.debug("开始计算");
            try {
                int i = 1/0;
                Thread.sleep(1000);
                promise.setSuccess(80);
            } catch (InterruptedException e) {
                e.printStackTrace();
                promise.setFailure(e);// 将异常结果作为参数传入 promise
            }
        }).start();

        // 4. 接受结果的线程
        log.debug("等待结果");
        log.debug("结果是 {}",promise.get());
    }
}
