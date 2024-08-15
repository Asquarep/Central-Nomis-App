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
import org.nomis.central.domain.entity.ApplicationUserCboProject;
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
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import static org.nomis.central.utils.Constants.ACTIVATED;
import static org.nomis.central.utils.Constants.ARCHIVED;
import static org.nomis.central.utils.Constants.DEACTIVATED;
import static org.nomis.central.utils.Constants.UN_ARCHIVED;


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
    private final ApplicationUserCboProjectRepository applicationUserCboProjectRepository;


    @Override
    public ApiResponse register(ManagedUserVM request) throws MessagingException {

        checkUserInfoByEmail(request);

        // Find the roles by their names
        Set<Role> roles = assignRolesToUser(request);

        // Find the organization by its name
//        organisationUnitRepository.findById(request.getOrganisationId())
//                .orElseThrow(() -> new EntityNotFoundException("Error: Organization is not found."));

        var user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .password(passwordEncoder.encode(request.getPassword()))
                .phoneNumber(request.getPhoneNumber())
                .email(request.getEmail())
                .userName(request.getUsername())
                .accountLocked(false)
                .archived(UN_ARCHIVED)
                .verified(false)
                .currentOrganisationUnitId(request.getOrganisationId())
                .roles(roles)
                .build();

        User savedUser = userRepository.save(user);



        //AssignUserToOrganisation(request, savedUser);
        AssignUserToCBOProjects(request,savedUser);

        UserResponse userResponse = apiMapper.mapUserToResponse(savedUser);

        sendEmail(savedUser, EMAILTemplateName.ACTIVATE_ACCOUNT, request.getPassword(), "Account Activation");

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.ACCEPTED.value()))
                .message("User registered successfully")
                .data(userResponse)
                .build();
    }




//    private void checkUserInfoByEmail(String email) {
//        Optional<User> user= userRepository.findByEmail(email);
//        if (user.isPresent()){
//            throw new EntityAlreadyExistException("User already exist");
//        }
////        return user;
//
//    }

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



    public User getCurrentLoggedInUser() {
        String currentUsername = SecurityUtils.getCurrentUserLogin()
                .orElseThrow(() -> new UsernameNotFoundException("Current user login not found"));
        log.info("Current user login: {}", currentUsername);

        return userRepository.findByEmailWithRoles(currentUsername)
                .orElseThrow(() -> new EntityNotFoundException("User not found for email: " + currentUsername));

    }

    @Transactional
    public ApiResponse deleteUser(UUID userUuId) {
        User user = checkUserInfoByUuid(userUuId);
        // Archive the user and revoke roles
        user.setArchived(ARCHIVED);
        user.setVerified(false); // Disable the user

        User saveUser = userRepository.save(user);
        log.info("User {} archived successfully ", saveUser.getFirstName());

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.OK.value()))
                .message("User deleted successfully")
                .build();
    }



    @Override
    @Transactional
    public ApiResponse updateUser(UUID userUuId, ManagedUserVM request) {
        User user = checkUserInfoByUuid(userUuId);
        String password = user.getPassword();

        // Delete existing roles and ApplicationUserOrganisationUnit entries
//        applicationUserRoleRepository.deleteByUserId(user.getId());
//        applicationUserOrganisationUnitRepository.deleteByUserId(user.getId());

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

        //AssignUserToOrganisation(request, savedUser);

        AssignUserToCBOProjects(request,savedUser);

        UserResponse userResponse = apiMapper.mapUserToResponse(user);

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.ACCEPTED.value()))
                .message("User updated successfully")
                .data(userResponse)
                .build();
    }

    private User checkUserInfoByUuid(UUID userUuId) {
        return userRepository.findByUserUuid(userUuId)
                .orElseThrow(() -> new EntityNotFoundException("User not found with userUuId: " + userUuId));

    }

    // Save all ApplicationUserOrganisationUnits to the repository
//    private void AssignUserToOrganisation(RegistrationRequest request, User user) {
//        // Create and save new ApplicationUserOrganisationUnit entries
//        Set<ApplicationUserOrganisationUnit> appUserOrgUnits = request.getOrganisationIds().stream()
//                .map(orgUnitId -> {
//                    ApplicationUserOrganisationUnit appUserOrgUnit = new ApplicationUserOrganisationUnit();
//                    appUserOrgUnit.setOrganisationUnitId(orgUnitId);
//                    appUserOrgUnit.setUserId(user.getId());
//                    return appUserOrgUnit;
//                })
//                .collect(Collectors.toSet());
//        applicationUserOrganisationUnitRepository.saveAll(appUserOrgUnits);
//    }

    private void AssignUserToCBOProjects(RegistrationRequest request, User user) {
        Set<ApplicationUserCboProject> appUserCboProjects = request.getCboProjectIds().stream()
                .map(cboProjectId-> {
                    ApplicationUserCboProject applicationUserCboProject = new ApplicationUserCboProject();
                    applicationUserCboProject.setCboProjectId(cboProjectId);
                    applicationUserCboProject.setApplicationUserId(user.getId());
                    applicationUserCboProject.setApplicationUserByUserId(user);
                    applicationUserCboProject.setApplicationUserByApplicationUserId(user);
                    return applicationUserCboProject;
                })
                .collect(Collectors.toSet());
        user.setApplicationUserCboProjectsById(applicationUserCboProjectRepository.saveAll(appUserCboProjects));
//        applicationUserCboProjectRepository.saveAll(appUserCboProjects);
    }


    @Override
    public ApiResponse findByUserUuId(UUID userUuId) {

        User user = userRepository.findByUserUuid(userUuId)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));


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
//        log.info("Users found: {}", users);

        if (users.isEmpty()){
            throw  new EntityNotFoundException("No users found");
        }
        List<UserResponse> userResponses = users.stream()
                .map(apiMapper::mapUserToResponse)
                .collect(Collectors.toList());

