package com.printhelloworld.passwordless_auth.entity;

import lombok.Data;

@Data
public class RelyingParty {
    private String name;
    private String id;

    public RelyingParty(String name, String id) {
        this.name = name;
        this.id = id;
    }
}
