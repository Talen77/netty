package com.talen.message;

import com.talen.protocol.Message;

public class GroupQuitResponseMessage extends Message {

    private static final long serialVersionUID = 1L;

    @Override
    public int getMessageType() {
        return Message.GroupQuitResponseMessage;
    }

    public static class LoginResponseMessage extends Message {

        private static final long serialVersionUID = 1L;

        @Override
        public int getMessageType() {
            return Message.LoginResponseMessage;
        }
    }

    public static class PingMessage extends Message {

        private static final long serialVersionUID = 1L;

        @Override
        public int getMessageType() {
            return Message.PingMessage;
        }
    }

    public static class PongMessage extends Message {

        private static final long serialVersionUID = 1L;

        @Override
        public int getMessageType() {
            return Message.PongMessage;
        }
    }
}
