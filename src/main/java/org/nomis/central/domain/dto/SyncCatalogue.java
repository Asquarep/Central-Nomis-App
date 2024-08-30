package org.nomis.central.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class SyncCatalogue {

    private Long ipCode;
    private String ipName;
    private Long cboProjectId;
    private String cboProjectName;
    private String state;
    private String lga;
    private LocalDateTime lastSyncDate;
    private String syncStatus;
    private UUID syncQueueUuid;
    private String syncedBy;
    private String version;
    private Integer success;
    private Integer error;
}
