package org.nomis.central.service.serviceImpl;

import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.dto.*;
import org.nomis.central.emailSerivice.EMAILTemplateName;
import org.nomis.central.emailSerivice.EmailServiceImpl;
import org.nomis.central.entity.*;
import org.nomis.central.exception.*;
import org.nomis.central.mapper.ApiMapper;
import org.nomis.central.repository.*;
import org.nomis.central.security.JwtService;
import org.nomis.central.security.SecurityUtils;
import org.nomis.central.service.UserService;

import org.nomis.central.utils.TokenGenerator;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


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
    public ApiResponse register(RegistrationRequest request) throws MessagingException {
        var userOptional = userRepository.findByEmail(request.getEmail());
        log.info("User found: {}", userOptional);

        if(userOptional.isPresent()){
            throw new EntityAlreadyExistException("user already exist ");
        }

        // Find the roles by their names
        Set<Role> roles = request.getRoleNames().stream()
                .map(roleName -> roleRepository.findByCode(roleName)
                        .orElseThrow(() -> new EntityNotFoundException("Error: Role is not found.")))
                .collect(Collectors.toSet());
        log.info("Roles found: {}", roles);

        // Find the organization by its name
        OrganisationUnit organization = organisationUnitRepository.findById(request.getOrganisationId())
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

        Set<ApplicationUserOrganisationUnit> appUserOrgUnits = request.getOrganisationIds().stream()
                .map(orgUnitId -> {
                    ApplicationUserOrganisationUnit appUserOrgUnit = new ApplicationUserOrganisationUnit();
                    appUserOrgUnit.setOrganisationUnitId(orgUnitId);
                    appUserOrgUnit.setUserId(savedUser.getId());
                    return appUserOrgUnit;
                })
                .collect(Collectors.toSet());

        // Save all ApplicationUserOrganisationUnits to the repository
        List<ApplicationUserOrganisationUnit> appUserOrganisationUnits = applicationUserOrganisationUnitRepository.saveAll(appUserOrgUnits);
        log.info("User saved: {}", appUserOrganisationUnits);

        UserResponse userResponse = apiMapper.mapUserToResponse(savedUser);

        // TODO sendValidationEmail(user);
        sendValidationEmail(savedUser);


        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.ACCEPTED.value()))
                .message("User registered successfully")
                .data(userResponse)
                .build();
    }



    @Override
    public UserResponse getCurrentUserDetails() {
        String currentUsername = SecurityUtils.getCurrentUserLogin()
                .orElseThrow(() -> new UsernameNotFoundException("Current user login not found"));
        log.info("Current user login: {}", currentUsername);

        User user = userRepository.findByEmailWithRoles(currentUsername)
                .orElseThrow(() -> new EntityNotFoundException("User not found for email: " + currentUsername));

        return apiMapper.mapUserToResponse(user);
    }



