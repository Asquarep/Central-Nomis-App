package org.nomis.central.controller;


import lombok.RequiredArgsConstructor;
import org.nomis.central.dto.ApiResponse;
import org.nomis.central.dto.RegistrationRequest;
import org.nomis.central.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController("user")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;


    @PostMapping("/getUser/{UserUuId}")
    public ResponseEntity<ApiResponse> getUserByUserUuId(@PathVariable("UserUuId") String userUuId){
        return ResponseEntity.ok(userService.findByUserUuId(userUuId));
    }

    @PutMapping("/updateUser/{userId}")
    public ResponseEntity<ApiResponse> updateUser(@PathVariable("userId") Long userId, RegistrationRequest request){
        return ResponseEntity.ok(userService.updateUser(userId, request));
    }


    @GetMapping("/getAllUsers")
    public ResponseEntity<ApiResponse> getAllUsers(){
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/getUser/{userId}")
    public ResponseEntity<ApiResponse> getUser(@PathVariable("userId")String userId){
        return ResponseEntity.ok(userService.findByUserUuId(userId));
    }


}
