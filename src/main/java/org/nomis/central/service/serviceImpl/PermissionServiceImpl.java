package org.nomis.central.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.dto.ApiResponse;
import org.nomis.central.domain.dto.PermissionRequest;
import org.nomis.central.domain.dto.PermissionResponse;
import org.nomis.central.domain.entity.Permission;
import org.nomis.central.exception.*;
//import org.nomis.central.domain.mapper.PermissionMapper;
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
//    private final PermissionMapper permissionMapper;


    @Override
    public ApiResponse createPermission(PermissionRequest permissionRequest) {


        if (permissionRepository.findByName(permissionRequest.getName()).isPresent()) {
            throw new EntityAlreadyExistException("Permission with name " + permissionRequest.getName() + " already exists");
        }

//        Permission permission = permissionMapper.permissionRequestToPermission(permissionRequest);
        Permission permission = Permission.fromDto(permissionRequest);

        permission.setCode(permission.getName().replace(" ", "_"));

        Permission savedPermission = permissionRepository.save(permission);

        PermissionResponse permissionResponse = PermissionResponse.fromEntity(savedPermission);

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.CREATED.value()))
                .message("Permission Created Successfully")
                .data(permissionResponse)
                .build();

    }


    @Override
    public ApiResponse updatePermission(String code, PermissionRequest permissionRequest) {

        Permission permission = permissionRepository.findByCode(code)
                .orElseThrow(() -> new EntityNotFoundException("Permission not found"));

//        Permission mapppedPermission = permissionMapper.permissionRequestToPermission(permissionRequest);
        Permission mapppedPermission = Permission.fromDto(permissionRequest);

        log.info("Permission Mapped: {}", mapppedPermission);

        Permission savedPermission = permissionRepository.save(permission);
        log.info("Permission Updated: {}", savedPermission);

//        PermissionResponse permissionResponse = permissionMapper.permissionToPermissionResponse(savedPermission);
        PermissionResponse permissionResponse = PermissionResponse.fromEntity(savedPermission);

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.OK.value()))
                .message("Permission Updated Successfully")
                .data(permissionResponse)
                .build();
    }


    @Override
    public ApiResponse deletePermission(String code) {

        Permission permission = permissionRepository.findByCode(code)
                .orElseThrow(() -> new EntityNotFoundException("Permission not found"));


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
                .map(PermissionResponse::fromEntity)
                .collect(Collectors.toList());

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.OK.value()))
                .message("Permissions retrieved successfully")
                .data(permissionResponses)
                .build();

    }


    @Override
    public ApiResponse findByCode(String code) {

        Permission permission = permissionRepository.findByCode(code)
                .orElseThrow(() -> new EntityNotFoundException("Permission not found"));
        log.info("Permission found: {}", permission);

        PermissionResponse permissionResponse = PermissionResponse.fromEntity(permission);
        log.info("Permission response: {}", permissionResponse);

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.OK.value()))
                .message("Permission found")
                .data(permissionResponse)
                .build();
    }


}
