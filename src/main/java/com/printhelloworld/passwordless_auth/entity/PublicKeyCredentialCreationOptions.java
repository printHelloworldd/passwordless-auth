package com.printhelloworld.passwordless_auth.entity;

import java.util.List;
import lombok.Data;

@Data
public class PublicKeyCredentialCreationOptions {
    private String challenge;
    private RelyingParty rp;
    private UserInfo user;
    private List<PublicKeyParameters> pubKeyCredParams;
    private int timeout;
    private String attestation;
}
