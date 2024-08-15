package org.nomis.central.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.nomis.central.domain.dto.SendConfigFileDTO;
import org.nomis.central.domain.dto.ConfigFileResponse;
import org.nomis.central.domain.entity.ConfigFile;

import java.util.List;

public interface ConfigFileService {

    ConfigFileResponse uploadJsonConfiguration(SendConfigFileDTO sendConfigFileDTO) throws JsonProcessingException;

        List<ConfigFile> getAllConfigurationFiles();


}
