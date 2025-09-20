package com.printhelloworld.passwordless_auth;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SignatureException;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PasswordlessAuthApplication {

	public static void main(String[] args) {
		// try {
		// EdwardAlgoExample.main(args);
		// } catch (InvalidKeyException | NoSuchAlgorithmException | SignatureException
		// e) {
		// // TODO Auto-generated catch block
		// e.printStackTrace();
		// }
		SpringApplication.run(PasswordlessAuthApplication.class, args);
	}

}
