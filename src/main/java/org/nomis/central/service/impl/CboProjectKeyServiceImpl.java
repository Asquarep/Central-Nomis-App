package org.nomis.central.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.entity.CboProjectKey;
import org.nomis.central.domain.entity.SyncServerConfig;
import org.nomis.central.exception.EntityNotFoundException;
import org.nomis.central.repository.CboProjectKeyRepository;
import org.nomis.central.repository.CboProjectRepository;
import org.nomis.central.repository.SyncServerConfigRepository;
import org.nomis.central.service.CboProjectKeyService;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.Optional;


@Service
@Slf4j
@RequiredArgsConstructor
public class CboProjectKeyServiceImpl implements CboProjectKeyService {

    private final CboProjectKeyRepository keyRepository;
    private final SyncServerConfigRepository syncServerConfigRepository;
    private final CboProjectRepository cboProjectRepository;
    public static final String KEY_SERVER = "key-server";



    @Override
    public CboProjectKey retrievePublicKeyByCboProjectId(String cboProjectId) {
        return keyRepository.findByCboProjectId(cboProjectId).orElse(null);
    }

    @Override
    public ResponseEntity<String> getPublicKey(Long cboProjectId) {
        SyncServerConfig syncServerConfig = syncServerConfigRepository
                .findByServerName(KEY_SERVER)
                .orElseThrow(()-> new EntityNotFoundException("Config not found"));


        Optional<String> cboByCboProjectId = cboProjectRepository.getCboByCboProjectId(cboProjectId);
        if (cboByCboProjectId.isEmpty()){
          throw new EntityNotFoundException("Cbo project with " + cboByCboProjectId + "not found ");
        }

        CboProjectKey cboProjectKey = retrievePublicKeyByCboProjectId(String.valueOf(cboByCboProjectId));

        if(cboProjectKey != null && cboProjectKey.getPublicKey() != null) {
            return ResponseEntity.status(HttpStatus.OK).body(cboProjectKey.getPublicKey());
        }else {
            cboProjectKey = new CboProjectKey();
        }

        HttpHeaders headers = new HttpHeaders();
        ResponseEntity<String> responseEntity;
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);

        HttpEntity<String> entity = new HttpEntity<>(headers);


        String apiUrl = syncServerConfig.getUrl() + "/api/v1/cboProject-key/public/" + cboByCboProjectId;
        log.info("apiUrl {}", apiUrl);
        RestTemplate restTemplate = new RestTemplate();

        try {

            responseEntity = restTemplate.exchange(apiUrl, HttpMethod.GET, entity, String.class);
            //if no error
            if (responseEntity.getStatusCode() == HttpStatus.OK) {
                log.info("responseEntity successful gotten public key {}", responseEntity.getBody());
                cboProjectKey.setCboProjectId(String.valueOf(cboByCboProjectId));
                cboProjectKey.setId(java.util.UUID.randomUUID());
                cboProjectKey.setCreateDate(LocalDateTime.now());
                cboProjectKey.setPublicKey(responseEntity.getBody());

                keyRepository.save(cboProjectKey);
                return responseEntity;
            }else {
                log.info("responseEntity not successful gotten public key {}", responseEntity.getBody());
                return ResponseEntity.status(responseEntity.getStatusCode()).body("Error sending data: " + responseEntity.getBody());
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error reaching key server: " + e.getMessage());
        }

    }
}
