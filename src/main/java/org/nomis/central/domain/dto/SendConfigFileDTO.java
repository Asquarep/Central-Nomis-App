package org.nomis.central.domain.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDateTime;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SendConfigFileDTO {

    @NotBlank(message ="version cannot be empty")
    private String version;
    @NotBlank(message ="query cannot be empty")
    private String query;
    @NotBlank(message ="query cannot be empty")
    private Object requiredFields;

}
