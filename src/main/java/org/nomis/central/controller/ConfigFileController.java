package org.nomis.central.controller;


import com.fasterxml.jackson.core.JsonProcessingException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.dto.SendConfigFileDTO;
import org.nomis.central.domain.dto.ConfigFileResponse;
import org.nomis.central.domain.entity.ConfigFile;
import org.nomis.central.service.ConfigFileService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@Slf4j
public class ConfigFileController {

    private static final String BASE_VERSION = "/api/v1/config-file";

    private final ConfigFileService configFileService;

    /*@PostMapping(path =BASE_VERSION + "/upload" , consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ConfigFileResponse> uploadConfiguration(@RequestPart("file") MultipartFile file) {
        log.info("entering the config controller...");
        return ResponseEntity.ok(configFileService.uploadConfiguration(file));
    }*/

    @PostMapping(path =BASE_VERSION , consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ConfigFileResponse> uploadJsonConfiguration(@Valid @RequestBody SendConfigFileDTO sendConfigFileDTO) throws JsonProcessingException {
        log.info("entering the config controller...");
        return ResponseEntity.ok(configFileService.uploadJsonConfiguration(sendConfigFileDTO));
    }

    @GetMapping(BASE_VERSION +"/all")
    public ResponseEntity<List<ConfigFile>> getAllConfigurationFiles() {
        return ResponseEntity.ok(configFileService.getAllConfigurationFiles());
    }



//    @PutMapping(BASE_VERSION + "/update-server-url")
//    public ResponseEntity<ConfigFileResponse> updateServerUrl(@RequestBody ServerUrlUpdateRequest request) {
//        return ResponseEntity.ok(configFileService.updateServerUrl(request.getVersion(), request.getNewServerUrl()));
//
//    }

}
