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
import org.nomis.central.utils.UUIDGenerator;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static org.nomis.central.mapper.ApiMapper.mapRoleToResponse;


@Service
@Slf4j
@AllArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;
    private final UserRepository userRepository;
    private Set<Permission> permissions;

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

        //String roleUuid = UUIDGenerator.generateRandomUUID();

        Role role = new Role();
        role.setName(roleRequest.getName());
        role.setDescription(roleRequest.getDescription());
        //role.setRoleUuid(roleUuid);  handled by db
        role.setPermissions(permissions);
        //role.setCreatedBy("System");
        //role.setDateCreated(LocalDateTime.now());
        //role.setModifiedBy("System");
        //role.setDateModified(LocalDateTime.now());

        Role savedRole = roleRepository.save(role);
        log.info("Role Saved: {}", savedRole);

        RoleResponse roleResponse = mapRoleToResponse(savedRole);

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.CREATED.value()))
                .message("Role Created Successfully")
                .data(roleResponse)
                .build();

    }

    @Override
    public ApiResponse updateRole(String userUuid, RoleRequest roleRequest) {
        Role role = roleRepository.findByRoleUuid(roleRequest.getName())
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
        //role.setModifiedBy("System");
        //role.setDateModified(LocalDateTime.now());

        Role updatedRole = roleRepository.save(role);
        log.info("Role Updated: {}", updatedRole);

        RoleResponse roleResponse = mapRoleToResponse(updatedRole);
        log.info("Role Updated: {}", roleResponse);

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.OK.value()))
                .message("Role Updated Successfully")
                .data(roleResponse)
                .build();

    }


    @Override
    public ApiResponse deleteRole(String roleName) {

        // Find the role by its name
        Role role = roleRepository.findByName(roleName)
                .orElseThrow(() -> new EntityNotFoundException("Role with name " + roleName + " not found"));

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
    public ApiResponse getRoleByUuid(String roleUuid) {

        Role role = roleRepository.findByRoleUuid(roleUuid)
                .orElseThrow(() -> new EntityNotFoundException("Role with uuid " + roleUuid + " not found"));

        RoleResponse roleResponse = mapRoleToResponse(role);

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
                .map(ApiMapper::mapRoleToResponse)
                .collect(Collectors.toList());

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.OK.value()))
                .message("Roles Retrieved Successfully")
                .data(roleResponses)
                .build();
    }


}

