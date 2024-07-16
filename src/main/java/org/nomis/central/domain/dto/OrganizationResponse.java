package org.nomis.central.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrganizationResponse {

    private Long id;
    private String name;
    private String description;
    //private String type;
    private String organizationUuid;
    private List<SubOrganizationResponse> subOrganizations;
}