//        log.info("Users response: {}", userResponses);

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.OK.value()))
                .message("Users retrieved successfully")
                .data(userResponses)
                .build();
    }



/*

    @Override
    public AuthenticationResponse authenticate(LoginVM loginVM) {
        // Authenticate the user with the provided email and password
        var auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginVM.getEmail(),
                        loginVM.getPassword()
                )
        );

        var userPrincipal = (UserPrincipal) auth.getPrincipal();
        var user = userPrincipal.getUser();
        if (user.isVerified()){

            var claims = new HashMap<String, Object>();
            var jwtToken = jwtService.generateToken(claims, userPrincipal);

            String mfaToken = tokenGenerator.generateActivationCode(4);
            // Save the generated tokens
            saveToken(mfaToken, jwtToken, user);

            // If MFA is not enabled, proceed to generate a JWT token for the user
            if (user.isMFAEnabled()) {
                try {

                    sendMfaToken(user,mfaToken);

                } catch (MessagingException e) {

                    throw new EntityNotFoundException("Failed to send MFA token");
                }
                return AuthenticationResponse.builder()
                        .token(null) // No JWT token yet since MFA verification is required
                        .MFAEnabled(user.isMFAEnabled())
                        .isVerified(user.isVerified())
                        .build();
            }



            // Return a response with the generated JWT token and indicate that MFA is not enabled
            return AuthenticationResponse.builder()
                    .token(jwtToken)
                    .MFAEnabled(false)
                    .isVerified(user.isVerified())
                    .build();
        } else {
            String verifyToken = tokenGenerator.generateActivationCode(4);

            try {
                sendMfaToken(user,verifyToken);
            } catch (MessagingException e) {
                throw new RuntimeException(e);
            }

            return AuthenticationResponse.builder()
                    .token(null)
                    .MFAEnabled(user.isMFAEnabled())
                    .isVerified(user.isVerified())
                    .build();
        }
    }
*/

    @Override
    public AuthenticationResponse authenticate(LoginVM loginVM) {
        // Authenticate the user with the provided email and password
        var auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginVM.getEmail(),
                        loginVM.getPassword()
                )
        );

        var userPrincipal = (UserPrincipal) auth.getPrincipal();
        var user = userPrincipal.getUser();
        var claims = new HashMap<String, Object>();
        var jwtToken = jwtService.generateToken(claims, userPrincipal);
        boolean shouldSendToken = !user.isVerified() || user.isMFAEnabled();
        try {

            //revokeAllTokensByUser(user);

            sendAndSaveToken(user, shouldSendToken, jwtToken);

        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }



        return AuthenticationResponse.builder()
                .token(shouldSendToken ? null : jwtToken)
                .MFAEnabled(user.isMFAEnabled())
                .isVerified(user.isVerified())
                .build();
    }


