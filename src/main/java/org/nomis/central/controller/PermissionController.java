package org.nomis.central.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.nomis.central.domain.dto.ApiResponse;
import org.nomis.central.domain.dto.PageDTO;
import org.nomis.central.domain.dto.PermissionRequest;
import org.nomis.central.service.impl.PermissionServiceImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class PermissionController {

    private final PermissionServiceImpl permissionService;
    //Versioning through URI Path
    private static final String BASE_VERSION = "/api/v1/permissions";


    @PostMapping(BASE_VERSION)
    public ResponseEntity<ApiResponse> createPermission(@RequestBody @Valid PermissionRequest permissionRequest) {
        ApiResponse apiResponse = permissionService.createPermission(permissionRequest);
        return ResponseEntity.ok(apiResponse);
    }


    @PutMapping(BASE_VERSION + "/{code}")
    public ResponseEntity<ApiResponse> updatePermission(@PathVariable String code,
                                                        @RequestBody @Valid PermissionRequest permissionRequest) {
        ApiResponse apiResponse = permissionService.updatePermission(code,permissionRequest);
        return ResponseEntity.ok(apiResponse);
    }


    @DeleteMapping(BASE_VERSION + "/{permissionUuid}")
    public ResponseEntity<ApiResponse> deletePermission(@PathVariable("permissionUuid") String permissionUuid) {
        ApiResponse apiResponse = permissionService.deletePermission(permissionUuid);
        return ResponseEntity.ok(apiResponse);
    }


    @GetMapping(BASE_VERSION)
    public ResponseEntity<ApiResponse> getAllPermissions() {
        ApiResponse apiResponse = permissionService.getAllPermissions();
        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping(BASE_VERSION + "/{permissionUuid}")
    public ResponseEntity<ApiResponse> findByPermissionUuid(@Valid @PathVariable("permissionUuid") String permissionUuid) {
        ApiResponse apiResponse = permissionService.findByCode(permissionUuid);
        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping(BASE_VERSION + "/page-query")
    public ResponseEntity<PageDTO> pageQueryPermission(Pageable pageable) {
        return ResponseEntity.ok(permissionService.getPageQueryPermission(pageable));
    }

}
