package org.nomis.central.domain.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.nomis.central.domain.entity.ApplicationUserCboProject;


import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplicationUserCboProjectDTO {
    private Long id;
    @NotNull(message = "applicationUserId is mandatory")
    private Long applicationUserId;
    @NotEmpty(message = "cboProjectIds should not be empty")
    @NotNull(message = "cboProjectIds is mandatory")
    private List<Long> cboProjectIds;
    private UUID uid;

    public ApplicationUserCboProjectDTO(Long id, Long applicationUserId, List<Long> cboProjectIds) {
        this.id = id;
        this.applicationUserId = applicationUserId;
        this.cboProjectIds = cboProjectIds;
    }

    public static ApplicationUserCboProjectDTO fromEntity(ApplicationUserCboProject applicationUserCboProject){
        return ApplicationUserCboProjectDTO.builder()
                .id(applicationUserCboProject.getId())
                .applicationUserId(applicationUserCboProject.getApplicationUserId())
//                .cboProjectIds(applicationUserCboProject.getCboProjectIds())
                .build();
    }
}
