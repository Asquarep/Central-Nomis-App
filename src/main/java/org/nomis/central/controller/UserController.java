package org.nomis.central.controller;


import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.dto.ApiResponse;
import org.nomis.central.dto.RegistrationRequest;
import org.nomis.central.dto.UserResponse;
import org.nomis.central.entity.User;
import org.nomis.central.exception.UserNotFoundException;
import org.nomis.central.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.Optional;

import static org.nomis.central.mapper.ApiMapper.mapUserToResponse;

@RestController
@Slf4j
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;


    @PostMapping("/getUser/{UserUuId}")
    public ResponseEntity<ApiResponse> getUserByUserUuId(@PathVariable("UserUuId") String userUuId){
        return ResponseEntity.ok(userService.findByUserUuId(userUuId));
    }

    @PutMapping("/updateUser")
    public ResponseEntity<ApiResponse> updateUser(@Valid @RequestBody  RegistrationRequest request){
        log.info("entering the update controller");
        return ResponseEntity.ok(userService.updateUser(request));
    }


    @GetMapping("/getAllUsers")
    public ResponseEntity<ApiResponse> getAllUsers(){
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/getUser/{userId}")
    public ResponseEntity<ApiResponse> getUser(@PathVariable("userId")String userId){
        return ResponseEntity.ok(userService.findByUserUuId(userId));
    }


    @GetMapping( "/account")
    public UserResponse getAccount(){
        log.info("Log 1");
        Optional<User> optionalUser = userService.getUserWithRoles();
        log.info("log 2");
        if(optionalUser.isEmpty()){

            throw new UserNotFoundException("user not found");

        } else{
            return mapUserToResponse(optionalUser.get());


        }
    }


}
