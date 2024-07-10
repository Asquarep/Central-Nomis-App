package org.nomis.central.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.dto.ApiResponse;
import org.nomis.central.dto.PermissionRequest;
import org.nomis.central.dto.PermissionResponse;
import org.nomis.central.entity.Permission;
import org.nomis.central.exception.*;
import org.nomis.central.mapper.ApiMapper;
import org.nomis.central.mapper.PermissionMapper;
import org.nomis.central.repository.PermissionRepository;
import org.nomis.central.service.PermissionService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class PermissionServiceImpl implements PermissionService {
    private final PermissionRepository permissionRepository;
    private final PermissionMapper permissionMapper;


    @Override
    public ApiResponse createPermission(PermissionRequest permissionRequest) {


        if (permissionRepository.findByName(permissionRequest.getName()).isPresent()) {
            throw new EntityAlreadyExistException("Permission with name " + permissionRequest.getName() + " already exists");
        }

        Permission permission = permissionMapper.permissionRequestToPermission(permissionRequest);
//        permission.setName(permissionRequest.getName());
//        permission.setDescription(permissionRequest.getDescription());

        Permission savedPermission = permissionRepository.save(permission);

        PermissionResponse permissionResponse = permissionMapper.permissionToPermissionResponse(savedPermission);

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.CREATED.value()))
                .message("Permission Created Successfully")
                .data(permissionResponse)
                .build();

    }


    @Override
    public ApiResponse updatePermission(String permissionUuid, PermissionRequest permissionRequest) {

        Permission permission = permissionRepository.findByPermissionUuid(permissionUuid)
                .orElseThrow(() -> new EntityNotFoundException("Permission not found"));
        log.info("Permission found: {}", permission);

        permission = permissionMapper.permissionRequestToPermission(permissionRequest);

        Permission savedPermission = permissionRepository.save(permission);
        log.info("Permission Updated: {}", savedPermission);

        PermissionResponse permissionResponse = permissionMapper.permissionToPermissionResponse(savedPermission);

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.OK.value()))
                .message("Permission Updated Successfully")
                .data(permissionResponse)
                .build();
    }


    @Override
    public ApiResponse deletePermission(String permissionUuid) {

        Permission permission = permissionRepository.findByPermissionUuid(permissionUuid)
                .orElseThrow(() -> new EntityNotFoundException("Permission not found"));
        log.info("Permission found: {}", permission);

        permissionRepository.delete(permission);

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.OK.value()))
                .message("Permission Deleted Successfully")
                .build();
    }

    @Override
    public ApiResponse getAllPermissions() {

        List<Permission> permissions = permissionRepository.findAll();

        if (permissions.isEmpty()){
            throw  new EntityNotFoundException("No permissions found");
        }
        List<PermissionResponse> permissionResponses = permissions.stream()
                .map(permission -> permissionMapper.permissionToPermissionResponse(permission))
                .collect(Collectors.toList());

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.OK.value()))
                .message("Permissions retrieved successfully")
                .data(permissionResponses)
                .build();

    }


    @Override
    public ApiResponse findByPermissionUuid(String permissionUuid) {

        Permission permission = permissionRepository.findByPermissionUuid(permissionUuid)
                .orElseThrow(() -> new EntityNotFoundException("Permission not found"));
        log.info("Permission found: {}", permission);

        PermissionResponse permissionResponse = permissionMapper.permissionToPermissionResponse(permission);
        log.info("Permission response: {}", permissionResponse);

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.OK.value()))
                .message("Permission found")
                .data(permissionResponse)
                .build();
    }


}
