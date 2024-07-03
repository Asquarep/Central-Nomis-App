package org.nomis.central.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.nomis.central.dto.ApiResponse;
import org.nomis.central.dto.PermissionRequest;
import org.nomis.central.serviceImpl.PermissionServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/permissions")
@RequiredArgsConstructor
public class PermissionController {

    private final PermissionServiceImpl permissionService;

    @PostMapping("/create")
    public ResponseEntity<ApiResponse> createPermission(@RequestBody @Valid PermissionRequest permissionRequest) {
        ApiResponse apiResponse = permissionService.createPermission(permissionRequest);
        return ResponseEntity.ok(apiResponse);
    }
}
