package org.nomis.central.domain.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.nomis.central.domain.entity.Donor;


import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DonorDTO {
    private Long id;
    @NotBlank(message = "name is mandatory")
    private String name;
    private String description;
    private String code;
    private Integer archived;
    private UUID uid;

    public DonorDTO(Long id, String name, String description, String code, int archived) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.code = code;
        this.archived = archived;
    }

    public static DonorDTO fromEntity(Donor entity) {
        return DonorDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .code(entity.getCode())
                .archived(entity.getArchived())
                .uid(UUID.fromString(entity.getUid()))
                .build();
    }
}
