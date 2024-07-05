package org.nomis.central.service;

import jakarta.mail.MessagingException;
import org.nomis.central.dto.ApiResponse;
import org.nomis.central.dto.UserRequest;
import org.nomis.central.dto.AuthenticationResponse;
import org.nomis.central.dto.RegistrationRequest;
import org.nomis.central.entity.User;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public interface UserService {


    ApiResponse register(RegistrationRequest request) throws MessagingException;

    AuthenticationResponse authenticate(UserRequest request);

    void activateAccount(String token);

    ApiResponse findByUserUuId(String userUuId);

    //ApiResponse updateUser(String userUuid, RegistrationRequest request);
    ApiResponse updateUser(String userUuid,RegistrationRequest request);

    ApiResponse getAllUsers();

    Optional<User> getUserWithRoles();


}
