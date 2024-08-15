package org.nomis.central.service.serviceImpl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.nomis.central.domain.dto.SendConfigFileDTO;
import org.nomis.central.domain.dto.ConfigFileResponse;
import org.nomis.central.domain.entity.ConfigFile;
import org.nomis.central.exception.CentralSyncException;
import org.nomis.central.repository.ConfigFileRepository;
import org.nomis.central.service.ConfigFileService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ConfigFileServiceImpl implements ConfigFileService {

    private final ConfigFileRepository configFileRepository;

    private final ObjectMapper objectMapper;


    public ConfigFileResponse uploadJsonConfiguration(SendConfigFileDTO sendConfigFileDTO) throws JsonProcessingException {
        ConfigFile configurationData = new ConfigFile();
        configurationData.setVersion(sendConfigFileDTO.getVersion());
        configurationData.setQuery(sendConfigFileDTO.getQuery());
        configurationData.setRequiredFields(sendConfigFileDTO.getRequiredFields()); // Serialize to JSON string
        configurationData.setActive(true);

        ConfigFile configFile = configFileRepository.findByActive(true).orElse(null);
        if (configFile != null) {
            configFile.setActive(false);
            configFileRepository.save(configFile);
        }

        configurationData = configFileRepository.save(configurationData);

        return ConfigFileResponse.builder()
                .statusCode(String.valueOf(HttpStatus.OK.value()))
                .Message("Config file was uploaded successfully")
                .version(configurationData.getVersion())
                .build();

    }


    @Override
    public List<ConfigFile> getAllConfigurationFiles() {
        List<ConfigFile> configurations = configFileRepository.findAll();

        if (configurations.isEmpty()) {
            throw new CentralSyncException("No config file found");
        }

        return configurations.stream()
                .map(config -> {
                    try {
                        return ConfigFile.builder()
                                .id(config.getId())
                                .version(config.getVersion())
                                .active(config.getActive())
                                .query(config.getQuery())
                                .requiredFields(config.getRequiredFields()) // Deserialize JSON string to Object
                                .createdAt(config.getCreatedAt())
                                .configServerUrl(config.getConfigServerUrl())
                                .serverUrl(config.getServerUrl())
                                .appKey(config.getAppKey())
                                .build();
                    } catch (JsonProcessingException e) {
                        throw new CentralSyncException("Error processing config file: " + e.getMessage());
                    }
                })
                .collect(Collectors.toList());
    }

//    @Override
//    public List<ConfigFile> getAllConfigurationFiles() {
//
//        List<ConfigFile> configurations = configFileRepository.findAll();
//
//        if (configurations.isEmpty()) {
//            throw new CentralSyncException("No config file found");
//        }
//
//        return configurations.stream()
//                .map(config -> ConfigFile.builder()
//                        .id(config.getId())
//                        .version(config.getVersion())
//                        .active(config.getActive())
//                        .query(config.getQuery())
//                        .requiredFields(config.getRequiredFields())
//                        .createdAt(config.getCreatedAt())
//                        .configServerUrl(config.getConfigServerUrl())
//                        .serverUrl(config.getServerUrl())
//                        .appKey(config.getAppKey())
//                        .build())
//                .collect(Collectors.toList());
//    }

}
