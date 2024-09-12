package org.nomis.central.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.dto.*;
import org.nomis.central.domain.entity.ConfigFile;
import org.nomis.central.domain.entity.ConfigFileAppKey;
import org.nomis.central.domain.entity.ConfigFileRequiredField;
import org.nomis.central.domain.entity.Donor;
import org.nomis.central.exception.EntityAlreadyExistException;
import org.nomis.central.exception.EntityNotFoundException;
import org.nomis.central.repository.ConfigFileAppKeyRepository;
import org.nomis.central.repository.ConfigFileRepository;
import org.nomis.central.service.ConfigFileService;
import org.nomis.central.utils.PaginationUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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
     * @param sendConfigFileDTO - config to be uploaded
     * @return ConfigFileResponse - response
     */
    public ConfigFileResponse uploadJsonConfiguration(SendConfigFileDTO sendConfigFileDTO) {

        List<ConfigFile> existingConfig = configFileRepository.findAllByVersion(sendConfigFileDTO.getVersion());
        if (!existingConfig.isEmpty()) {
            throw new EntityAlreadyExistException("Version " + sendConfigFileDTO.getVersion() + " already exists.");
        }

        ConfigFile configurationData = new ConfigFile();
        ConfigFileAppKey configAppKey = configFileAppKeyRepository
                .findByActive(true)
                .orElseThrow(()-> new EntityNotFoundException("No Active App key at the moment"));

        BeanUtils.copyProperties(sendConfigFileDTO, configurationData);

        List<ConfigFileRequiredField> requiredFields = sendConfigFileDTO.getRequiredFields().stream()
                .map(requireFieldsDTO -> {
                    ConfigFileRequiredField requiredField = new ConfigFileRequiredField();
                    //map requireFieldsDTO to requiredField
                    BeanUtils.copyProperties(requireFieldsDTO, requiredField);
                    return requiredField;
                }).toList();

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
     * get Config.
     * @param id - config file id
     * @return ConfigFile - response
     */
    private ConfigFile getConfig(String id){
        return configFileRepository
                .findByIdAndActive(id, true)
                .orElseThrow(()-> new EntityNotFoundException("No active config file to download at the moment"));

    }

    /**
     * download Config File.
     * @param id - config file id
     * @return ConfigFileResponseDTO - config file requested
     */
    public ConfigFileResponseDTO downloadConfigFile(String id){
        ConfigFile configFile = getConfig(id);
        ConfigFileAppKey appKey = configFile.getConfigFileAppKey();

        List<RequireFieldsDTO> requiredFieldsDTO = configFile.getRequiredFields()
                .stream().map(configFileRequiredField -> {
                    RequireFieldsDTO requireFieldsDTO = new RequireFieldsDTO();
                    BeanUtils.copyProperties(configFileRequiredField, requireFieldsDTO);
                    return requireFieldsDTO;
                }).toList();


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
        return configFileRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(configFile -> {
                    SingleConfigFileResponseDTO configFileResponseDTO = new SingleConfigFileResponseDTO();
                    BeanUtils.copyProperties(configFile, configFileResponseDTO);
                    return configFileResponseDTO;
                }).toList();
    }

    /**
     * get Require Fields.
     * @return  List<RequireFieldsDTO> -  Require Fields for a config file
     */
    public List<RequireFieldsDTO> getRequireFields(String configId){
        ConfigFile configFile = getConfig(configId);
        return configFile.getRequiredFields().stream()
                .map(configFileRequiredField -> {
                    RequireFieldsDTO requireFieldsDTO = new RequireFieldsDTO();
                    BeanUtils.copyProperties(configFileRequiredField, requireFieldsDTO);
                    return requireFieldsDTO;
                }).toList();
    }

    /**
     * get Require Fields.
     * @param configId - config id requested
     * @return  String -  the app key
     */
    public String getAppKey(String configId){
        ConfigFile configFile = getConfig(configId);
        return configFile.getConfigFileAppKey().getAppKey();
    }

    @Override
    public PageDTO getPageQueryConfigFile(Pageable pageable) {
        Page<ConfigFile> configFilePage = findAllConfigFiles(pageable);
        return PaginationUtil.generatePagination(configFilePage, getConfigFilesFromPage(configFilePage));
    }

    private Page<ConfigFile> findAllConfigFiles(Pageable pageable) {
        Page<ConfigFile> configFilePage = configFileRepository.findAll(pageable);
        if (configFilePage.isEmpty()) {
            throw new EntityNotFoundException("No config File found");
        }
        return configFilePage;

    }

    public List<ConfigFileResponseDTO> getConfigFilesFromPage(Page<ConfigFile> page) {
        return page.getContent().stream()
                .map(this::mapToImplementerDto)
                .collect(Collectors.toList());
    }

    private ConfigFileResponseDTO mapToImplementerDto(ConfigFile configFile) {
        ConfigFileResponseDTO configFileResponseDto = new ConfigFileResponseDTO();
        BeanUtils.copyProperties(configFile, configFileResponseDto);
        return configFileResponseDto;
    }
}
