package org.nomis.central.service;

import org.nomis.central.dto.ApiResponse;
import org.nomis.central.dto.UserRequest;
import org.nomis.central.dto.AuthenticationResponse;
import org.nomis.central.dto.RegistrationRequest;
import org.springframework.stereotype.Service;

@Service
public interface UserService {


    ApiResponse register(RegistrationRequest request);

    AuthenticationResponse authenticate(UserRequest request);

    void activateAccount(String token);

    ApiResponse findByUserUuId(String userUuId);
}
