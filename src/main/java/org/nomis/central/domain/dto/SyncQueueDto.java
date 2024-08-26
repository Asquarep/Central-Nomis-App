package org.nomis.central.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SyncQueueDto {

    private Long id;

    private String fileName;

    private String tableName;

    private Long organisationUnitId;

    private LocalDateTime dateCreated;

    private Long processed;

    private Long receivedSize;

    private Integer processedSize;

    private String createdBy;
    private UUID uuid;
    private String facilityName;
}
