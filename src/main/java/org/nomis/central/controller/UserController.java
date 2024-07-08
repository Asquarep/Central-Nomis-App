package org.nomis.central.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.dto.ApiResponse;
import org.nomis.central.dto.RegistrationRequest;
import org.nomis.central.dto.UserResponse;
import org.nomis.central.exception.UserNotFoundException;
import org.nomis.central.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@Slf4j
@RequestMapping("/users")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;


    @PostMapping("/getUser/{UserUuId}")
    public ResponseEntity<ApiResponse> getUserByUserUuId(@PathVariable("UserUuId") String userUuId){
        return ResponseEntity.ok(userService.findByUserUuId(userUuId));
    }


    @PutMapping("/updateUser")
    public ResponseEntity<ApiResponse> updateUser(@RequestBody @Valid RegistrationRequest request) {
        ApiResponse apiResponse = userService.updateUser(request);
        return ResponseEntity.ok(apiResponse);
    }


    @GetMapping("/getAllUsers")
    public ResponseEntity<ApiResponse> getAllUsers(){
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/getUser/{userId}")
    public ResponseEntity<ApiResponse> getUser(@PathVariable("userId")String userId){
        return ResponseEntity.ok(userService.findByUserUuId(userId));
    }


    @GetMapping("/account")
    public ResponseEntity<UserResponse> getAccount() {
        log.info("Entering the account controller...");
        try {
            UserResponse userResponse = userService.getCurrentUserDetails();
            return ResponseEntity.ok(userResponse);
        } catch (UserNotFoundException e) {
            log.error("User not found", e);
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            log.error("An error occurred", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


}
