package org.nomis.central.controller;

import jakarta.mail.MessagingException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.nomis.central.dto.ApiResponse;
import org.nomis.central.dto.UserRequest;
import org.nomis.central.dto.AuthenticationResponse;
import org.nomis.central.dto.RegistrationRequest;
import org.nomis.central.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AuthenticationController {
    private final UserService userService;
    private static final String BASE_VERSION = "/api/v1/";


    @PostMapping(BASE_VERSION + "/authenticate")
    public ResponseEntity<AuthenticationResponse> authenticate(@RequestBody @Valid UserRequest request){
        return  ResponseEntity.ok(userService.authenticate(request));
    }

    @GetMapping(BASE_VERSION + "/activate-account")
    public void activateAccount(@RequestParam String token){
        userService.activateAccount(token);

    }



}
