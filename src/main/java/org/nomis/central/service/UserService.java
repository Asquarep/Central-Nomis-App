package org.nomis.central.service;

import jakarta.mail.MessagingException;
import org.nomis.central.dto.ApiResponse;
import org.nomis.central.dto.UserRequest;
import org.nomis.central.dto.AuthenticationResponse;
import org.nomis.central.dto.RegistrationRequest;
import org.springframework.stereotype.Service;

@Service
public interface UserService {


    ApiResponse register(RegistrationRequest request) throws MessagingException;

    AuthenticationResponse authenticate(UserRequest request);

    void activateAccount(String token);

    ApiResponse findByUserUuId(String userUuId);

    ApiResponse updateUser(Long userId, RegistrationRequest request);

    ApiResponse getAllUsers();


}
