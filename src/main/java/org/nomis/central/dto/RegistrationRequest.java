package org.nomis.central.dto;



import jakarta.validation.constraints.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RegistrationRequest{

    @NotEmpty(message = "First name is required")
    @NotBlank(message = "First name is required")
    private String firstName;
    @NotEmpty(message = "last name is required")
    @NotBlank(message = "last name is required")
    private String  lastName;
    @NotEmpty(message = "username is required")
    @NotBlank(message = "username is required")
    private String username;
    @NotEmpty(message = "password is required")
    @NotBlank(message = "password is required")
    @Size(min = 8, max = 20, message = "password must be between 8 and 20 characters")
    private String password;
    @NotEmpty(message = "email is required")
    @Email(message = "email is invalid")
    @NotBlank(message = "email is required")
    private String email;
    @NotEmpty(message = "phone number is required")
    @NotBlank(message = "phone number is required")
    private String phoneNumber;
    @NotEmpty(message = "role number is required")
    @NotBlank(message = "role number is required")
    private List<String> roleNames;
    @NotEmpty(message = "role number is required")
    @NotBlank(message = "role number is required")
    private String organizationName;


}


