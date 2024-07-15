package org.nomis.central.service;

import jakarta.mail.MessagingException;
import org.nomis.central.controller.vm.LoginVM;
import org.nomis.central.controller.vm.ManagedUserVM;
import org.nomis.central.domain.dto.ApiResponse;
import org.nomis.central.domain.dto.AuthenticationResponse;
import org.nomis.central.domain.dto.ChangePasswordRequest;
import org.nomis.central.domain.dto.UserResponse;
import org.springframework.stereotype.Service;

import java.security.Principal;
import java.util.UUID;

@Service
public interface UserService {


    ApiResponse register(ManagedUserVM managedUserVM) throws MessagingException;

    AuthenticationResponse authenticate(LoginVM loginVM);

    void verifyAccount(String token) throws MessagingException;

    ApiResponse findByUserUuId(UUID userUuId);


    ApiResponse updateUser(UUID userUuId, ManagedUserVM managedUserVM);

    ApiResponse getAllUsers();


    UserResponse getCurrentUserDetails();

    ApiResponse deleteUser(UUID userUuId);

    ApiResponse toggleUserAccountActivation(UUID userId);


    ApiResponse changePassword(ChangePasswordRequest changePasswordRequest, Principal principal);
}
