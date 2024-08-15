package org.nomis.central.domain.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.nomis.central.domain.entity.Implementer;


import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ImplementerDTO {
    private Long id;
    @NotBlank(message = "name is mandatory")
    private String name;
    private String description;
    private String code;
    private UUID uid;
    private String mechanism;
    private String mechanismId;
    private Integer archived;

    public ImplementerDTO(Long id, String name, String description, String code) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.code = code;
    }

    public ImplementerDTO(Long id, String name, String description, String code, String mechanism, String mechanismId, Integer archived) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.code = code;
        this.mechanism = mechanism;
        this.mechanismId = mechanismId;
        this.archived = archived;
    }

    public static ImplementerDTO fromEntity(Implementer implementer){
        return ImplementerDTO.builder()
                .id(implementer.getId())
                .name(implementer.getName())
                .description(implementer.getDescription())
                .code(implementer.getCode())
//                .uid(UUID.fromString(implementer.getUid()))
                .mechanism(implementer.getMechanism())
                .mechanismId(implementer.getMechanismId())
                .archived(implementer.getArchived())
                .build();
    }
}
