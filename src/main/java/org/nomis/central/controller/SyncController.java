package org.nomis.central.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.dto.SyncCatalogue;
import org.nomis.central.service.impl.SyncQueueServiceImpl;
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

import static org.nomis.central.service.impl.SyncQueueServiceImpl.CONFIG_VERSION;
import static org.springframework.web.bind.annotation.RequestMethod.POST;


@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/sync")
public class SyncController {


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



    @GetMapping(value = "/facility/sync-catalogue")
    public ResponseEntity<List<SyncCatalogue>> getSyncCatalogueByFacilities(@RequestParam Long ipCode){
        return ResponseEntity.ok(syncService.getSyncCatalogueByCboProjectId(ipCode));
    }


//    @GetMapping(value = "/facility/sync-catalogue/date-range")
//    public ResponseEntity<List<SyncCatalogue>> getSyncCatalogueByFacilities(@RequestParam Long ipCode,
//                                                                            @RequestParam @DateTimeFormat(pattern = "dd-MM-yyyy") LocalDate start,
//                                                                            @RequestParam @DateTimeFormat(pattern = "dd-MM-yyyy") LocalDate end){
//        return ResponseEntity.ok(syncService.getSyncCatalogueByFacilities(ipCode, start, end));
//    }
//
//    @GetMapping(value = "/facility/sync-catalogue/facility")
//    public ResponseEntity<List<SyncCatalogue>> getSyncCatalogueByFacilitId(@RequestParam Long facilityId){
//        return ResponseEntity.ok(syncService.getSyncCatalogueByFacilitId(facilityId));
//    }
//
//    @GetMapping(value = "/facility/sync-catalogue/facility/date-range")
//    public ResponseEntity<List<SyncCatalogue>> getSyncCatalogueByFacilitId(@RequestParam Long facilityId,
//                                                                           @RequestParam @DateTimeFormat(pattern = "dd-MM-yyyy") LocalDate start,
//                                                                           @RequestParam @DateTimeFormat(pattern = "dd-MM-yyyy") LocalDate end){
//        return ResponseEntity.ok(syncService.getSyncCatalogueByFacilitIdDateRange(facilityId, start, end));
//    }
//
//    /**
//     * check Datim Validity
//     * @param facilityId
//     * @return CentralPartnerMapping
//     */
////    private CentralPartnerMapping checkDatimValidity(Long facilityId){
////        return centralPartnerMappingRepository
////                .findByFacilityId(facilityId)
////                .orElseThrow(()-> new EntityNotFoundException(CentralPartnerMappingRepository.class, "facilityId", "" + facilityId));
////    }
//
//    /**
//     * check Config Version
//     * @param configVersion
//     */
//    private void checkConfigVersion(String configVersion){
//        if(configVersion != null
//                && convertConfigVersionToInteger(configVersion)
//                < convertConfigVersionToInteger(CONFIG_VERSION)
//        )throw new IllegalTypeException(Config.class, "Config version",
//                "not valid. Must be version " + CONFIG_VERSION + " and above.");
//    }
//
//    /**
//     * check Sync Version
//     * @param version
//     */
//    private void checkSyncVersion(String version){
//        if (version == null || version.split("\\.").length > 3 || convertSyncVersionToInteger(version) < convertSyncVersionToInteger(VERSION)) {
//            throw new IllegalTypeException(SyncDetails.class, "Version", "not valid | must be equal to or greater than " + VERSION);
//        }
//    }
//
//    /**
//     * convert Sync Version To Integer
//     * @param version
//     * @return Integer
//     */
//    private Integer convertSyncVersionToInteger(String version){
//        // split the version number by '.' and join the array, and get the first three values, and convert to integer
//        return Integer.parseInt(String.join("", version.split("\\.")).substring(0, 3));
//    }
//
//    /**
//     * convert Sync Version To Integer
//     * @param version
//     * @return Integer
//     */
//    private Integer convertConfigVersionToInteger(String version){
//        // split the version number by '.' and join the array, and get the first two values, and convert to integer
//        return Integer.parseInt(String.join("", version.split("\\.")).substring(0, 2));
//    }


}
