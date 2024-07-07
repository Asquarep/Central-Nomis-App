package org.nomis.central.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.nomis.central.dto.ApiResponse;
import org.nomis.central.dto.RoleRequest;
import org.nomis.central.serviceImpl.RoleServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/roles")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class RoleController {

    private final RoleServiceImpl roleService;

    @PostMapping("/create")
    public ResponseEntity<ApiResponse> createPermission(@RequestBody @Valid RoleRequest roleRequest) {
        ApiResponse apiResponse = roleService.createRole(roleRequest);
        return ResponseEntity.ok(apiResponse);
    }


    @PutMapping("/update")
    public ResponseEntity<ApiResponse> updateRole(@RequestBody @Valid RoleRequest roleRequest) {
        ApiResponse apiResponse = roleService.updateRole(roleRequest);
        return ResponseEntity.ok(apiResponse);
    }


    @GetMapping("/getRole/{roleUuid}")
    public ResponseEntity<ApiResponse> getRoleByRoleUuid(@PathVariable("roleUuid") String roleUuid) {
        ApiResponse apiResponse = roleService.getRoleByUuid(roleUuid);
        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping("/getRole")
    public ResponseEntity<ApiResponse> getAllRole( ) {
        ApiResponse apiResponse = roleService.getAllRoles();
        return ResponseEntity.ok(apiResponse);
    }

    @DeleteMapping("/delete/{roleUuid}")
    public ResponseEntity<ApiResponse> deleteRole(@PathVariable("roleUuid") String roleUuid) {
        ApiResponse apiResponse = roleService.deleteRole(roleUuid);
        return ResponseEntity.ok(apiResponse);
    }

}
