package com.example.shandongapp.model;

/** 本地用户实体，不保存或传递明文密码。 */
public class User {
    private final long id;
    private final String username;

    public User(long id, String username) {
        this.id = id;
        this.username = username;
    }

    public long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }
}
