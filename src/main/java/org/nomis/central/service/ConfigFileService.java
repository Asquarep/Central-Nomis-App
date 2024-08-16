package org.nomis.central.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.nomis.central.domain.dto.*;
import org.nomis.central.domain.entity.ConfigFile;

import java.util.List;

public interface ConfigFileService {

    ConfigFileResponse uploadJsonConfiguration(SendConfigFileDTO sendConfigFileDTO);

    ConfigFileResponseDTO downloadConfigFile(String id);

    List<SingleConfigFileResponseDTO> getAllConfigFiles();

    List<RequireFieldsDTO> getRequireFields(String configId);

    String getAppKey(String configId);


}
