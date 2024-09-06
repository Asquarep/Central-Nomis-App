package org.nomis.central.controller.vm;

import jakarta.validation.constraints.*;
import lombok.*;



@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoginVM {
    @NotEmpty(message = "password is required")
    @NotBlank(message = "password is required")
    private String password;
    @NotEmpty(message = "email is required")
    @Email(message = "email is invalid")
    @NotBlank(message = "email is required")
    private String email;

    private Boolean rememberMe=false;
}
