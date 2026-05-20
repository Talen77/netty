package com.talen.protocol;

/**
 * 登录请求消息示例。
 */
public class LoginRequestMessage extends Message {

    private static final long serialVersionUID = 1L;

    private final String username;
    private final String password;

    public LoginRequestMessage(String username, String password) {
        this.username = username;
        this.password = password;
    }

    @Override
    public int getMessageType() {
        return Message.LoginRequestMessage;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }


    @Override
    public String toString() {
        return "LoginRequestMessage{username='" + username + "', nickname='}";
    }
}
