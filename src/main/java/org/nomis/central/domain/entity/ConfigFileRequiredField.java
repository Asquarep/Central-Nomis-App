package org.nomis.central.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import org.apache.commons.lang3.builder.ToStringExclude;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "config_file_required_field")
public class ConfigFileRequiredField {

    @Id
    private String id;
    @Basic
    @Column(name = "config_file_id")
    private String configFileId;
    private String path;
    private String type;

    @ManyToOne
    @JoinColumn(name = "config_file_id", referencedColumnName = "id", insertable = false, updatable = false)
    @ToStringExclude
    private ConfigFile requiredFieldsByRequiredFieldsId;
}
