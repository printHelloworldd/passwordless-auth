package com.printhelloworld.passwordless_auth.entity;

import lombok.Data;

@Data
public class PublicKeyParameters {
    private String type;
    private int alg;

    public PublicKeyParameters(String type, int alg) {
        this.type = type;
        this.alg = alg;
    }
}
