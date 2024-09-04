package org.nomis.central.service;

import org.nomis.central.domain.dto.FileDetail;
import org.nomis.central.domain.dto.SyncCatalogue;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public interface SyncService {


    ResponseEntity<Set<String>> upload(
            String genKey, String appKey, String version,
            String configVersion, String historyUuid,
            MultipartFile file, String cboProjectId) throws IOException;
    ResponseEntity<Set<String>> ingestJson(MultipartFile multipartFile,String facilityId, FileDetail fileDetail) throws IOException;

    ResponseEntity<Set<String>> getNumberOfFilesSynced(String genKey);

    List<SyncCatalogue> getSyncCatalogueCboProject(Long cboProjectId) ;

    List<SyncCatalogue> getSyncCatalogueByCboProjects(Long ipCode, LocalDate start, LocalDate end);

    List<SyncCatalogue> getSyncCatalogueByIpInDateRange(Long implementerId, LocalDate start, LocalDate end);

    ResponseEntity<String> sendingToFileServer(byte[] data, String fileName, String datimId, FileDetail fileDetail) throws IOException;



}
