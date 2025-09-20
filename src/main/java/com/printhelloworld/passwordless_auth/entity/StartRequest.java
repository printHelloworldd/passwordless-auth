package com.printhelloworld.passwordless_auth.entity;

import lombok.Data;

@Data
public class StartRequest {
    private Long userId;
    private String username;
    private String email;
}
