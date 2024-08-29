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

//    boolean bulkImport(MultipartFile file, Long facilityId) throws IOException;
//
//    boolean bulkImport(String fileName, String datimId, String version) throws IOException;
//
//    boolean fileImport(byte[] data, String fileName, String datimId, String version, FileDetail fileDetail) throws IOException;
//
//    ResponseEntity<String> sendingToFileServer(byte[] data, String fileName, String datimId, FileDetail fileDetail) throws IOException;
//
//    boolean checkCredentialAndDecrypt(String credential, String datimId);

//    List<SyncCatalogue> getSyncCatalogueByCboProjectId(String Code);
//
//    List<SyncCatalogue> getSyncCatalogueByFacilities(Long ipCode, LocalDate start, LocalDate end);
//    List<SyncCatalogue> getSyncCatalogueByFacilitId(Long facilityId);
//    List<SyncCatalogue> getSyncCatalogueByFacilitIdDateRange(Long facilityId, LocalDate start, LocalDate end);

//    ResponseEntity<String> forwardCredentialForDecrypting(String credential, String datimId);


    ResponseEntity<Set<String>> upload(
            String genKey, String appKey, String version,
            String configVersion, String historyUuid,
            MultipartFile file, String cboProjectId) throws IOException;

    ResponseEntity<Set<String>> ingestJson(MultipartFile multipartFile,String facilityId, FileDetail fileDetail) throws IOException;


    ResponseEntity<Set<String>> getNumberOfFilesSynced(String genKey);

    List<SyncCatalogue> getSyncCatalogueByFacilities(Long ipCode, LocalDate start, LocalDate end);


//
//    ResponseEntity<String> forwardAppKeyForValidation(String appKey, String datimId) ;

}
