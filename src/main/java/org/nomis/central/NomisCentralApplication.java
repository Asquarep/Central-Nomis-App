package org.nomis.central;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.scheduling.annotation.EnableAsync;

import java.security.SecureRandom;
import java.util.Base64;

@SpringBootApplication
@EnableJpaAuditing
@EnableAsync
public class NomisCentralApplication {

    public static void main(String[] args) {
        SpringApplication.run(NomisCentralApplication.class, args);


//        SecureRandom secureRandom = new SecureRandom(); //creates a secure random number generator
//        byte[] key = new byte[64]; //creates a byte array with the specified number of bytes
//        secureRandom.nextBytes(key); //generates random bytes and places them into the byte array
//        String encodedKey = Base64.getEncoder().encodeToString(key); //encodes the byte array into a string
//
//        System.out.println(encodedKey);
    }

}
