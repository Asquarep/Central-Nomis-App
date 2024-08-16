package org.nomis.central.domain.entity;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.*;
import lombok.*;


import org.apache.commons.lang3.builder.ToStringExclude;
import org.springframework.data.annotation.CreatedDate;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.UUID;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "config_file")
public class ConfigFile implements Serializable {

    @Id
    private String id;
    @Column(name = "config_version")
    private String version;
    private Boolean active;
    private LocalDateTime createdAt = LocalDateTime.now();
    private String query;

    @ToStringExclude
    @OneToMany(mappedBy = "requiredFieldsByRequiredFieldsId", cascade = CascadeType.ALL)
    private Collection<ConfigFileRequiredField> requiredFields;

    @Basic
    @Column(name = "config_file_app_key_id")
    private String appKey;

    @ToStringExclude
    @OneToOne
    @JoinColumn(name = "config_file_app_key_id", referencedColumnName = "id", insertable = false, updatable = false)
    private ConfigFileAppKey configFileAppKey;

    @PrePersist
    private void setIdAndActive(){
        if(id == null) id = UUID.randomUUID().toString();
        if(active == null) active = true;
    }
}
