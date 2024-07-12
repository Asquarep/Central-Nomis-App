package org.nomis.central.domain.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApiResponse {

    private String statusCode;
    private String message;
    private Object data;

}
