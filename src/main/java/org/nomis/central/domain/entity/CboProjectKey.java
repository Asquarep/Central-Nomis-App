package org.nomis.central.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "cbo_project_key")
@NoArgsConstructor
@Setter
@Getter
@AllArgsConstructor
public class CboProjectKey {

    @Id
    @Column(name = "id", nullable = false)
    private UUID id;

    @Column(name = "cbo_project_id", nullable = false)
    private String cboProjectId;

    @Column(name = "private_key", nullable = false)
    private String privateKey;

    @Column(name = "public_key", nullable = false)
    private String publicKey;

    @Column(name = "create_date", nullable = false)
    private LocalDateTime createDate;

}
