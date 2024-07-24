package org.nomis.central.utils;

import lombok.RequiredArgsConstructor;
import org.nomis.central.domain.entity.Token;
import org.nomis.central.domain.entity.User;
import org.nomis.central.repository.TokenRepository;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;
import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class   TokenGenerator {

    private final TokenRepository tokenRepository;

    public Token generateAndSaveActivationToken(User user) {
        String generateToken = generateActivationCode(4);
        var token = Token.builder()
                .token(generateToken)
                .createdAt(LocalDateTime.now())
                .expiredAt(LocalDateTime.now().plusMinutes(20))
                .user(user)
                .build();
        tokenRepository.save(token);
        return token;
    }



//    public Token generateAndSaveMFAToken(User user, String jwtToken) {
//        String generateToken = generateActivationCode(4);
//        var token = Token.builder()
//                .token(generateToken)
//                .createdAt(LocalDateTime.now())
//                .expiredAt(LocalDateTime.now().plusMinutes(20))
//                .user(user)
//                .jwtToken(jwtToken)
//                .build();
//        tokenRepository.save(token);
//        return token;
//    }

    public String generateActivationCode(int length) {
        String characters = "0123456789";
        StringBuilder codeBuilder = new StringBuilder();
        SecureRandom secureRandom = new SecureRandom();
        for(int i = 0; i < length; i++){
            int randomIndex = secureRandom.nextInt(characters.length());
            codeBuilder.append(characters.charAt(randomIndex));
        }
        return codeBuilder.toString();
    }
}
