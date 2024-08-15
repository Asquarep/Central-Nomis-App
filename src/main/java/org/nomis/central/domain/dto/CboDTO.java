package org.nomis.central.domain.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.nomis.central.domain.entity.Cbo;



@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CboDTO {
    private Long id;
    @NotBlank(message = "name is mandatory")
    private String name;
    @NotBlank(message = "description is mandatory")
    private String description;
    private String code;
    private Integer archived;

    public static CboDTO fromEntity(Cbo cbo){
        return CboDTO.builder()
                .id(cbo.getId())
                .name(cbo.getName())
                .description(cbo.getDescription())
                .code(cbo.getCode())
                .archived(cbo.getArchived())
                .build();
    }

}
