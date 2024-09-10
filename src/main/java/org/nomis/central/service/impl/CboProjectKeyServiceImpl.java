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
import org.nomis.central.utils.RSAUtils;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.security.GeneralSecurityException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Optional;


@Service
@Slf4j
@RequiredArgsConstructor
public class CboProjectKeyServiceImpl implements CboProjectKeyService {

    private final CboProjectKeyRepository keyRepository;
    private final SyncServerConfigRepository syncServerConfigRepository;
    private final CboProjectRepository cboProjectRepository;
    public static final String KEY_SERVER = "key-server";
    private final RSAUtils rsaUtils;


    @Override
    public CboProjectKey retrievePublicKeyByCboProjectId(String cboProjectId) {
        return keyRepository.findByCboProjectId(cboProjectId).orElse(null);
    }


    @Override
    public String getPublicKeyByCboProjectId(String cboProjectId) {



        CboProjectKey cboProjectKey = retrievePublicKeyByCboProjectId(cboProjectId);

        if (cboProjectKey == null) {
            // Generate RSA keys
            HashMap<String, String> keys = rsaUtils.keyGenerateAndReturnKey();

            // Create new CboProjectKey entity
            cboProjectKey = new CboProjectKey();
            cboProjectKey.setCboProjectId(cboProjectId);
            cboProjectKey.setId(java.util.UUID.randomUUID());
            cboProjectKey.setCreateDate(LocalDateTime.now());
            cboProjectKey.setPublicKey(keys.get("publicKeyPEM"));
            cboProjectKey.setPrivateKey(keys.get("privateKeyPEM"));

            // Save the new entity
            CboProjectKey savedCboProjectKey = Save(cboProjectKey);
            log.info("Cbo project key saved successfully: {}", savedCboProjectKey);

        }

        // Return the public key
        return cboProjectKey.getPublicKey();
    }

    public CboProjectKey Save(CboProjectKey cboProjectKey){

        if(cboProjectKey.getId()==null){
            cboProjectKey.setId(java.util.UUID.randomUUID());
        }
        return keyRepository.save(cboProjectKey);
    }


    public String decrypt(String privateKey, String encryptedMsg){
        byte[] encryptedBytes = javax.xml.bind.DatatypeConverter.parseBase64Binary(encryptedMsg);
        try {
            return rsaUtils.decryptWithPrivateKey(encryptedBytes, privateKey);
        } catch (GeneralSecurityException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public ResponseEntity<String> getPublicKey(Long cboProjectId) {
        SyncServerConfig syncServerConfig = syncServerConfigRepository
                .findByServerName(KEY_SERVER)
                .orElseThrow(()-> new EntityNotFoundException("Config not found"));


        Optional<String> cboByCboProjectId = cboProjectRepository.getCboByCboProjectId(cboProjectId);
        if (cboByCboProjectId.isEmpty()){
          throw  new EntityNotFoundException("Cbo project with " + cboByCboProjectId + "not found ");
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
