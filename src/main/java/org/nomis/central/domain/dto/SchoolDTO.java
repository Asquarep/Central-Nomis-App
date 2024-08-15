package org.nomis.central.domain.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.nomis.central.domain.entity.School;


import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SchoolDTO {
    private Long id;
    @NotNull(message = "School state is required")
    private Long stateId;
    @NotNull(message = "School Lga is required")
    private Long lgaId;
    @NotNull(message = "School name is required")
    private String name;
    private String type;
    private String address;
    private Integer archived = 0;
    private UUID uid;
    private String stateName;
    private String lgaName;


    public SchoolDTO(Long id, Long stateId, Long lgaId, String name, String type, String address, Integer archived) {
        this.id = id;
        this.stateId = stateId;
        this.lgaId = lgaId;
        this.name = name;
        this.type = type;
        this.address = address;
        this.archived = archived;
    }

    public static SchoolDTO fromEntity(School school) {
        return SchoolDTO.builder()
                .id(school.getId())
                .stateId(school.getStateId())
                .lgaId(school.getLgaId())
                .name(school.getName())
                .type(school.getType())
                .address(school.getAddress())
                .archived(school.getArchived())
                .uid(school.getUid())
                .build();
    }
}
