package org.nomis.central.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.nomis.central.dto.ApiResponse;
import org.nomis.central.dto.AuthenticationRequest;
import org.nomis.central.dto.AuthenticationResponse;
import org.nomis.central.dto.RegistrationRequest;
import org.nomis.central.service.AuthenticationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("auth")
@RequiredArgsConstructor
public class AuthenticationController {

    private final AuthenticationService authenticationService;


    @PostMapping("/register")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public ResponseEntity<ApiResponse> register(@RequestBody  @Valid RegistrationRequest Request){
        authenticationService.register(Request);
        return ResponseEntity.accepted().build();
    }


    @PostMapping("/authenticate")
    public ResponseEntity<AuthenticationResponse> authenticate(@RequestBody @Valid AuthenticationRequest request){
        return  ResponseEntity.ok(authenticationService.authenticate(request));
    }

    @GetMapping("/activate-account")
    public void confirm(@RequestParam String token){
        authenticationService.activateAccount(token);

    }



}
