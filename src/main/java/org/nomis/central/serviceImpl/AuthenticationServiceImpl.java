package org.nomis.central.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.nomis.central.dto.ApiResponse;
import org.nomis.central.dto.RegistrationRequest;
import org.nomis.central.entity.Organization;
import org.nomis.central.entity.Role;
import org.nomis.central.entity.User;
import org.nomis.central.exception.OrganizationNotFoundException;
import org.nomis.central.exception.RoleNotFoundException;
import org.nomis.central.exception.UserNotFoundException;
import org.nomis.central.repository.OrganizationRepository;
import org.nomis.central.repository.RoleRepository;
import org.nomis.central.repository.UserRepository;
import org.nomis.central.service.AuthenticationService;

import org.nomis.central.utils.UUIDGenerator;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


import java.util.Set;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {

    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final UUIDGenerator uuidGenerator;
    private final OrganizationRepository organizationRepository;

    @Override
    public ApiResponse register(RegistrationRequest request) {

        var userOptional = userRepository.findByEmail(request.getEmail());
        if(userOptional.isEmpty()){
            throw new UserNotFoundException("user not found ");
        }

        // Find the roles by their names
        Set<Role> roles = request.getRoleNames().stream()
                .map(roleName -> roleRepository.findByName(roleName)
                        .orElseThrow(() -> new RoleNotFoundException("Error: Role is not found.")))
                .collect(Collectors.toSet());

        // Find the organization by its name
        Organization organization = organizationRepository.findByName(request.getOrganizationName())
                .orElseThrow(() -> new OrganizationNotFoundException("Error: Organization is not found."));

        String userUuid = uuidGenerator.generateRandomUUID();

        var user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .email(request.getEmail())
                .accountLocked(false)
                .userUuid(userUuid)
                .enabled(false)
                .roles(roles) // Set the roles
                .organization(organization) // Set the organization
                .build();

        User save = userRepository.save(user);

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.ACCEPTED.value()))
                .message("User registered successfully")
                .data(save)
                .build();
    }
}
