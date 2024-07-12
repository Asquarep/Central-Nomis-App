package org.nomis.central.controller.vm;

import jakarta.validation.constraints.Size;
import lombok.*;
import org.nomis.central.domain.dto.RegistrationRequest;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class ManagedUserVM extends RegistrationRequest {
    @Size(min = 8, max = 20, message = "password must be between 8 and 20 characters")
    private String password;
}
