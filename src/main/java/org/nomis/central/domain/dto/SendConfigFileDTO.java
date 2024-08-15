package org.nomis.central.domain.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SendConfigFileDTO {
    private String id;
    @NotBlank(message ="version cannot be empty")
    private String version;
    @NotBlank(message ="query cannot be empty")
    private String query;
    @NotNull(message ="query cannot be empty")
    private List<RequireFieldsDTO> requiredFields;
}
