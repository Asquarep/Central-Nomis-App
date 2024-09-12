package org.nomis.central.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;


@AllArgsConstructor
@NoArgsConstructor
@Data
public class CboProjectKeyDto {

    private UUID id;
    private String cboProjectId;
    private String publicKey;
    private String facilityName;
    private LocalDateTime createDate;
}
