package org.nomis.central.service;

import org.nomis.central.dto.ApiResponse;
import org.nomis.central.dto.RegistrationRequest;
import org.springframework.stereotype.Service;

@Service
public interface AuthenticationService {


    ApiResponse register(RegistrationRequest request);
}
