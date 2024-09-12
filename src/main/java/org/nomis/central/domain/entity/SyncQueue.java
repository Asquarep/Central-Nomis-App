package org.nomis.central.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "sync_queue")
public class SyncQueue extends Audit {

    @Id
    @Column(name = "id", updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Basic
    @Column(name = "file_name")
    @JsonIgnore
    private String fileName;

    @Basic
    @Column(name = "table_name")
    private String tableName;

    @Basic
    @Column(name = "cbo_project_id", updatable = false)
    private String cboProjectId;

    @CreatedDate
    @Column(name = "date_created", nullable = false, updatable = false)
    private LocalDateTime dateCreated;

    @LastModifiedDate
    @Column(name = "date_modified", nullable = false, updatable = false)
    private LocalDateTime dateModified;

    @Basic
    @Column(name = "processed")
    private Integer processed;

    @Basic
    @Column(name = "received_size")
    private Integer receivedSize;

    @Basic
    @Column(name = "processed_size")
    private Integer processedSize;

    @Basic
    @Column(name = "created_by")
    private String createdBy;

    @Basic
    @Column(name = "version")
    private String version;

    @Basic
    @Column(name = "message")
    private String message;

    @Basic
    @Column(name = "uuid")
    private UUID uuid;

    @Basic
    @Column(name = "gen_key")
    private String genKey;

    @Basic
    @Column(name = "history_uuid", unique = true, updatable = false)
    private UUID historyUuid;

    @PrePersist
    public void setUuid(){
        if(uuid == null) uuid = UUID.randomUUID();
    }
}


