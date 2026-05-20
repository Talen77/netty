package com.talen.source;

import com.talen.protocol.LoginRequestMessage;
import com.talen.protocol.MessageCodecSharable;
import io.netty.buffer.ByteBuf;
import io.netty.channel.embedded.EmbeddedChannel;
import io.netty.handler.codec.LengthFieldBasedFrameDecoder;
import io.netty.handler.logging.LoggingHandler;

/**
 * 通过 {@link EmbeddedChannel} 验证 {@link MessageCodecSharable} 与粘包拆包。
 */
public class TestMessageCodec {

    public static void main(String[] args) {
        EmbeddedChannel channel = new EmbeddedChannel(
                new LoggingHandler(),
                new LengthFieldBasedFrameDecoder(1024, 12, 4, 0, 0),
                new MessageCodecSharable()
        );

        LoginRequestMessage message = new LoginRequestMessage("zhangsan", "123");
        message.setSequenceId(1);

        channel.writeOutbound(message);
        ByteBuf buf = channel.readOutbound();
        try {
            int total = buf.readableBytes();
            int split = Math.min(100, Math.max(1, total - 1));

            ByteBuf s1 = buf.retainedSlice(buf.readerIndex(), split);
            ByteBuf s2 = buf.retainedSlice(buf.readerIndex() + split, total - split);

            channel.writeInbound(s1);
            channel.writeInbound(s2);

            LoginRequestMessage decoded = channel.readInbound();
            System.out.println("decoded: " + decoded);
        } finally {
            buf.release();
        }
    }
}
