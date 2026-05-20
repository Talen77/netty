package com.talen.protocol;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * 业务消息基类，维护消息类型常量与类型 → Class 映射，供 {@link MessageCodecSharable} 反序列化。
 */
public abstract class Message implements Serializable {

    private static final long serialVersionUID = 1L;

    public static final int LoginRequestMessage = 0;
    public static final int LoginResponseMessage = 1;
    public static final int ChatRequestMessage = 2;
    public static final int ChatResponseMessage = 3;
    public static final int GroupCreateRequestMessage = 4;
    public static final int GroupCreateResponseMessage = 5;
    public static final int GroupJoinRequestMessage = 6;
    public static final int GroupJoinResponseMessage = 7;
    public static final int GroupQuitRequestMessage = 8;
    public static final int GroupQuitResponseMessage = 9;
    public static final int GroupChatRequestMessage = 10;
    public static final int GroupChatResponseMessage = 11;
    public static final int GroupMembersRequestMessage = 12;
    public static final int GroupMembersResponseMessage = 13;
    public static final int PingMessage = 14;
    public static final int PongMessage = 15;

    private static final Map<Integer, Class<? extends Message>> MESSAGE_CLASSES = new HashMap<>();

    static {
        MESSAGE_CLASSES.put(LoginRequestMessage, com.talen.protocol.LoginRequestMessage.class);
        MESSAGE_CLASSES.put(LoginResponseMessage, com.talen.message.GroupQuitResponseMessage.LoginResponseMessage.class);
        MESSAGE_CLASSES.put(ChatRequestMessage, com.talen.message.ChatRequestMessage.class);
        MESSAGE_CLASSES.put(ChatResponseMessage, com.talen.message.ChatResponseMessage.class);
        MESSAGE_CLASSES.put(GroupCreateRequestMessage, com.talen.message.GroupCreateRequestMessage.class);
        MESSAGE_CLASSES.put(GroupCreateResponseMessage, com.talen.message.GroupCreateResponseMessage.class);
        MESSAGE_CLASSES.put(GroupJoinRequestMessage, com.talen.message.GroupJoinRequestMessage.class);
        MESSAGE_CLASSES.put(GroupJoinResponseMessage, com.talen.message.GroupJoinResponseMessage.class);
        MESSAGE_CLASSES.put(GroupQuitRequestMessage, com.talen.message.GroupQuitRequestMessage.class);
        MESSAGE_CLASSES.put(GroupQuitResponseMessage, com.talen.message.GroupQuitResponseMessage.class);
        MESSAGE_CLASSES.put(GroupChatRequestMessage, com.talen.message.GroupChatRequestMessage.class);
        MESSAGE_CLASSES.put(GroupChatResponseMessage, com.talen.message.GroupChatResponseMessage.class);
        MESSAGE_CLASSES.put(GroupMembersRequestMessage, com.talen.message.GroupMembersRequestMessage.class);
        MESSAGE_CLASSES.put(GroupMembersResponseMessage, com.talen.message.GroupMembersResponseMessage.class);
        MESSAGE_CLASSES.put(PingMessage, com.talen.message.GroupQuitResponseMessage.PingMessage.class);
        MESSAGE_CLASSES.put(PongMessage, com.talen.message.GroupQuitResponseMessage.PongMessage.class);
    }

    private int sequenceId;

    public static Class<? extends Message> getMessageClass(int messageType) {
        return MESSAGE_CLASSES.get(messageType);
    }

    public int getSequenceId() {
        return sequenceId;
    }

    public void setSequenceId(int sequenceId) {
        this.sequenceId = sequenceId;
    }

    public abstract int getMessageType();
}
