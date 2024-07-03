package org.nomis.central.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.nomis.central.dto.ApiResponse;
import org.nomis.central.dto.PermissionRequest;
import org.nomis.central.dto.PermissionResponse;
import org.nomis.central.entity.Permission;
import org.nomis.central.exception.PermissionAlreadyExistException;
import org.nomis.central.repository.PermissionRepository;
import org.nomis.central.service.PermissionService;
import org.nomis.central.utils.UUIDGenerator;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

import static org.nomis.central.mapper.ApiMapper.mapPermissionToResponse;


@Service
@RequiredArgsConstructor
public class PermissionServiceImpl implements PermissionService {

    private final PermissionRepository permissionRepository;

    @Override
    public ApiResponse createPermission(PermissionRequest permissionRequest) {


        if (permissionRepository.findByName(permissionRequest.getName()).isPresent()) {
            throw new PermissionAlreadyExistException("Permission with name " + permissionRequest.getName() + " already exists");
        }

        String permissionUuid = UUIDGenerator.generateRandomUUID();

        Permission permission = new Permission();
        permission.setName(permissionRequest.getName());
        permission.setDescription(permissionRequest.getDescription());
        permission.setPermissionUuid(permissionUuid);
        permission.setCreatedBy("System");
        permission.setDateCreated(LocalDateTime.now());
        permission.setModifiedBy("System");
        permission.setDateModified(LocalDateTime.now());

        Permission savedPermission = permissionRepository.save(permission);

        PermissionResponse permissionResponse = mapPermissionToResponse(savedPermission);

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.CREATED.value()))
                .message("Permission Created Successfully")
                .data(permissionResponse)
                .build();

    }


}
