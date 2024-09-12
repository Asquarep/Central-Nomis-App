package org.nomis.central.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SyncQueueTrackerDto {

    private UUID queueUuid;
    private String fileName;
    private Integer recordSize;
    private String status;
    private LocalDateTime timeCreated;
    private Integer archived;
    private String cboProjectId;
    private String createdBy;
    private UUID historyUuid;
    private UUID uuid;
    private String errorMessage;

}
