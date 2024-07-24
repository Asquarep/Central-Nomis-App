package org.nomis.central.domain.dto;

import lombok.*;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class UserResponse {
    private Long id;
    private String firstName;
    private String lastName;
    private String username;
    private String email;
    private String phoneNumber;
    private boolean verified;
    private UUID userUuid;
    private List<String> roles;
    private List<String> permissions;
//    private List<Long> organisationIds;
    private List<Long> cboProjectIds;
    private String currentOrganisationUnitName;
    private Long currentOrganisationUnitId;

    private Long currentCboProjectId;
    private int archived;

}
