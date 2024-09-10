package org.nomis.central.service;

import org.nomis.central.domain.entity.CboProjectKey;
import org.springframework.http.ResponseEntity;

public interface CboProjectKeyService {

    CboProjectKey retrievePublicKeyByCboProjectId(String cboProjectId);

    String getPublicKeyByCboProjectId(String cboProjectId);

    CboProjectKey Save(CboProjectKey cboProjectKey);


    String decrypt(String privateKey, String encryptedMsg);

    ResponseEntity<String> getPublicKey(Long cboProjectId);
}
