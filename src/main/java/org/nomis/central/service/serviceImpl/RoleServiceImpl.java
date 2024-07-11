package org.nomis.central.service.serviceImpl;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.dto.ApiResponse;
import org.nomis.central.dto.RoleRequest;
import org.nomis.central.dto.RoleResponse;
import org.nomis.central.entity.Permission;
import org.nomis.central.entity.Role;
import org.nomis.central.entity.User;
import org.nomis.central.exception.EntityAlreadyExistException;
import org.nomis.central.exception.EntityNotFoundException;
import org.nomis.central.mapper.ApiMapper;
import org.nomis.central.repository.PermissionRepository;
import org.nomis.central.repository.RoleRepository;
import org.nomis.central.repository.UserRepository;
import org.nomis.central.service.RoleService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;



@Service
@Slf4j
@AllArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;
    private final UserRepository userRepository;
    private Set<Permission> permissions;
    private final ApiMapper apiMapper;

    @Override
    public ApiResponse createRole(RoleRequest roleRequest) {
        if (roleRepository.findByName(roleRequest.getName()).isPresent()) {
            throw new EntityAlreadyExistException("Role with name " + roleRequest.getName() + " already exists");
        }

        log.info("Role Request: {}", roleRequest);

        for (String permissionName : roleRequest.getPermissionNames()) {
            Permission permission = (Permission) permissionRepository.findByName(permissionName)
                    .orElseThrow(() -> new EntityNotFoundException("Permission with name " + permissionName + " not found"));
            permissions.add(permission);
        }


        Role role = new Role();
        role.setName(roleRequest.getName());
        role.setCode(roleRequest.getName().replace(" ", "_"));
        role.setDescription(roleRequest.getDescription());
        role.setPermissions(permissions);

        Role savedRole = roleRepository.save(role);
        log.info("Role Saved: {}", savedRole);

        RoleResponse roleResponse = apiMapper.mapRoleToResponse(savedRole);

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.CREATED.value()))
                .message("Role Created Successfully")
                .data(roleResponse)
                .build();

    }

    @Override
    public ApiResponse updateRole(String userUuid, RoleRequest roleRequest) {
        Role role = roleRepository.findByName(roleRequest.getName())
                .orElseThrow(() -> new EntityNotFoundException("Role with name " + roleRequest.getName() + " not found"));

        log.info("Role Found: {}", role);

        log.info("Role Request: {}", roleRequest);

        for (String permissionName : roleRequest.getPermissionNames()) {
            Permission permission = (Permission) permissionRepository.findByName(permissionName)
                    .orElseThrow(() -> new EntityNotFoundException("Permission with name " + permissionName + " not found"));
            permissions.add(permission);
        }

        role.setName(roleRequest.getName());
        role.setDescription(roleRequest.getDescription());
        role.setPermissions(permissions);

        Role updatedRole = roleRepository.save(role);
        log.info("Role Updated: {}", updatedRole);

        RoleResponse roleResponse = apiMapper.mapRoleToResponse(updatedRole);
        log.info("Role Updated: {}", roleResponse);

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.OK.value()))
                .message("Role Updated Successfully")
                .data(roleResponse)
                .build();

    }


    @Override
    public ApiResponse deleteRole(String code) {

        // Find the role by its name
        Role role = roleRepository.findByCode(code)
                .orElseThrow(() -> new EntityNotFoundException("Role with name " + code + " not found"));

        // Remove role from any users that have it
        for (User user : role.getUser()) {
            user.getRoles().remove(role);
            userRepository.save(user);
        }

        // Remove role from any permissions that have it (if there are any such mappings)
        for (Permission permission : role.getPermissions()) {
            permission.getRoles().remove(role);
            permissionRepository.save(permission);
        }

        // Delete the role from the repository
        roleRepository.delete(role);
        log.info("Role Deleted: {}", role);

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.OK.value()))
                .message("Role Deleted Successfully")
                .build();
    }




    @Override
    public ApiResponse getRoleByCode(String code) {

        Role role = roleRepository.findByCode(code)
                .orElseThrow(() -> new EntityNotFoundException("Role with uuid " + code + " not found"));

        RoleResponse roleResponse = apiMapper.mapRoleToResponse(role);

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.OK.value()))
                .message("Role Retrieved Successfully")
                .data(roleResponse)
                .build();

    }

    @Override
    public ApiResponse getAllRoles(){

        List<Role> roles = roleRepository.findAll();
        log.info("Roles Found: {}", roles);

        if (roles.isEmpty()){
            return ApiResponse.builder()
                    .statusCode(String.valueOf(HttpStatus.OK.value()))
                    .message("Roles Retrieved Successfully")
                    .data(roles)
                    .build();
        }

        List<RoleResponse> roleResponses = roles.stream()
                .map(role -> apiMapper.mapRoleToResponse(role))
                .collect(Collectors.toList());

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.OK.value()))
                .message("Roles Retrieved Successfully")
                .data(roleResponses)
                .build();
    }


}

