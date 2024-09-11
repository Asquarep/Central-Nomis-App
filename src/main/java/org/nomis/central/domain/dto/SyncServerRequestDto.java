package org.nomis.central.domain.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SyncServerRequestDto {

    @NotBlank(message = "server name is required")
    @NotNull(message = "server name is required")
    private String serverName;
    @NotBlank(message = "server name is required")
    @NotNull(message = "server name is required")
    private String url;
}
