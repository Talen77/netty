package com.talen.message;

import com.talen.protocol.Message;

public class GroupCreateRequestMessage extends Message {

    private static final long serialVersionUID = 1L;

    @Override
    public int getMessageType() {
        return Message.GroupCreateRequestMessage;
    }
}
