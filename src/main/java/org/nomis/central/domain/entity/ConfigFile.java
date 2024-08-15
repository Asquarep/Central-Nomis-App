package org.nomis.central.domain.entity;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.*;
import lombok.*;


import org.springframework.data.annotation.CreatedDate;

import java.io.Serializable;
import java.time.LocalDateTime;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "config_file")
public class ConfigFile implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "config_version")
    private String version;
    private Boolean active;
    private String configServerUrl;
    private String serverUrl;
    private String appKey;
    @CreatedDate
    private LocalDateTime createdAt;
    private String query;
    @Column(columnDefinition = "jsonb", name = "required_fields")
    private String requiredFields;

    public void setRequiredFields(Object requiredFields) throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        this.requiredFields = objectMapper.writeValueAsString(requiredFields);
    }

    public String getRequiredFields() throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.readValue(this.requiredFields, Object.class).toString();
    }
}
