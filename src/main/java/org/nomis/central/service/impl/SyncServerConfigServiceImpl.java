package org.nomis.central.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.dto.ApiResponse;
import org.nomis.central.domain.dto.SyncServerRequestDto;
import org.nomis.central.domain.entity.SyncServerConfig;
import org.nomis.central.exception.EntityAlreadyExistException;
import org.nomis.central.exception.EntityNotFoundException;
import org.nomis.central.repository.SyncServerConfigRepository;
import org.nomis.central.service.SyncServerConfigService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Service
@RequiredArgsConstructor
@Slf4j
public class SyncServerConfigServiceImpl implements SyncServerConfigService {


    private final SyncServerConfigRepository syncServerConfigRepository;


    @Override
    public ApiResponse saveSyncServerConfig(SyncServerRequestDto syncServerRequest) {

        Optional<SyncServerConfig> existingServer = syncServerConfigRepository.
                findByServerName(syncServerRequest.getServerName());

        if (existingServer.isPresent()){
            throw new EntityAlreadyExistException("server with name " + syncServerRequest.getServerName() + " already exist");
        }

        SyncServerConfig syncServerConfig = getSyncServerConfig(syncServerRequest);

        SyncServerConfig save = syncServerConfigRepository.save(syncServerConfig);
        log.info("saved to sync server config successfully: {}", save);

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.OK.value()))
                .message("Success")
                .data(syncServerConfig)
                .build();

    }

    private SyncServerConfig getSyncServerConfig(SyncServerRequestDto syncServerRequest) {
        SyncServerConfig syncServerConfig = new SyncServerConfig();
        syncServerConfig.setServerName(syncServerRequest.getServerName());
        syncServerConfig.setUrl(syncServerRequest.getUrl());
        return syncServerConfig;
    }


    @Override
    public ApiResponse updateSyncServerConfig(UUID uid, SyncServerRequestDto syncServerRequest) {

        Optional<SyncServerConfig> existingServer = syncServerConfigRepository.
                findById(uid);

        if (existingServer.isEmpty()){
            throw new EntityNotFoundException(
                    "server with name " + syncServerRequest.getServerName() + " already exist");
        }

        SyncServerConfig syncServerConfig = getSyncServerConfig(syncServerRequest);

        syncServerConfigRepository.save(syncServerConfig);

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.OK.value()))
                .message("updated Successfully")
                .data(syncServerConfig)
                .build();

    }

    @Override
    public ApiResponse getAllSyncServerConfig() {

        List<SyncServerConfig> allConfigs = syncServerConfigRepository.findAll();

        if(allConfigs.isEmpty()){
            throw new EntityNotFoundException("no sync Config Servers found");
        }

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.OK.value()))
                .message("success")
                .data(allConfigs)
                .build();

    }

    @Override
    public ApiResponse getSyncServerConfigByServerName(String serverName) {

        SyncServerConfig syncServerConfig = syncServerConfigRepository.findByServerName(serverName).orElseThrow(
                ()-> new EntityNotFoundException("no sync server with the name " + serverName+"\n"+
                        " ensure to check the name and try again")
        );

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.OK))
                .message("success")
                .data(syncServerConfig)
                .build();
    }

}
