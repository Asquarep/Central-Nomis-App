package org.nomis.central.controller;

import jakarta.mail.MessagingException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.controller.vm.ManagedUserVM;
import org.nomis.central.domain.dto.*;
import org.nomis.central.domain.entity.CboProject;
import org.nomis.central.exception.EntityNotFoundException;
import org.nomis.central.service.UserService;
import org.nomis.central.utils.PaginationUtil;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


import java.util.UUID;


@RestController
@Slf4j
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class UserController {
    private final UserService userService;
    //Versioning through URI Path
    private static final String BASE_VERSION = "/api/v1/users";

    @GetMapping(BASE_VERSION + "/{userUuid}")
    public ResponseEntity<ApiResponse> getUserByUserUuId(@PathVariable UUID userUuid){
        return ResponseEntity.ok(userService.findByUserUuId(userUuid));
    }


    @PutMapping(BASE_VERSION + "/{userUuid}")
    public ResponseEntity<ApiResponse> updateUser(@PathVariable("userUuid") UUID userUuId,
                                                  @RequestBody @Valid ManagedUserVM request) {
        ApiResponse apiResponse = userService.updateUser(userUuId, request);
        return ResponseEntity.ok(apiResponse);
    }


    @GetMapping(BASE_VERSION)
    @PreAuthorize("hasAnyAuthority('admin_read', 'admin_write', 'all_permission')")
    public ResponseEntity<ApiResponse> getAllUsers(){
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping(BASE_VERSION + "/account")
    public ResponseEntity<UserResponse> getAccount() {
        log.info("Entering the account controller...");
        try {
            UserResponse userResponse = userService.getCurrentUserDetails();
            return ResponseEntity.ok(userResponse);
        } catch (EntityNotFoundException e) {
            log.error("User not found", e);
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            log.error("An error occurred", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping(BASE_VERSION + "/register")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<ApiResponse> register(@RequestBody  @Valid ManagedUserVM request) throws MessagingException {
        return ResponseEntity.ok(userService.register(request));
    }

    @DeleteMapping(BASE_VERSION + "/{userUuid}")
    public ResponseEntity<ApiResponse> deleteUser(@PathVariable UUID userUuid) {
        return ResponseEntity.ok( userService.deleteUser(userUuid));
    }


    @PutMapping(BASE_VERSION + "/activation/{userUuid}")
    public ResponseEntity<ApiResponse> activateAndDeactivateAccount(@PathVariable("userUuid") UUID userUuid) {
        ApiResponse apiResponse = userService.AccountActivation(userUuid);
        return new ResponseEntity<>(apiResponse, HttpStatus.valueOf(Integer.parseInt(apiResponse.getStatusCode())));
    }

    @PatchMapping(BASE_VERSION + "/change-password/{userUuid}")
    public ResponseEntity<ApiResponse> changePassword(@PathVariable("userUuid") UUID userUuid,@RequestBody ChangePasswordRequest request) {
        return ResponseEntity.ok(userService.changePassword(userUuid,request));
    }

    @PostMapping(BASE_VERSION + "/forgot-password")
    public ResponseEntity<ApiResponse> forgotPassword(@RequestBody EmailRequest request) throws MessagingException {
        return ResponseEntity.ok(userService.forgotPassword(request));

    }

    @PostMapping(BASE_VERSION + "/reset-password")
    public ResponseEntity<ApiResponse> resetPassword(@RequestBody ForgotPasswordRequest request) {
        return ResponseEntity.ok(userService.resetPassword(request));
    }

    @PostMapping(BASE_VERSION + "/enable-mfa")
    public ResponseEntity<ApiResponse> enableMfa() {
        return ResponseEntity.ok(userService.enableMfaForCurrentUser());

    }

    @GetMapping(BASE_VERSION + "/page-query")
    public ResponseEntity<PageDTO> pageQueryUsers(Pageable pageable) {
        return ResponseEntity.ok(userService.getPageQueryUsers(pageable));
    }


}
