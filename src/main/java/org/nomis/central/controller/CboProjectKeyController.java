package org.nomis.central.controller;


import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.dto.CredentialDto;
import org.nomis.central.domain.entity.CboProjectKey;
import org.nomis.central.service.CboProjectKeyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/cboProject-key")
public class CboProjectKeyController {

    private final CboProjectKeyService cboProjectKeyService;


    @GetMapping(value = "/cboProject-public-key/{cboProjectId}")
    public String getPublicKeyCboProjectId(@PathVariable("cboProjectId") String cboProjectId) {
        return cboProjectKeyService.getPublicKeyByCboProjectId(cboProjectId);
    }

    @GetMapping(value = "/public/{cboProjectId}")
    public ResponseEntity<String> getPublicKeyByCboProjectId(@PathVariable("cboProjectId") Long cboProjectId) {
        return cboProjectKeyService.getPublicKey(cboProjectId);
    }


    //decryptGenerationKey
    @GetMapping(value = "/decrypt-key")
    public String decryptKey(@RequestParam String CboProjectId, @RequestParam String encryptedMsg) {
        CboProjectKey CboProjectKey = cboProjectKeyService.retrievePublicKeyByCboProjectId(CboProjectId);
        return cboProjectKeyService.decrypt(CboProjectKey.getPrivateKey(), encryptedMsg);
    }


    //decryptLoginDetails
    @GetMapping(value = "/decrypt-login-details")
    public CredentialDto decryptLoginDetails(@RequestParam String cboProjectId, @RequestParam String encryptedLogin)
            throws Exception {
        CboProjectKey cboProjectKey = cboProjectKeyService.retrievePublicKeyByCboProjectId(cboProjectId);
        String decryptedMessage = cboProjectKeyService.decrypt(cboProjectKey.getPrivateKey(), encryptedLogin);
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(decryptedMessage, CredentialDto.class);
    }
}
