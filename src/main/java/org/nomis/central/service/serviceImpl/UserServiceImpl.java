package org.nomis.central.service.serviceImpl;

import jakarta.mail.MessagingException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.nomis.central.controller.vm.LoginVM;
import org.nomis.central.controller.vm.ManagedUserVM;
import org.nomis.central.domain.dto.*;
import org.nomis.central.domain.entity.ApplicationUserOrganisationUnit;
import org.nomis.central.domain.entity.Role;
import org.nomis.central.domain.entity.Token;
import org.nomis.central.domain.entity.User;
import org.nomis.central.security.UserPrincipal;
import org.nomis.central.service.email.EMAILTemplateName;
import org.nomis.central.service.email.EmailServiceImpl;
import org.nomis.central.exception.*;
import org.nomis.central.domain.mapper.ApiMapper;
import org.nomis.central.repository.*;
import org.nomis.central.security.JwtService;
import org.nomis.central.security.SecurityUtils;
import org.nomis.central.service.UserService;

import org.nomis.central.utils.TokenGenerator;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


import java.security.Principal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;


@Service
@Slf4j
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final OrganisationUnitRepository organisationUnitRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final TokenRepository tokenRepository;
    private final EmailServiceImpl emailService;
    private final TokenGenerator tokenGenerator;
    private final ApiMapper apiMapper;
    private final ApplicationUserOrganisationUnitRepository applicationUserOrganisationUnitRepository;
    private final ApplicationUserRoleRepository applicationUserRoleRepository;


    @Override
    public ApiResponse register(ManagedUserVM request) throws MessagingException {
        checkUserInfoByEmail(request);
        // Find the roles by their names
        Set<Role> roles = assignRolesToUser(request);

        // Find the organization by its name
        organisationUnitRepository.findById(request.getOrganisationId())
                .orElseThrow(() -> new EntityNotFoundException("Error: Organization is not found."));

        var user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .password(passwordEncoder.encode(request.getPassword()))
                .phoneNumber(request.getPhoneNumber())
                .email(request.getEmail())
                .accountLocked(false)
                .enabled(false)
                .currentOrganisationUnitId(request.getOrganisationId())
                .roles(roles)// Set the roles
                .build();

        User savedUser = userRepository.save(user);

        AssignUserToOrganisation(request, savedUser);

        UserResponse userResponse = apiMapper.mapUserToResponse(savedUser);

        // TODO sendValidationEmail(user);
        sendValidationEmail(savedUser);

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.ACCEPTED.value()))
                .message("User registered successfully")
                .data(userResponse)
                .build();
    }

    private void checkUserInfoByEmail(RegistrationRequest request) {
        var userOptional = userRepository.findByEmail(request.getEmail());
        log.info("User found: {}", userOptional);

        userOptional.ifPresent(user -> {
            throw new EntityAlreadyExistException("user already exist ");
        });
    }

    @NotNull
    private Set<Role> assignRolesToUser(RegistrationRequest request) {
        Set<Role> roles = request.getRoles().stream()
                .map(role -> roleRepository.findByCode(role)
                        .orElseThrow(() -> new EntityNotFoundException("Error: Role code is not found:" + role)))
                .collect(Collectors.toSet());
        log.info("Roles found: {}", roles);
        return roles;
    }


    @Override
    public UserResponse getCurrentUserDetails() {
        User user = getCurrentLoggedInUser();

        return apiMapper.mapUserToResponse(user);
    }

    private User getCurrentLoggedInUser() {
        String currentUsername = SecurityUtils.getCurrentUserLogin()
                .orElseThrow(() -> new UsernameNotFoundException("Current user login not found"));
        log.info("Current user login: {}", currentUsername);

        User user = userRepository.findByEmailWithRoles(currentUsername)
                .orElseThrow(() -> new EntityNotFoundException("User not found for email: " + currentUsername));
        return user;
    }

    @Transactional
    public ApiResponse deleteUser(UUID userUuId) {
        User user = checkUserInfoByUuid(userUuId);

        tokenRepository.deleteByUserId(user.getId());

        // Delete ApplicationUserOrganisationUnit entries related to the user
        applicationUserOrganisationUnitRepository.deleteByUserId(user.getId());

        // Hypothetical method to delete roles associated with the user
        deleteUserRoles(user);

        // Delete the user
        userRepository.delete(user);

        log.info("User and all related entities deleted successfully: {}", userUuId);

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.OK.value()))
                .message("User deleted successfully")
                .build();
    }


    private void deleteUserRoles(User user) {
        // Clear the roles associated with the user
        user.getRoles().clear();
        // Save the user to persist changes
        userRepository.save(user);
    }


    @Override
    @Transactional
    public ApiResponse updateUser(UUID userUuId, ManagedUserVM request) {
        User user = checkUserInfoByUuid(userUuId);
        String password = user.getPassword();

        // Delete existing roles and ApplicationUserOrganisationUnit entries
        applicationUserRoleRepository.deleteByUserId(user.getId());
        applicationUserOrganisationUnitRepository.deleteByUserId(user.getId());

        // Update user details
        BeanUtils.copyProperties(request, user);

        //if update password then encode new password
        if (!StringUtils.isEmpty(request.getPassword())) {
            user.setPassword(passwordEncoder.encode(request.getPassword()));
        }else {
            user.setPassword(password);
        }
        // Update roles based on the provided names
        user.setRoles(assignRolesToUser(request));

        // Save the user to update roles and details
        User savedUser = userRepository.save(user);
        AssignUserToOrganisation(request, savedUser);

        UserResponse userResponse = apiMapper.mapUserToResponse(user);

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.ACCEPTED.value()))
                .message("User updated successfully")
                .data(userResponse)
                .build();
    }

    private User checkUserInfoByUuid(UUID userUuId) {
        User user = userRepository.findByUserUuid(userUuId)
                .orElseThrow(() -> new EntityNotFoundException("User not found with userUuId: " + userUuId));
        return user;
    }

    // Save all ApplicationUserOrganisationUnits to the repository
    private void AssignUserToOrganisation(RegistrationRequest request, User user) {
        // Create and save new ApplicationUserOrganisationUnit entries
        Set<ApplicationUserOrganisationUnit> appUserOrgUnits = request.getOrganisationIds().stream()
                .map(orgUnitId -> {
                    ApplicationUserOrganisationUnit appUserOrgUnit = new ApplicationUserOrganisationUnit();
                    appUserOrgUnit.setOrganisationUnitId(orgUnitId);
                    appUserOrgUnit.setUserId(user.getId());
                    return appUserOrgUnit;
                })
                .collect(Collectors.toSet());
        applicationUserOrganisationUnitRepository.saveAll(appUserOrgUnits);
    }


    @Override
    public ApiResponse findByUserUuId(UUID userUuId) {

        User user = userRepository.findByUserUuid(userUuId)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
        log.info("User found: {}", user);

        UserResponse userResponse = apiMapper.mapUserToResponse(user);
        log.info("User response: {}", userResponse);


        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.OK.value()))
                .message("User found")
                .data(userResponse)
                .build();

    }



    @Override
    public ApiResponse getAllUsers() {

        List<User> users = userRepository.findAll();
        log.info("Users found: {}", users);

        if (users.isEmpty()){
            throw  new EntityNotFoundException("No users found");
        }
        List<UserResponse> userResponses = users.stream()
                .map(apiMapper::mapUserToResponse)
                .collect(Collectors.toList());

        log.info("Users response: {}", userResponses);

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.OK.value()))
                .message("Users retrieved successfully")
                .data(userResponses)
                .build();
    }


    @Override
    public AuthenticationResponse authenticate(LoginVM loginVM) {
        var auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginVM.getEmail(),
                        loginVM.getPassword()
                )
        );
        var claims = new HashMap<String, Object>();
        UserDetails user = (UserDetails) auth.getPrincipal();
