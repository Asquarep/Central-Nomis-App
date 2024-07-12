package org.nomis.central.service;

import jakarta.mail.MessagingException;
import org.nomis.central.dto.*;
import org.nomis.central.entity.User;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public interface UserService {


    ApiResponse register(RegistrationRequest request) throws MessagingException;

    AuthenticationResponse authenticate(UserRequest request);

    void activateAccount(String token) throws MessagingException;

    ApiResponse findByUserUuId(UUID userUuId);


    ApiResponse updateUser(UUID userUuId, RegistrationRequest request);

    ApiResponse getAllUsers();


    UserResponse getCurrentUserDetails();

    ApiResponse deleteUser(UUID userUuId);


}
