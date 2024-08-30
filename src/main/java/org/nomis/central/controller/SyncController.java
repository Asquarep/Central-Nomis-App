package org.nomis.central.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.dto.SyncCatalogue;
import org.nomis.central.service.SyncPerIp;
import org.nomis.central.service.impl.SyncServiceImpl;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;


@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/sync")
public class SyncController {


//    private final SyncServiceImpl syncService;
    private final SyncServiceImpl syncService;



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

    @GetMapping(value = "/implementer/sync-catalogue")
    public ResponseEntity<List<SyncCatalogue>> getSyncCatalogueByIp(@RequestParam Long implementerId){
        return ResponseEntity.ok(syncService.getSyncCatalogueByIp(implementerId));
    }

    @GetMapping(value = "/implementer/sync-catalogue/date-range")
    public ResponseEntity<List<SyncCatalogue>> getSyncCatalogueByIpInDateRange(@RequestParam Long implementerId,
                                                                               @RequestParam @DateTimeFormat(pattern = "dd-MM-yyyy") LocalDate start,
                                                                               @RequestParam @DateTimeFormat(pattern = "dd-MM-yyyy") LocalDate end){
        return ResponseEntity.ok(syncService.getSyncCatalogueByIpInDateRange(implementerId,start, end));
    }


    @GetMapping(value = "/cboProject/sync-catalogue")
    public ResponseEntity<List<SyncCatalogue>> getSyncCatalogueCboProject(@RequestParam Long cboProjectId){
        return ResponseEntity.ok(syncService.getSyncCatalogueCboProject(cboProjectId));
    }


    @GetMapping(value = "/cboProject/sync-catalogue/date-range")
    public ResponseEntity<List<SyncCatalogue>> getSyncCatalogueByFacilities(@RequestParam Long ipCode,
                                                                            @RequestParam @DateTimeFormat(pattern = "dd-MM-yyyy") LocalDate start,
                                                                            @RequestParam @DateTimeFormat(pattern = "dd-MM-yyyy") LocalDate end){
        return ResponseEntity.ok(syncService.getSyncCatalogueByCboProjects(ipCode, start, end));
    }

    @GetMapping(value = "/facility/sync-catalogue/facility/date-range")
    public ResponseEntity<List<SyncCatalogue>> getSyncCatalogueByFacilitId(@RequestParam String facilityId,
                                                                           @RequestParam @DateTimeFormat(pattern = "dd-MM-yyyy") LocalDate start,
                                                                           @RequestParam @DateTimeFormat(pattern = "dd-MM-yyyy") LocalDate end){
        return ResponseEntity.ok(syncService.getSyncCatalogueByCboProjectIdDateRange(facilityId, start, end));
    }


}
