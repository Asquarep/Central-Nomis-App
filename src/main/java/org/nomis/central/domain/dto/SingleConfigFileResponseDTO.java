package org.nomis.central.domain.dto;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SingleConfigFileResponseDTO {
    private String id;
    private String version;
    private Boolean active;
    private String query;
    private LocalDateTime createdAt;
}
