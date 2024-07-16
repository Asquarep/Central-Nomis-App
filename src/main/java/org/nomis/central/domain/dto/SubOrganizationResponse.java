package org.nomis.central.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SubOrganizationResponse {
    private String name;
    private String description;
    private String subOrganizationUuid;
    private String type;
}
