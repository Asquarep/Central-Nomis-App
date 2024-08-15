package org.nomis.central.domain.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.nomis.central.domain.entity.CboProjectLocation;


import java.util.UUID;

@Data
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class CboProjectLocationDTO {
    private Long id;
    @NotNull(message = "cboProjectId is mandatory")
    private Long cboProjectId;
    private Integer archived;
    @NotNull(message = "organisationUnitId is mandatory")
    private Long organisationUnitId;
    private String organisationUnitName;
    private UUID uid;

    public static CboProjectLocationDTO fromEntity(CboProjectLocation entity){
        return CboProjectLocationDTO.builder()
                .id(entity.getId())
                .cboProjectId(entity.getCboProjectId())
                .organisationUnitId(entity.getOrganisationUnitId())
                .archived(entity.getArchived())
                .uid(UUID.fromString(entity.getUid()))
                .build();
    }
}
