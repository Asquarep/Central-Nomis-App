package org.nomis.central.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.nomis.central.dto.ApiResponse;
import org.nomis.central.dto.PermissionRequest;
import org.nomis.central.service.serviceImpl.PermissionServiceImpl;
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


    @PutMapping(BASE_VERSION + "/{permissionUuid}")
    public ResponseEntity<ApiResponse> updatePermission(@RequestBody @Valid @PathVariable("permissionUuid")
                                                            String permissionUuid,
                                                            PermissionRequest permissionRequest) {
        ApiResponse apiResponse = permissionService.updatePermission(permissionUuid,permissionRequest);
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
    public ResponseEntity<ApiResponse> findByPermissionUuid(@PathVariable("permissionUuid") String permissionUuid) {
        ApiResponse apiResponse = permissionService.findByPermissionUuid(permissionUuid);
        return ResponseEntity.ok(apiResponse);
    }

}
