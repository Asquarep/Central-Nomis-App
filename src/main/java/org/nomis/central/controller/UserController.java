package org.nomis.central.controller;


import lombok.RequiredArgsConstructor;
import org.nomis.central.dto.ApiResponse;
import org.nomis.central.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;


    @PostMapping("/getUser/{UserUuId}")
    public ResponseEntity<ApiResponse> getUserByUserUuId(@PathVariable("UserUuId") String userUuId){
        return ResponseEntity.ok(userService.findByUserUuId(userUuId));
    }
}
