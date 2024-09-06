package org.nomis.central.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import org.nomis.central.domain.dto.SyncQueueTrackerDto;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "sync_queue_tracker")
public class SyncQueueTracker extends Audit{

    @Id
    @Column(name = "id", updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "sync_queue_uuid",updatable = false)
    private UUID queueUuid;
    @Column(name = "file_name")
    private String fileName;
    @Column(name = "record_size")
    private Integer recordSize;
    @Column(name = "status")
    private String status;
    @Column(name = "time_created")
    private LocalDateTime timeCreated;
    @Column(name = "archived")
    private Integer archived;
    @Column(name = "cbo_project_id")
    private String cboProjectId;
    @Column(name = "created_by")
    private String createdBy;
    @Column(name = "history_uuid", updatable = false)
    private UUID historyUuid;
    @Basic
    @Column(name = "uuid", updatable = false, unique = true)
    private UUID uuid;
    @Column(name = "error_message")
    private String errorMessage;

    @PrePersist
    public void setUuid(){
        if(uuid == null) uuid = UUID.randomUUID();
    }


    public static SyncQueueTracker fromDto(SyncQueueTrackerDto dto) {
        SyncQueueTracker syncQueueTracker = new SyncQueueTracker();
        syncQueueTracker.setQueueUuid(dto.getQueueUuid());
        syncQueueTracker.setFileName(dto.getFileName());
        syncQueueTracker.setRecordSize(dto.getRecordSize());
        syncQueueTracker.setStatus(dto.getStatus());
        syncQueueTracker.setTimeCreated(dto.getTimeCreated());
        syncQueueTracker.setArchived(dto.getArchived());
        syncQueueTracker.setCboProjectId(dto.getCboProjectId());
        syncQueueTracker.setCreatedBy(dto.getCreatedBy());
        syncQueueTracker.setHistoryUuid(dto.getHistoryUuid());
        syncQueueTracker.setUuid(dto.getUuid());
        syncQueueTracker.setErrorMessage(dto.getErrorMessage());
        return syncQueueTracker;
    }


}
