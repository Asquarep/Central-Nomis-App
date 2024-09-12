package org.nomis.central.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.dto.*;
import org.nomis.central.domain.entity.Permission;
import org.nomis.central.domain.entity.Role;
import org.nomis.central.exception.*;
import org.nomis.central.repository.PermissionRepository;
import org.nomis.central.service.PermissionService;
import org.nomis.central.utils.PaginationUtil;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class PermissionServiceImpl implements PermissionService {
    public static final String PERMISSION_NOT_FOUND = "Permission not found";
    private final PermissionRepository permissionRepository;

    @Override
    public ApiResponse createPermission(PermissionRequest permissionRequest) {


        if (permissionRepository.findByName(permissionRequest.getName()).isPresent()) {
            throw new EntityAlreadyExistException("Permission with name " + permissionRequest.getName() + " already exists");
        }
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
                .orElseThrow(() -> new EntityNotFoundException(PERMISSION_NOT_FOUND));
        Permission mapppedPermission = Permission.fromDto(permissionRequest);

        log.info("Permission Mapped: {}", mapppedPermission);

        Permission savedPermission = permissionRepository.save(permission);
        log.info("Permission Updated: {}", savedPermission);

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
                .orElseThrow(() -> new EntityNotFoundException(PERMISSION_NOT_FOUND));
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
                .toList();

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

    @Override
    public PageDTO getPageQueryPermission(Pageable pageable) {
        Page<Permission> permissionPage = findAllPermissions(pageable);
        return PaginationUtil.generatePagination(permissionPage, getPermissionsFromPage(permissionPage));
    }



    private Page<Permission> findAllPermissions(Pageable pageable) {
        Page<Permission> rolePage = permissionRepository.findAll(pageable);
        if (rolePage.isEmpty()) {
            throw new EntityNotFoundException("No permission found");
        }
        return rolePage;

    }

    public List<PermissionResponse> getPermissionsFromPage(Page<Permission> page) {
        return page.getContent().stream()
                .map(PermissionResponse::fromEntity)
                .collect(Collectors.toList());
    }


}
