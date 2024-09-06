package org.nomis.central.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.dto.*;
import org.nomis.central.service.ConfigFileService;
import org.springframework.data.domain.Pageable;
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

    @PostMapping(path =BASE_VERSION , consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ConfigFileResponse> uploadJsonConfiguration(@Valid @RequestBody SendConfigFileDTO sendConfigFileDTO) {
        return ResponseEntity.ok(configFileService.uploadJsonConfiguration(sendConfigFileDTO));
    }

    @GetMapping(BASE_VERSION + "/{id}")
    public ResponseEntity<ConfigFileResponseDTO> downloadConfigFile(@PathVariable String id) {
        return ResponseEntity.ok(configFileService.downloadConfigFile(id));
    }

    @GetMapping(BASE_VERSION)
    public ResponseEntity<List<SingleConfigFileResponseDTO>> getAllConfigFiles() {
        return ResponseEntity.ok(configFileService.getAllConfigFiles());
    }

    @GetMapping(BASE_VERSION + "/{id}/required-fields")
    public ResponseEntity<List<RequireFieldsDTO>> getRequireFields(@PathVariable String id) {
        return ResponseEntity.ok(configFileService.getRequireFields(id));
    }

    @GetMapping(BASE_VERSION + "/{id}/app-key")
    public ResponseEntity<String> getAppKey(@PathVariable String id) {
        return ResponseEntity.ok(configFileService.getAppKey(id));
    }

    @GetMapping( "/page-query")
    public ResponseEntity<PageDTO> pageQueryConfigFile(Pageable pageable) {
        return ResponseEntity.ok(configFileService.getPageQueryConfigFile(pageable));
    }
}
