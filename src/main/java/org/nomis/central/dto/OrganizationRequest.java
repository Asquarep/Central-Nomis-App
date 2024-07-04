package org.nomis.central.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;
import org.nomis.central.entity.SubOrganization;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrganizationRequest {
    @NotEmpty(message = "name is required")
    @NotBlank(message = "name is required")
    private String name;
    @NotEmpty(message = "description is required")
    @NotBlank(message = "description is required")
    private String description;
    @NotEmpty(message = "type is required")
    @NotBlank(message = "type is required")
    private String type;
    private List<SubOrganization> subOrganizations;
}
