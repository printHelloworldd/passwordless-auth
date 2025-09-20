package com.printhelloworld.passwordless_auth.entity;

import lombok.Data;

@Data
public class UserInfo {
    private String id;
    private String email;
    private String username;

    public UserInfo(String id, String email, String username) {
        this.id = id;
        this.email = email;
        this.username = username;
    }
}
