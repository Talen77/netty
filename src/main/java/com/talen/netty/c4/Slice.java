package com.talen.netty.c4;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import lombok.extern.slf4j.Slf4j;
import static com.talen.netty.c4.TestByteBuf.log;

@Slf4j
public class Slice {
    public static void main(String[] args) {
        ByteBuf buf = ByteBufAllocator.DEFAULT.buffer(10);
        buf.writeBytes(new byte[]{'a','b','c','d','e','f','g'});
        log(buf);

        // 在切片过程中，没有发生数据复制
        ByteBuf f1 = buf.slice(0, 5);
        f1.retain();// 引用计数 +1
        //'a','b','c','d','e','x'
        ByteBuf f2 = buf.slice(5, 5);
        f2.retain();// 引用计数 +1
        log(f1);
        log(f2);
        //f1.writeByte('x');

        System.out.println("释放原有 ByteBuf 内存");
        buf.release();// 引用计数 -1
        log(f1);

//        f1.setByte(0,'b');
//        log(f1);
//        log(buf);

        f1.release();
        f2.release();
    }
}
