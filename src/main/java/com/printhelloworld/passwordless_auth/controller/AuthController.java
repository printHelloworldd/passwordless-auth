package com.printhelloworld.passwordless_auth.controller;

import java.time.Duration;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.printhelloworld.passwordless_auth.entity.PublicKeyCredentialCreationOptions;
import com.printhelloworld.passwordless_auth.entity.StartRequest;
import com.printhelloworld.passwordless_auth.service.AuthService;
import com.printhelloworld.passwordless_auth.service.ChallengeGenerator;

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.Refill;

@RestController("restAuthController")
@RequestMapping("api/v1/auth")
public class AuthController {
    private final AuthService authService;
    private final Bucket bucket;
    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

    public AuthController(AuthService authService) {
        this.authService = authService;
        Bandwidth limit = Bandwidth.classic(10, Refill.greedy(3, Duration.ofMinutes(1)));
        this.bucket = Bucket.builder()
                .addLimit(limit)
                .build();
    }

    @PostMapping("/register/start")
    public ResponseEntity<PublicKeyCredentialCreationOptions> startUserRegistration(@RequestBody StartRequest request) {
        if (bucket.tryConsume(1)) {
            long startTime = System.currentTimeMillis();
            long duration = System.currentTimeMillis() - startTime;

            logger.info("REST: Returned challenge for {} мс", duration);

            return ResponseEntity
                    .ok(authService.startRegitration(request.getUserId(), request.getEmail(), request.getUsername()));
        } else {
            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).build();
        }
    }

    @PostMapping("/register/finish")
    public ResponseEntity<String> finishUserRegistration() {
        if (bucket.tryConsume(1)) {
            long startTime = System.currentTimeMillis();
            long duration = System.currentTimeMillis() - startTime;

            logger.info("REST: Returned challenge for {} мс", duration);

            return ResponseEntity.ok(ChallengeGenerator.generateChallenge(32));
        } else {
            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).build();
        }
    }
}
