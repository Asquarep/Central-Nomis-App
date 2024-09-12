package org.nomis.central.service;

import org.nomis.central.domain.dto.*;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ConfigFileService {

    ConfigFileResponse uploadJsonConfiguration(SendConfigFileDTO sendConfigFileDTO);

    ConfigFileResponseDTO downloadConfigFile(String id);

    List<SingleConfigFileResponseDTO> getAllConfigFiles();

    List<RequireFieldsDTO> getRequireFields(String configId);

    String getAppKey(String configId);

    PageDTO getPageQueryConfigFile(Pageable pageable);
}
