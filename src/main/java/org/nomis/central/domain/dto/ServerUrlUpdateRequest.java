package org.nomis.central.domain.dto;


import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ServerUrlUpdateRequest {
    @NotNull(message = "version required")
    private String version;
    @NotNull(message = "version required")
    private String newServerUrl;
}

