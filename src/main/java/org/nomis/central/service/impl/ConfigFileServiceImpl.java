package org.nomis.central.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.dto.*;
import org.nomis.central.domain.entity.ConfigFile;
import org.nomis.central.domain.entity.ConfigFileAppKey;
import org.nomis.central.domain.entity.ConfigFileRequiredField;
import org.nomis.central.exception.EntityNotFoundException;
import org.nomis.central.repository.ConfigFileAppKeyRepository;
import org.nomis.central.repository.ConfigFileRepository;
import org.nomis.central.service.ConfigFileService;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ConfigFileServiceImpl implements ConfigFileService {
    private final ConfigFileRepository configFileRepository;
    private final ConfigFileAppKeyRepository configFileAppKeyRepository;
    /**
     * upload Json Configuration file to server.
     * @param sendConfigFileDTO
     * @return ConfigFileResponse - response
     */
    public ConfigFileResponse uploadJsonConfiguration(SendConfigFileDTO sendConfigFileDTO) {
        ConfigFile configurationData = new ConfigFile();
        ConfigFileAppKey configAppKey = configFileAppKeyRepository
                .findByActive(true)
                .orElseThrow(()-> new EntityNotFoundException("Active App key cannot be null"));
        log.info("configAppKey is {}", configAppKey);

        BeanUtils.copyProperties(sendConfigFileDTO, configurationData);
        log.info("configurationData is {}", configurationData);

        List<ConfigFileRequiredField> requiredFields = sendConfigFileDTO.getRequiredFields().stream()
                .map(requireFieldsDTO -> {
                    ConfigFileRequiredField requiredField = new ConfigFileRequiredField();
                    //map requireFieldsDTO to requiredField
                    BeanUtils.copyProperties(requireFieldsDTO, requiredField);
                    log.info("requiredField is {}", requiredField);
                    return requiredField;
                }).collect(Collectors.toList());

        configurationData.setRequiredFields(requiredFields);
        configurationData.setAppKey(configAppKey.getId());

        Optional<ConfigFile> optionalConfigFile = configFileRepository.findByActive(true);
        if (optionalConfigFile.isPresent()) {
            ConfigFile config = optionalConfigFile.get();
            config.setActive(false);
            configFileRepository.save(config);
        }

        ConfigFile configFile = configFileRepository.save(configurationData);

        return ConfigFileResponse.builder()
                .statusCode(String.valueOf(HttpStatus.OK.value()))
                .Message("Config file was uploaded successfully")
                .version(configFile.getVersion())
                .build();
    }

    /**
     * download Config File.
     * @param id - config file id
     * @return ConfigFileResponseDTO - config file requested
     */
    public ConfigFileResponseDTO downloadConfigFile(String id){
        ConfigFile configFile = configFileRepository
                .findByIdAndActive(id, true)
                .orElseThrow(()-> new EntityNotFoundException("No active config file to download at the moment"));

        ConfigFileAppKey appKey = configFile.getConfigFileAppKey();

        List<RequireFieldsDTO> requiredFieldsDTO = configFile.getRequiredFields()
                .stream().map(configFileRequiredField -> {
                    RequireFieldsDTO requireFieldsDTO = new RequireFieldsDTO();
                    BeanUtils.copyProperties(configFileRequiredField, requireFieldsDTO);
                    return requireFieldsDTO;
                }).collect(Collectors.toList());


        ConfigFileResponseDTO configFileResponseDTO = new ConfigFileResponseDTO();
        //map configFile to configFileResponseDTO
        BeanUtils.copyProperties(configFile, configFileResponseDTO);
        final String baseUrl = ServletUriComponentsBuilder.fromCurrentContextPath().build().toUriString();
        configFileResponseDTO.setServerUrl(baseUrl);
        configFileResponseDTO.setAppKey(appKey.getAppKey());
        configFileResponseDTO.setRequiredFields(requiredFieldsDTO);

        return configFileResponseDTO;
    }

    /**
     * get all Config Files.
     * @return List<SingleConfigFileResponseDTO> - all config files
     */
    public List<SingleConfigFileResponseDTO> getAllConfigFiles(){
        return configFileRepository.findAll()
                .stream()
                .map(configFile -> {
                    SingleConfigFileResponseDTO configFileResponseDTO = new SingleConfigFileResponseDTO();
                    BeanUtils.copyProperties(configFile, configFileResponseDTO);
                    return configFileResponseDTO;
                }).collect(Collectors.toList());
    }

    /**
     * get Require Fields.
     * @return  List<RequireFieldsDTO> -  Require Fields for a config file
     */
    public List<RequireFieldsDTO> getRequireFields(String configId){
        ConfigFile configFile = configFileRepository
                .findByIdAndActive(configId, true)
                .orElseThrow(()-> new EntityNotFoundException("No active config file to download at the moment"));
        return configFile.getRequiredFields().stream()
                .map(configFileRequiredField -> {
                    RequireFieldsDTO requireFieldsDTO = new RequireFieldsDTO();
                    BeanUtils.copyProperties(configFileRequiredField, requireFieldsDTO);
                    return requireFieldsDTO;
                }).collect(Collectors.toList());
    }

    /**
     * get Require Fields.
     * @return  List<RequireFieldsDTO> -  Require Fields for a config file
     */
    public String getAppKey(String configId){
        ConfigFile configFile = configFileRepository
                .findByIdAndActive(configId, true)
                .orElseThrow(()-> new EntityNotFoundException("No active config file to download at the moment"));
        return configFile.getConfigFileAppKey().getAppKey();
    }
}
