package org.nomis.central.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.nomis.central.domain.entity.CaseManager;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CaseManagerDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String designation;
    private String phoneNumber;
    private String gender;
    private Integer archived;
    private Long cboProjectId;

    public CaseManagerDTO(String firstName, String lastName, String designation, String phoneNumber, String gender, int archived) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.designation = designation;
        this.phoneNumber = phoneNumber;
        this.gender = gender;
        this.archived = archived;
    }

    public CaseManagerDTO(String firstName, String lastName, String designation, String phoneNumber, String gender,
                          int archived, Long cboProjectId) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.designation = designation;
        this.phoneNumber = phoneNumber;
        this.gender = gender;
        this.archived = archived;
        this.cboProjectId = cboProjectId;
    }

    public static CaseManagerDTO fromEntity(CaseManager caseManager){
        return CaseManagerDTO.builder()
                .id(caseManager.getId())
                .firstName(caseManager.getFirstName())
                .lastName(caseManager.getLastName())
                .designation(caseManager.getDesignation())
                .phoneNumber(caseManager.getPhoneNumber())
                .gender(caseManager.getGender())
                .archived(caseManager.getArchived())
                .build();
    }
}
