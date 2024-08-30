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

import static org.springframework.web.bind.annotation.RequestMethod.POST;


@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/sync")
public class SyncController {


    private final SyncQueueServiceImpl syncService;





    @PostMapping(path = "/upload", consumes = { MediaType.MULTIPART_FORM_DATA_VALUE })
    public ResponseEntity<Set<String>> upload(
            @RequestHeader("genkey") String genKey,
            @RequestHeader(value = "appKey",required = false) String appKey,
            @RequestHeader(value = "version", required = false) String version,
            @RequestHeader(value = "configVersion", required = false) String configVersion,
            @RequestHeader(value = "historyUuid", required = false) String historyUuid,
            @RequestPart(value = "file", required = false) MultipartFile file,
            @RequestParam(value = "cboProjectId", required = false) String cboProjectId) throws IOException {

        return syncService.upload(genKey, appKey, version, configVersion, historyUuid, file, cboProjectId);
    }


}
