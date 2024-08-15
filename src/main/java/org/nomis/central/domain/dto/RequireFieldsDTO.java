package org.nomis.central.domain.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.ArrayList;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RequireFieldsDTO {
    @NotBlank
    private String id;
    @NotBlank
    private String configFileId;
    @NotBlank
    private String path;
    @NotBlank
    private String type;

}
