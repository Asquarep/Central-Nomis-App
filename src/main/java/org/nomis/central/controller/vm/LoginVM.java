package org.nomis.central.controller.vm;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.*;

import javax.validation.constraints.NotNull;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoginVM {
    @NotEmpty(message = "password is required")
    @NotBlank(message = "password is required")
    @Size(min = 8, max = 20, message = "password must be between 8 and 20 characters")
    private String password;
    @NotEmpty(message = "email is required")
    @Email(message = "email is invalid")
    @NotBlank(message = "email is required")
    private String email;

    private Boolean rememberMe=false;
}
