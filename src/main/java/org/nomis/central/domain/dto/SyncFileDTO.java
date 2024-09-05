package org.nomis.central.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;


@NoArgsConstructor
@Setter
@Getter
@AllArgsConstructor
public class SyncFileDTO {

    private UUID id;
    private String fileName;
    private String decryptedFileName;
    private String encryptionKey;
    private Integer processed;
    private String facilityId;
    private String historyId;
    private String trackerId;
    private LocalDateTime createDate = LocalDateTime.now();
    private LocalDateTime modifiedDate = LocalDateTime.now();
    private LocalDateTime ingestStartTime;
    private LocalDateTime ingestEndTime;
    private String ingestFileName;
    private String ingestTableName;
    private String ingestStatusCheck;
    private Integer jsonRecordCount;
    private String ingestErrorMessage;
}
