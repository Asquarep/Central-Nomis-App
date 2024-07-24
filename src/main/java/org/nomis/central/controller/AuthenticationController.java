package org.nomis.central.controller;

import jakarta.mail.MessagingException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.controller.vm.LoginVM;
import org.nomis.central.domain.dto.AuthenticationResponse;
import org.nomis.central.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
@RequiredArgsConstructor
public class AuthenticationController {
    private final UserService userService;
    private static final String BASE_VERSION = "/api/v1";


    @PostMapping(BASE_VERSION + "/authenticate")
    public ResponseEntity<AuthenticationResponse> authenticate(@RequestBody @Valid LoginVM loginVM){
        return  ResponseEntity.ok(userService.authenticate(loginVM));
    }

    @GetMapping(BASE_VERSION + "/activate-account/{token}")
    public ResponseEntity<AuthenticationResponse> activateAccount(@PathVariable("token") String token) throws MessagingException {
        return ResponseEntity.ok(userService.verifyAccount(token));
    }

    @GetMapping(BASE_VERSION + "/verify-mfa/{mfaToken}")
    public ResponseEntity<AuthenticationResponse> verifyMfaToken(@PathVariable("mfaToken") String mfaToken) {
        log.info("Verifying MFA token");
        return ResponseEntity.ok(userService.verifyMfaToken(mfaToken));
    }


}
