package org.nomis.central.domain.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.nomis.central.domain.entity.CboProject;


import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class CboProjectDTO {
    private Long id;
    @NotNull(message = "cboId is mandatory")
    private Long cboId;
    @NotNull(message = "donorId is mandatory")
    private Long donorId;
    @NotNull(message = "implementerId is mandatory")
    private Long implementerId;
    @NotNull(message = "organisationUnitIds is mandatory")
    private List<Long> organisationUnitIds;
    private String cboName;
    private String donorName;
    private String implementerName;
//    private String organisationUnitName;
    @NotBlank(message = "description is mandatory")
    private String description;
//    private List organisationUnits;
    private Integer archived;
    private UUID uid;

    public CboProjectDTO(Long id, Long cboId, Long donorId, Long implementerId,
                         List<Long> organisationUnitIds, String cboName, String donorName, String implementerName,
                         String organisationUnitName, String description, List organisationUnits, int archived) {
        this.id = id;
        this.cboId = cboId;
        this.donorId = donorId;
        this.implementerId = implementerId;
        this.organisationUnitIds = organisationUnitIds;
        this.cboName = cboName;
        this.donorName = donorName;
        this.implementerName = implementerName;
//        this.organisationUnitName = organisationUnitName;
        this.description = description;
//        this.organisationUnits = organisationUnits;
        this.archived = archived;
    }

    public CboProjectDTO(Long id, Long cboId, Long donorId, Long implementerId, List<Long> organisationUnitIds, String description, int archived) {
        this.id = id;
        this.cboId = cboId;
        this.donorId = donorId;
        this.implementerId = implementerId;
        this.organisationUnitIds = organisationUnitIds;
        this.description = description;
        this.archived = archived;
    }

    public CboProjectDTO(Long id, Long cboId, Long donorId, Long implementerId, List<Long> organisationUnitIds, String description, int archived, UUID uid) {
        this.id = id;
        this.cboId = cboId;
        this.donorId = donorId;
        this.implementerId = implementerId;
        this.organisationUnitIds = organisationUnitIds;
        this.description = description;
        this.archived = archived;
        this.uid = uid;
    }

    public static CboProjectDTO fromEntity(CboProject cboProject) {
        return CboProjectDTO.builder()
                .id(cboProject.getId())
                .cboId(cboProject.getCboId())
                .donorId(cboProject.getDonorId())
                .implementerId(cboProject.getImplementerId())
                .description(cboProject.getDescription())
                .cboName(cboProject.getCboByCboId() == null ? null: cboProject.getCboByCboId().getName())
                .donorName(cboProject.getDonorByDonorId() == null ? null: cboProject.getDonorByDonorId().getName())
                .implementerName(cboProject.getImplementerByImplementerId() == null ? null: cboProject.getImplementerByImplementerId().getName())
                .uid(UUID.fromString(cboProject.getUid()))
                .build();
    }

}