//    @Override
//    public ApiResponse updateUser(UUID userUuId, RegistrationRequest request) {
//
//        User user = userRepository.findByUserUuid(userUuId)
//                .orElseThrow(() -> new EntityNotFoundException("User not found with email: " + request.getEmail()));
//
//        // Retrieve current roles from the database
//        Set<Role> currentRoles = user.getRoles();
//
//        // Convert incoming role names to Role objects, handling not found roles
//        Set<Role> incomingRoles = request.getRoleNames().stream()
//                .map(roleName -> roleRepository.findByName(roleName)
//                        .orElseThrow(() -> new EntityNotFoundException("Error: Role is not found.")))
//                .collect(Collectors.toSet());
//
//        // Determine roles to add (in incomingRoles but not in currentRoles)
//        Set<Role> rolesToAdd = incomingRoles.stream()
//                .filter(role -> !currentRoles.contains(role))
//                .collect(Collectors.toSet());
//
//        // Determine roles to remove (in currentRoles but not in incomingRoles)
//        Set<Role> rolesToRemove = currentRoles.stream()
//                .filter(role -> !incomingRoles.contains(role))
//                .collect(Collectors.toSet());
//
//        // Update the user's roles
//        currentRoles.removeAll(rolesToRemove); // Remove roles not in incomingRoles
//        currentRoles.addAll(rolesToAdd); // Add new roles from incomingRoles
//        user.setRoles(currentRoles); // Update user's roles
//
//        // Update user details as before
//        user.setFirstName(request.getFirstName());
//        user.setLastName(request.getLastName());
//        if (request.getPassword() != null && !request.getPassword().isEmpty()) {
//            user.setPassword(passwordEncoder.encode(request.getPassword()));
//        }
//        user.setPhoneNumber(request.getPhoneNumber());
//        user.setEmail(request.getEmail());
//
//
//        // Save the updated user
//        User savedUser = userRepository.save(user);
//
//
//        // Retrieve current ApplicationUserOrganisationUnit entries for the user
//        List<ApplicationUserOrganisationUnit> currentAppUserOrgUnits = applicationUserOrganisationUnitRepository.findByUserId(savedUser.getId());
//
//       // Convert current ApplicationUserOrganisationUnit entries to a list of organisationUnitIds for easier comparison
//        List<Long> currentOrgUnitIds = currentAppUserOrgUnits.stream()
//                .map(ApplicationUserOrganisationUnit::getOrganisationUnitId)
//                .toList();
//
//       // Determine organisationIds to add (in incoming organisationIds but not in currentOrgUnitIds)
//        List<Long> orgUnitIdsToAdd = request.getOrganisationIds().stream()
//                .filter(orgUnitId -> !currentOrgUnitIds.contains(orgUnitId))
//                .toList();
//
//       // Determine ApplicationUserOrganisationUnit entries to remove (in currentAppUserOrgUnits but not in incoming organisationIds)
//        List<ApplicationUserOrganisationUnit> appUserOrgUnitsToRemove = currentAppUserOrgUnits.stream()
//                .filter(appUserOrgUnit -> !request.getOrganisationIds().contains(appUserOrgUnit.getOrganisationUnitId()))
//                .collect(Collectors.toList());
//
//        // Remove entries that are no longer needed
//        applicationUserOrganisationUnitRepository.deleteAll(appUserOrgUnitsToRemove);
//
//      // Add new ApplicationUserOrganisationUnit entries for orgUnitIdsToAdd
//        List<ApplicationUserOrganisationUnit> appUserOrgUnitsToAdd = orgUnitIdsToAdd.stream()
//                .map(orgUnitId -> {
//                    ApplicationUserOrganisationUnit appUserOrgUnit = new ApplicationUserOrganisationUnit();
//                    appUserOrgUnit.setOrganisationUnitId(orgUnitId);
//                    appUserOrgUnit.setUserId(savedUser.getId()); // Ensure this correctly associates the user
//                    return appUserOrgUnit;
//                })
//                .collect(Collectors.toList());
//
//        // Save new ApplicationUserOrganisationUnit entries
//        applicationUserOrganisationUnitRepository.saveAll(appUserOrgUnitsToAdd);
//        log.info("Organization units updated for user: {}", user.getId());
//        UserResponse userResponse = apiMapper.mapUserToResponse(user);
//
//        // Assuming ApiResponse is a class used to structure the response
//        return ApiResponse.builder()
//                .statusCode(String.valueOf(HttpStatus.ACCEPTED.value()))
//                .message("User updated successfully")
//                .data(userResponse)
//                .build();
//    }



    @Transactional
    public ApiResponse deleteUser(UUID userUuId) {
        User user = userRepository.findByUserUuid(userUuId)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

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


    @Transactional
    @Override
    public ApiResponse updateUser(UUID userUuId, RegistrationRequest request) {
        User user = userRepository.findByUserUuid(userUuId)
                .orElseThrow(() -> new EntityNotFoundException("User not found with email: " + request.getEmail()));

        // Delete existing roles and ApplicationUserOrganisationUnit entries
        applicationUserRoleRepository.deleteApplicationUserRoleByUserId(user.getId());

        applicationUserOrganisationUnitRepository.deleteByUserId(user.getId());

        // Update user details
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        if (request.getPassword() != null && !request.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(request.getPassword()));
        }
        user.setPhoneNumber(request.getPhoneNumber());
        user.setEmail(request.getEmail());

        // Update roles based on the provided names
        Set<Role> roles = request.getRoleNames().stream()
                .map(roleName -> roleRepository.findByCode(roleName)
                        .orElseThrow(() -> new EntityNotFoundException("Error: Role is not found.")))
                .collect(Collectors.toSet());
        user.setRoles(roles);

        // Save the user to update roles and details
        User savedUser = userRepository.save(user);

        // Create and save new ApplicationUserOrganisationUnit entries
        Set<ApplicationUserOrganisationUnit> appUserOrgUnits = request.getOrganisationIds().stream()
                .map(orgUnitId -> {
                    ApplicationUserOrganisationUnit appUserOrgUnit = new ApplicationUserOrganisationUnit();
                    appUserOrgUnit.setOrganisationUnitId(orgUnitId);
                    appUserOrgUnit.setUserId(savedUser.getId());
                    return appUserOrgUnit;
                })
                .collect(Collectors.toSet());
        applicationUserOrganisationUnitRepository.saveAll(appUserOrgUnits);

        log.info("Organization units updated for user: {}", user.getId());

        UserResponse userResponse = apiMapper.mapUserToResponse(user);

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.ACCEPTED.value()))
                .message("User updated successfully")
                .data(userResponse)
                .build();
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
                .map(user -> apiMapper.mapUserToResponse(user))
                .collect(Collectors.toList());

        log.info("Users response: {}", userResponses);

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.OK.value()))
                .message("Users retrieved successfully")
                .data(userResponses)
                .build();
    }






    @Override
    public AuthenticationResponse authenticate(UserRequest request) {
        var auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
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
    public void activateAccount(String token) {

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



}