//    private void revokeAllTokensByUser(User user){
//        var  validUserTokens = tokenRepository.findAllValidTokenByUser(user.getId());
//        if(validUserTokens.isEmpty())
//            return;;
//
//            validUserTokens.forEach(token -> {
//                token.setExpired(true);
//                token.setRevoked(true);
//            });
//
//            tokenRepository.saveAll(validUserTokens);
//    }



    private void saveUserToken(User user, String jwtToken) {
        Token  token = Token.builder()
                .user(user)
                .createdAt(LocalDateTime.now())
                .expiredAt(LocalDateTime.now().plusMinutes(20))
                .jwtToken(jwtToken)
                .revoked(false)
                .expired(false)
                .build();

        tokenRepository.save(token);
    }

    private void sendAndSaveToken(User user, boolean sendToken, String jwtToken) throws MessagingException {
        if (sendToken) {
            String mfaToken = tokenGenerator.generateActivationCode(4);
            sendMfaToken(user, mfaToken);

            Token token = Token.builder()
                    .jwtToken(jwtToken)
                    .token(mfaToken)
                    .createdAt(LocalDateTime.now())
                    .expiredAt(LocalDateTime.now().plusMinutes(20))
                    .expired(false)
                    .revoked(false)
                    .user(user)
                    .build();

            tokenRepository.save(token);
        }
    }


    private void saveToken(String generatedToken,String jwtToken, User user) {
        var token = new Token();
        token.setToken(generatedToken);
        token.setCreatedAt(LocalDateTime.now());
        token.setExpiredAt(LocalDateTime.now().plusMinutes(20)); // adjust expiration as needed
        token.setUser(user);
        token.setJwtToken(jwtToken);
        tokenRepository.save(token);
    }


    private void sendMfaToken(User user, String mfaToken) throws MessagingException {
        sendMfaToUser(user, EMAILTemplateName.ENABLE_MFA, "Enable MFA", mfaToken);
    }


    private void sendMfaToUser(User user, EMAILTemplateName templateName, String subject, String mfaToken) throws MessagingException {
        emailService.sendMfaTokenEmail(
                user.getEmail(),
                user.getLastName(),
                templateName,
                mfaToken, // Pass the MFA token
                subject
        );
    }


    @Override
    public AuthenticationResponse verifyMfaToken(String mfaToken) {
        log.info("Verifying MFA token: {}", mfaToken);

        Token savedToken = tokenRepository.findByToken(mfaToken)
                .orElseThrow(() -> new EntityNotFoundException("Invalid MFA Token"));


        if (savedToken.getValidatedAt() != null) {
            throw new EntityNotFoundException("Token has already been used.");
        }

        if (savedToken.getExpiredAt().isBefore(LocalDateTime.now())) {
            throw new EntityNotFoundException("Invalid or expired MFA Token");
        }

        // Invalidate the MFA token after use
        savedToken.setValidatedAt(LocalDateTime.now());
        tokenRepository.save(savedToken);


        return AuthenticationResponse.builder()
                .token(savedToken.getJwtToken())
                .MFAEnabled(true)
                .build();
    }

    @Override
    @Transactional
    public Optional<User> getUserWithRoles() {
        return SecurityUtils.getCurrentUserLogin().flatMap(userRepository::findOneWithRoleByUserName);
    }


//    private AuthenticationResponse getAuthResponse(User user, String authToken){
//        if (user.)
//    }




//    @Override
//    public AuthenticationResponse authenticate(LoginVM loginVM) {
//        var auth = authenticationManager.authenticate(
//                new UsernamePasswordAuthenticationToken(
//                        loginVM.getEmail(),
//                        loginVM.getPassword()
//                )
//        );
//
//        var claims = new HashMap<String, Object>();
//        UserDetails user = (UserDetails) auth.getPrincipal();
////        claims.put("fullName", user.getFullName());
//        var jwtToken = jwtService.generateToken(claims, user);
//
//        return AuthenticationResponse.builder()
//                .token(jwtToken)
//                .build();
//    }
//


    @Transactional
    @Override
    public ApiResponse enableMfaForCurrentUser() {
        try {
            User currentUser = getCurrentLoggedInUser();
            currentUser.setMFAEnabled(true);
            userRepository.save(currentUser);

            return ApiResponse.builder()
                    .statusCode(String.valueOf(HttpStatus.OK.value()))
                    .message("Multi-factor authentication enabled successfully")
                    .build();
        }catch (Exception e){

            // Handle exceptions and return an error response
            return ApiResponse.builder()
                    .statusCode(String.valueOf(HttpStatus.INTERNAL_SERVER_ERROR.value()))
                    .message("An error occurred while enabling MFA: " + e.getMessage())
                    .build();
        }
    }




    @Override
    @Transactional
    public AuthenticationResponse verifyAccount(String token) {
        //find the token
        Token savedToken = tokenRepository.findByToken(token).orElseThrow( ()->
                new EntityNotFoundException("Invalid Token"));
        // if token is expired
        if(LocalDateTime.now().isAfter(savedToken.getExpiredAt())){
           // sendValidationEmail(savedToken.getUser());
            throw  new EntityNotFoundException("token has expired. A new token has been sent to the same email address");
        }
        //find, verify, and save the user
        var user = userRepository.findById(savedToken.getUser().getId()).orElseThrow(
                ()-> new EntityNotFoundException("user Not found"));
        user.setVerified(true);
        User savedUser = userRepository.save(user);

        // return jwt from the token found
        savedToken.setValidatedAt(LocalDateTime.now());
        tokenRepository.save(savedToken);

        return AuthenticationResponse.builder()
                .isVerified(savedUser.isVerified())
                .MFAEnabled(savedUser.isMFAEnabled())
                .token(savedToken.getJwtToken())
                .build();
    }


    private void sendEmail(User user, EMAILTemplateName templateName, String password, String subject) throws MessagingException {
        
        emailService.sendEmail(
                user.getEmail(),
                user.getUserName(),
                templateName,
                password,
                subject
        );
    }


    @Transactional
    public ApiResponse AccountActivation(UUID userId) {

        return userRepository.findByUserUuid(userId).map(user -> {
            user.setArchived(user.getArchived() == ACTIVATED ? DEACTIVATED : ACTIVATED);

            User savedUser = userRepository.save(user);
            String message = savedUser.getArchived() == ACTIVATED ? "User account activated." : "User account deactivated.";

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
    public  ApiResponse forgotPassword(EmailRequest request) throws MessagingException {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        var token = tokenGenerator.generateAndSaveActivationToken(user);
        log.info("generated token {}", token);

        sendEmail(user, EMAILTemplateName.FORGOT_PASSWORD, null, "Password Reset");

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
