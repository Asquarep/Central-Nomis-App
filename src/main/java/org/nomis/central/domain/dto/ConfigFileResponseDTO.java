package org.nomis.central.domain.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.List;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ConfigFileResponseDTO {
    private String id;
    private String version;
    private Boolean active;
    private String serverUrl;
    private String appKey;
    private String query;
    private List<RequireFieldsDTO> requiredFields;
}
