package org.nomis.central.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.service.impl.SyncQueueServiceImpl;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Set;



@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/sync")
public class SyncController {


    private final SyncQueueServiceImpl syncService;
    public static final String VERSION = "2.2.2";
    public static final String CONFIG_VERSION = "1.9";




    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Set<String>> upload(
            @RequestHeader("genkey") String genKey,
            @RequestHeader(value = "appKey",required = false) String appKey,
            @RequestHeader(value = "version", required = false) String version,
            @RequestHeader(value = "configVersion", required = false) String configVersion,
            @RequestHeader(value = "historyUuid", required = false) String historyUuid,
            @RequestParam(value = "file", required = false) MultipartFile file,
            @RequestParam(value = "cboProjectId", required = false) String cboProjectId) throws IOException {

        return syncService.upload(genKey, appKey, version, configVersion, historyUuid, file, cboProjectId);
    }


}
