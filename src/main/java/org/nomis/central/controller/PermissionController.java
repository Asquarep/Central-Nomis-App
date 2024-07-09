package org.nomis.central.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.nomis.central.dto.ApiResponse;
import org.nomis.central.dto.PermissionRequest;
import org.nomis.central.serviceImpl.PermissionServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/permissions")
@RequiredArgsConstructor
public class PermissionController {

    private final PermissionServiceImpl permissionService;

    @PostMapping("/create")
    public ResponseEntity<ApiResponse> createPermission(@RequestBody @Valid PermissionRequest permissionRequest) {
        ApiResponse apiResponse = permissionService.createPermission(permissionRequest);
        return ResponseEntity.ok(apiResponse);
    }


    @PostMapping("/update/{permissionUuid}")
    public ResponseEntity<ApiResponse> updatePermission(@RequestBody @Valid @PathVariable("permissionUuid")
                                                            String permissionUuid,
                                                            PermissionRequest permissionRequest) {
        ApiResponse apiResponse = permissionService.updatePermission(permissionUuid,permissionRequest);
        return ResponseEntity.ok(apiResponse);
    }


    @DeleteMapping("/delete/{permissionUuid}")
    public ResponseEntity<ApiResponse> deletePermission(@PathVariable("permissionUuid") String permissionUuid) {
        ApiResponse apiResponse = permissionService.deletePermission(permissionUuid);
        return ResponseEntity.ok(apiResponse);
    }


    @GetMapping("/all")
    public ResponseEntity<ApiResponse> getAllPermissions() {
        ApiResponse apiResponse = permissionService.getAllPermissions();
        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping("/find/{permissionUuid}")
    public ResponseEntity<ApiResponse> findByPermissionUuid(@PathVariable("permissionUuid") String permissionUuid) {
        ApiResponse apiResponse = permissionService.findByPermissionUuid(permissionUuid);
        return ResponseEntity.ok(apiResponse);
    }

}
