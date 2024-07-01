package org.nomis.central.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrganizationRequest {
    private String name;
    private String description;
    private String type;
    private List<String> subOrganizationNames;
}
