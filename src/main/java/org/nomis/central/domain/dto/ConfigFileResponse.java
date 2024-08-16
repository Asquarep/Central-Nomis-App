package org.nomis.central.domain.dto;


import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ConfigFileResponse {
    private String statusCode;
    private String Message;
    private String version;
}
