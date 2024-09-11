package org.nomis.central.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.dto.ApiResponse;
import org.nomis.central.domain.dto.SyncServerRequestDto;
import org.nomis.central.service.SyncServerConfigService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@Slf4j
public class SyncServerConfigController {
    private static final String BASE_VERSION = "/api/v1/sync-server-config";

    private final SyncServerConfigService syncServerConfigService;


    @PostMapping(BASE_VERSION )
    public ResponseEntity<ApiResponse> createSyncServerConfig(@RequestBody @Valid SyncServerRequestDto syncServerRequest){
        return ResponseEntity.ok(syncServerConfigService.saveSyncServerConfig(syncServerRequest));
    }

    @PutMapping(BASE_VERSION+ "/update/{uid}")
    public ResponseEntity<ApiResponse> updateSyncServerConfig(@Valid @PathVariable("uid") UUID uid, @RequestBody SyncServerRequestDto syncServerRequest){
        return ResponseEntity.ok(syncServerConfigService.updateSyncServerConfig(uid,syncServerRequest));
    }

    @GetMapping(BASE_VERSION+ "/all")
    public ResponseEntity<ApiResponse> getAllSyncServerConfig(){
        return ResponseEntity.ok(syncServerConfigService.getAllSyncServerConfig());
    }

    @GetMapping(BASE_VERSION + "/{serverName}")
    public ResponseEntity<ApiResponse> getSyncServerConfigByServerName(@PathVariable("serverName")String serverName){
        return ResponseEntity.ok(syncServerConfigService.getSyncServerConfigByServerName(serverName));
    }


}
