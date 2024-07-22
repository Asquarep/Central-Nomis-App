package org.nomis.central.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.nomis.central.domain.entity.OrganisationUnit;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrganizationResponse {

    private Long id;
    private String name;
    private String description;
    //private String type;
    private String organizationUuid;
    private List<SubOrganizationResponse> subOrganizations;

    public static OrganizationResponse fromEntity(OrganisationUnit organisationUnit){
        return OrganizationResponse.builder()
                .id(organisationUnit.getId())
                .description(organisationUnit.getDescription())
                .name(organisationUnit.getName())
                .organizationUuid(organisationUnit.getOrganizationUuid())
                .build();
    }
}
