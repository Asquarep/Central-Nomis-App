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
    @Pattern(regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!])(?=\\S+$).{8,20}$",
            message = "Password must contain at least one digit, " +
                    "one lowercase letter, one uppercase letter, " +
                    "and one special character")
    @Size(min = 8, max = 20, message = "password must be between 8 and 20 characters")
    private String password;
    @NotEmpty(message = "email is required")
    @Email(message = "email is invalid")
    @NotBlank(message = "email is required")
    private String email;

    private Boolean rememberMe=false;
}
