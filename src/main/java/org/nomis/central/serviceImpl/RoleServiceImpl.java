package org.nomis.central.serviceImpl;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.dto.ApiResponse;
import org.nomis.central.dto.RoleRequest;
import org.nomis.central.dto.RoleResponse;
import org.nomis.central.entity.Permission;
import org.nomis.central.entity.Role;
import org.nomis.central.exception.PermissionNotFoundException;
import org.nomis.central.exception.RoleAlreadyExistException;
import org.nomis.central.repository.PermissionRepository;
import org.nomis.central.repository.RoleRepository;
import org.nomis.central.service.RoleService;
import org.nomis.central.utils.UUIDGenerator;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import static org.nomis.central.mapper.ApiMapper.mapRoleToResponse;


@Service
@Slf4j
@AllArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;

    @Override
    public ApiResponse createRole(RoleRequest roleRequest) {


        if (roleRepository.findByName(roleRequest.getName()).isPresent()) {
            throw new RoleAlreadyExistException("Role with name " + roleRequest.getName() + " already exists");
        }

        Set<Permission> permissions = new HashSet<>();


        for (String permissionName : roleRequest.getPermissionNames()) {
            Permission permission = (Permission) permissionRepository.findByName(permissionName)
                    .orElseThrow(() -> new PermissionNotFoundException("Permission with name " + permissionName + " not found"));
            permissions.add(permission);
        }

        String roleUuid = UUIDGenerator.generateRandomUUID();

        Role role = new Role();
        role.setName(roleRequest.getName());
        role.setDescription(roleRequest.getDescription());
        role.setRoleUuid(roleUuid);
        role.setPermissions(permissions);
        role.setCreatedBy("System");
        role.setDateCreated(LocalDateTime.now());
        role.setModifiedBy("System");
        role.setDateModified(LocalDateTime.now());

        Role savedRole = roleRepository.save(role);

        RoleResponse roleResponse = mapRoleToResponse(savedRole);

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.CREATED.value()))
                .message("Role Created Successfully")
                .data(roleResponse)
                .build();

    }


}

