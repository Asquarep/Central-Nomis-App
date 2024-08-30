package org.nomis.central.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FileDetail {

    private String history;
    private String tracker;
    private String fileName;
    private String version;
    private String genKey;
    private String uid;
    private String appKey;
}
