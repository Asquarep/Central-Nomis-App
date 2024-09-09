package org.nomis.central.domain.dto;



import jakarta.validation.constraints.*;
import lombok.*;

import java.util.ArrayList;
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
    @NotBlank(message = "user name is required")
    private String  username;
    @NotEmpty(message = "email is required")
    @Email(message = "email is invalid")
    @Email(regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$",
            message = "Please provide a valid email address")
    @NotBlank(message = "email is required")
    private String email;
    @NotEmpty(message = "phone number is required")
    @NotBlank(message = "phone number is required")
    @Size(min = 11, max = 11, message = "Phone number must be exactly 11 digits")
    @Pattern(regexp = "^[0-9]+$", message = "Phone number must contain only digits")
    private String phoneNumber;
    private List<String> roles = new ArrayList<>();
    @NotEmpty(message = "organization is required")
    @NotBlank(message = "organization is required")
    private String  organizationName;
    private Long organisationId;
    private List<Long> cboProjectIds;

}


