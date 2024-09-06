package org.nomis.central.service;

import jakarta.mail.MessagingException;
import org.nomis.central.controller.vm.LoginVM;
import org.nomis.central.controller.vm.ManagedUserVM;
import org.nomis.central.domain.dto.*;
import org.nomis.central.domain.entity.User;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public interface UserService {


    ApiResponse register(ManagedUserVM managedUserVM) throws MessagingException;

    AuthenticationResponse authenticate(LoginVM loginVM);

    AuthenticationResponse verifyAccount(String token) throws MessagingException;

    ApiResponse findByUserUuId(UUID userUuId);


    ApiResponse updateUser(UUID userUuId, ManagedUserVM managedUserVM);

    ApiResponse getAllUsers();


    UserResponse getCurrentUserDetails();

    ApiResponse deleteUser(UUID userUuId);

    ApiResponse AccountActivation(UUID userId);


    ApiResponse changePassword(UUID userUuid,ChangePasswordRequest request);

    ApiResponse resetPassword(ForgotPasswordRequest request);

    ApiResponse forgotPassword(EmailRequest request) throws MessagingException;

    ApiResponse enableMfaForCurrentUser();

    AuthenticationResponse verifyMfaToken(String mfaToken);

    Optional<User> getUserWithRoles();

    PageDTO getPageQueryUsers(Pageable pageable);
}
