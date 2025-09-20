package com.printhelloworld.passwordless_auth.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.printhelloworld.passwordless_auth.entity.PublicKeyCredentialCreationOptions;
import com.printhelloworld.passwordless_auth.entity.PublicKeyParameters;
import com.printhelloworld.passwordless_auth.entity.RelyingParty;
import com.printhelloworld.passwordless_auth.entity.UserInfo;

@Service
public class AuthService {
    private static final Logger logger = LoggerFactory.getLogger(AuthService.class);

    public PublicKeyCredentialCreationOptions startRegitration(Long userId, String email, String username) {
        // 2. Собрать DTO
        PublicKeyCredentialCreationOptions options = new PublicKeyCredentialCreationOptions();
        options.setChallenge(ChallengeGenerator.generateChallenge(32));
        options.setRp(new RelyingParty("My App", "example.com"));
        options.setUser(new UserInfo(userId.toString(), email, username));
        options.setPubKeyCredParams(List.of(new PublicKeyParameters("public-key", -7))); // ES256
        options.setTimeout(60000);
        options.setAttestation("direct");

        // 3. (опционально) сохранить challenge в БД с userId
        // registrationChallengeRepository.save(new RegistrationChallenge(userId,
        // challenge, Instant.now()));

        return options;
    }

}
