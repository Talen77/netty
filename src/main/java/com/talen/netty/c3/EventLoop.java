package com.talen.netty.c3;

import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;

import java.util.concurrent.TimeUnit;


public class EventLoop {
    public static void main(String[] args) {
        // 1. 创建事件循环组
        EventLoopGroup group1 = new NioEventLoopGroup(2);
        //EventLoopGroup group2 = new DefaultEventLoopGroup();
        // 2. 获取下一个事件循环对象
        System.out.println(group1.next());
        System.out.println(group1.next());
        System.out.println(group1.next());
        System.out.println(group1.next());

        // 3. 执行普通任务
        group1.next().submit(()->{
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("任务1");
        });

        // 4. 执行定时任务
        group1.next().scheduleAtFixedRate(()->{
            System.out.println("ok");
        },0,1, TimeUnit.SECONDS);
    }
}
