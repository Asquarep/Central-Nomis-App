package org.nomis.central.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SimplifiedOrganizationResponse {

    private String name;
    private String description;
    private String type;
    private String organizationUuid;
}
