package org.nomis.central.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import org.apache.commons.lang3.builder.ToStringExclude;

import java.io.Serializable;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "config_file_app_key")
public class ConfigFileAppKey {

    @Id
    private String id;
    private String appKey;

    @ToStringExclude
    @OneToOne(mappedBy = "configFileAppKey", cascade = CascadeType.ALL)
    private ConfigFile configFile;

    private Boolean active;

    @PrePersist
    private void setIdAndActive(){
        if(id == null) id = UUID.randomUUID().toString();
    }
}
