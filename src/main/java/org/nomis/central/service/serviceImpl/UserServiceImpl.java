package org.nomis.central.service.serviceImpl;

import jakarta.mail.MessagingException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.dto.*;
import org.nomis.central.emailSerivice.EMAILTemplateName;
import org.nomis.central.emailSerivice.EmailServiceImpl;
import org.nomis.central.entity.*;
import org.nomis.central.exception.*;
import org.nomis.central.mapper.ApiMapper;
import org.nomis.central.repository.OrganisationUnitRepository;
import org.nomis.central.repository.RoleRepository;
import org.nomis.central.repository.TokenRepository;
import org.nomis.central.repository.UserRepository;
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


import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import static org.nomis.central.mapper.ApiMapper.mapUserToResponse;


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


    @Override
    public ApiResponse register(RegistrationRequest request) throws MessagingException {

        var userOptional = userRepository.findByEmail(request.getEmail());
        log.info("User found: {}", userOptional);

        if(userOptional.isPresent()){
            throw new EntityAlreadyExistException("user already exist ");
        }

        // Find the roles by their names
        Set<Role> roles = request.getRoleNames().stream()
                .map(roleName -> roleRepository.findByName(roleName)
                        .orElseThrow(() -> new EntityNotFoundException("Error: Role is not found.")))
                .collect(Collectors.toSet());
        log.info("Roles found: {}", roles);

        // Find the organization by its name
        OrganisationUnit organization = organisationUnitRepository.findById(request.getOrganisationId())
                .orElseThrow(() -> new EntityNotFoundException("Error: Organization is not found."));

        //String userUuid = UUIDGenerator.generateRandomUUID();

        Set<ApplicationUserOrganisationUnit> appUserOrgUnits = request.getOrganisationIds().stream()
                .map(orgUnitId ->{
                    ApplicationUserOrganisationUnit appUserOrgUnit = new ApplicationUserOrganisationUnit();
                    appUserOrgUnit.setOrganisationUnitId(orgUnitId);
                    return appUserOrgUnit;
                })
                .collect(Collectors.toSet());

        var user = User.builder()

                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .password(passwordEncoder.encode(request.getPassword()))
                .phoneNumber(request.getPhoneNumber())
                .email(request.getEmail())
                .accountLocked(false)
                //.userUuid(userUuid)
                .enabled(false)
                .roles(roles)// Set the roles
                .applicationUserOrganisationUnits(appUserOrgUnits)
                //.organization(organization) // Set the organization
                .build();


        User saveUser = userRepository.save(user);
        log.info("User saved: {}", saveUser);

        UserResponse userResponse = mapUserToResponse(saveUser);


        // TODO sendValidationEmail(user);
        sendValidationEmail(saveUser);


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

        return mapUserToResponse(user);
    }


    @Override
    public ApiResponse updateUser(UUID userUuId, RegistrationRequest request) {
        User user = userRepository.findByUserUuid(userUuId)
                .orElseThrow(() -> new EntityNotFoundException("User not found with email: " + request.getEmail()));

        // Update user details
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setPhoneNumber(request.getPhoneNumber());
        user.setEmail(request.getEmail());

        // Update roles and organization based on the provided names
        // This assumes existence of methods to find roles and organization by their names
        Set<Role> roles = request.getRoleNames().stream()
                .map(roleName -> roleRepository.findByName(roleName)
                        .orElseThrow(() -> new EntityNotFoundException("Role not found: " + roleName)))
                .collect(Collectors.toSet());
        user.setRoles(roles);

        organisationUnitRepository.findByName(request.getOrganizationName())
                .orElseThrow(() -> new EntityNotFoundException("Organization not found: " + request.getOrganizationName()));

        //TODO: set cbo
        //user.setOrganization(organization);

        User save = userRepository.save(user);
        log.info("User updated: {}", save);

        UserResponse userResponse = mapUserToResponse(user);

        // Assuming ApiResponse is a class used to structure the response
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

        UserResponse userResponse = mapUserToResponse(user);
        OrganisationUnit organisationUnit = organisationUnitRepository.findById(user.getCurrentOrganisationUnitId())
                .orElseThrow(() -> new EntityNotFoundException("Organisation Unit not found"));

        userResponse.setCurrentOrganisationUnitName(organisationUnit.getName());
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
                .map(ApiMapper::mapUserToResponse)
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
