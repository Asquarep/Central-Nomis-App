package org.nomis.central.service;

import org.nomis.central.domain.dto.ApiResponse;
import org.nomis.central.domain.dto.SyncServerRequestDto;

import java.util.UUID;

public interface SyncServerConfigService {

    ApiResponse saveSyncServerConfig(SyncServerRequestDto syncServerRequest);

    ApiResponse updateSyncServerConfig(UUID uid, SyncServerRequestDto syncServerRequest);

    ApiResponse getAllSyncServerConfig();

    ApiResponse getSyncServerConfigByServerName(String serverName);
}