//        claims.put("fullName", user.getFullName());
        var jwtToken = jwtService.generateToken(claims, user);

        return AuthenticationResponse.builder()
                .token(jwtToken)
                .build();
    }




    @Override
    @Transactional
    public void verifyAccount(String token) {

        Token savedToken = tokenRepository.findByToken(token).orElseThrow( ()->
                new EntityNotFoundException("Invalid Token"));
        // if token is expired
        if(LocalDateTime.now().isAfter(savedToken.getExpiredAt())){
           // sendValidationEmail(savedToken.getUser());
            throw  new EntityNotFoundException("token has expired. A new token has been sent to the same email address");
        }
        var user = userRepository.findById(savedToken.getUser().getId()).orElseThrow(
                ()-> new EntityNotFoundException("user Not found"));
        user.setEnabled(true);
        userRepository.save(user);
        savedToken.setValidatedAt(LocalDateTime.now());
        tokenRepository.save(savedToken);

    }


    private void sendValidationEmail(User user) throws MessagingException {
        var newToken = tokenGenerator.generateAndSaveActivationToken(user);
        //send email

        emailService.sendEmail(
                user.getEmail(),
                user.getFullName(),
                EMAILTemplateName.ACTIVATE_ACCOUNT,
                (String) newToken,
                "Account_Activation"
        );
    }


    @Transactional
    public ApiResponse AccountActivation(UUID userId) {

        return userRepository.findByUserUuid(userId).map(user -> {
            user.setArchived(user.getArchived() == 0 ? 1 : 0);
            userRepository.save(user);
            String message = user.getArchived() == 1 ? "account activated." : "account deactivated.";

            return ApiResponse.builder()
                    .statusCode(String.valueOf(HttpStatus.OK.value()))
                    .message(message)
                    .build();

        }).orElse(
                ApiResponse.builder()
                        .statusCode(String.valueOf(HttpStatus.NOT_FOUND.value()))
                        .message("User not found.")
                        .build()
                );
    }

    @Override
    public ApiResponse changePassword(UUID userUuid,ChangePasswordRequest request) {

        User currentLoggedInUser = getCurrentLoggedInUser();
        log.info("Current logged in user: {}", currentLoggedInUser);

        if(!currentLoggedInUser.getUserUuid().equals(userUuid)){
            log.info("Current logged in userid: {} {}", currentLoggedInUser.getUserUuid() , userUuid);
            throw new IllegalArgumentException("Current logged in user does not have the right permissions to update this user's password.");
        }

        // Check if the current password is correct
        if (!passwordEncoder.matches(request.getCurrentPassword(), currentLoggedInUser.getPassword())) {
            throw new EntityNotFoundException("Current password entered does not match saved password.");
        }

        // Check if the new passwords match
        if (!request.getNewPassword().equals(request.getConfirmPassword())) {
            throw new EntityNotFoundException("New passwords do not match");
        }

        // Update password
        currentLoggedInUser.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(currentLoggedInUser);

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.OK.value()))
                .message("Password changed successfully")
                .build();
    }


    @Override
    public  ApiResponse forgotPassword(String email) throws MessagingException {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        var token = tokenGenerator.generateAndSaveActivationToken(user);

        emailService.sendEmail(
                user.getEmail(),
                user.getFullName(),
                EMAILTemplateName.FORGOT_PASSWORD,
                (String) token,
                "Forgot_Password"
        );
        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.OK.value()))
                .message("A password reset token has been sent to  this email")
                .build();
    }

    @Transactional
    @Override
    public ApiResponse resetPassword(ForgotPasswordRequest request) {

        Token savedToken = tokenRepository.findByToken(
                request.getToken()).orElseThrow(() -> new EntityNotFoundException("Invalid Token"));

        if (savedToken.getValidatedAt() != null) {
            throw new IllegalArgumentException("Token has already been used.");
        }

        if (LocalDateTime.now().isAfter(savedToken.getExpiredAt())){
            throw new EntityNotFoundException("Token has expired. A new token has been sent to the same email address.");
        }

        if (!request.getPassword().equals(request.getConfirmPassword())) {
            throw new EntityNotFoundException("New passwords do not match");
        }

        User user = userRepository.findById(
                savedToken.getUser().getId())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        user.setPassword(passwordEncoder.encode(request.getPassword()));

        userRepository.save(user);

        savedToken.setValidatedAt(LocalDateTime.now());

        tokenRepository.save(savedToken);

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.OK.value()))
                .message("Password reset successfully")
                .build();
    }


}
