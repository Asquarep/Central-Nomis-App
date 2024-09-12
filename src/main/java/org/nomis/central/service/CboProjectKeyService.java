package org.nomis.central.service;

import org.nomis.central.domain.entity.CboProjectKey;
import org.springframework.http.ResponseEntity;

public interface CboProjectKeyService {

    CboProjectKey retrievePublicKeyByCboProjectId(String cboProjectId);

    ResponseEntity<String> getPublicKey(Long cboProjectId);
}
