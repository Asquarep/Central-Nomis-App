package org.nomis.central.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.UUID;


@Data
@Entity
@EqualsAndHashCode
@Table(name = "sync_server_config")
public class SyncServerConfig extends Audit implements Serializable {

    @Id
    @Column(name = "id", updatable = false)
    //@GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;

    @Basic
    @Column(name = "server_name")
    @JsonIgnore
    private String serverName;

    @Basic
    @Column(name = "url")
    private String url;

    @PrePersist
    public void setId(){
        if(id == null) id = UUID.randomUUID();
    }
}
