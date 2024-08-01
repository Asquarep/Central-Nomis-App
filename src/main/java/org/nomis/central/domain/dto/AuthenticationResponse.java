package org.nomis.central.domain.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AuthenticationResponse {
    private String token;
    private Boolean MFAEnabled;
    private Boolean isVerified;
}
