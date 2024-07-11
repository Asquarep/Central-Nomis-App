package org.nomis.central.dto;



import jakarta.validation.constraints.*;
import lombok.*;
import org.nomis.central.entity.OrganisationUnit;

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
    @Email(regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$",
            message = "Please provide a valid email address")
    @Size(min = 8, max = 20, message = "password must be between 8 and 20 characters")
    private String password;
    @NotEmpty(message = "email is required")
    @Email(message = "email is invalid")
    @NotBlank(message = "email is required")
    private String email;
    @NotEmpty(message = "phone number is required")
    @NotBlank(message = "phone number is required")
    private String phoneNumber;
    private List<String> roleNames;
    @NotEmpty(message = "organization is required")
    @NotBlank(message = "organization is required")
    private String  organizationName;
    private Long organisationId;
    private List<Long> organisationIds;

}


