package org.nomis.central.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.nomis.central.domain.dto.CboProjectDTO;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Entity
@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
@Table(name = "cbo_project", schema = "public")
public class CboProject {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "id")
    private Long id;
    @Basic
    @Column(name = "cbo_id")
    private Long cboId;
    @Basic
    @Column(name = "donor_id")
    private Long donorId;
    @Basic
    @Column(name = "implementer_id")
    private Long implementerId;
    @Basic
    @Column(name = "archived")
    private int archived=0;

    @Basic
    @Column(name = "description")
    private String description;
    @Basic
    @Column(name = "uid", insertable = false, updatable = false)
    private String uid;
    /*@Basic
    @Column(name = "cbo_uid")
    private String cboUid;
    @Basic
    @Column(name = "donor_uid")
    private String donorUid;
    @Basic
    @Column(name = "implementer_uid")
    private String implementerUid;*/
    @OneToMany(mappedBy = "cboProjectByCboProjectId")
    private Collection<ApplicationUserCboProject> applicationUserCboProjectsById;
    @ManyToOne
    @JoinColumn(name = "cbo_id", referencedColumnName = "id", insertable = false, updatable = false)
    private Cbo cboByCboId;
    @ManyToOne
    @JoinColumn(name = "donor_id", referencedColumnName = "id", insertable = false, updatable = false)
    private Donor donorByDonorId;

    @ManyToOne
    @JoinColumn(name = "implementer_id", referencedColumnName = "id", insertable = false, updatable = false)
    private Implementer implementerByImplementerId;
    @OneToMany(mappedBy = "cboProjectByCboProjectId")
    private Collection<CboProjectLocation> cboProjectLocations;

    @Transient
    @JsonIgnore
    private String cboName;
    @Transient
    @JsonIgnore
    private String donorName;
    @Transient
    @JsonIgnore
    private String implementerName;
    @Transient
    @JsonIgnore
    private String organisationUnitName;
    @Transient
    @JsonIgnore
    private List organisationUnits;

    public static CboProject fromDto(CboProjectDTO cboProjectDTO) {
        return CboProject.builder()
                .id(cboProjectDTO.getId())
                .cboId(cboProjectDTO.getCboId())
                .donorId(cboProjectDTO.getDonorId())
                .implementerId(cboProjectDTO.getImplementerId())
                .description(cboProjectDTO.getDescription())
                .uid(String.valueOf(cboProjectDTO.getUid()))
                .build();
    }

    @PrePersist
    public void setFields(){
        if(uid == null)uid=String.valueOf(UUID.randomUUID());
    }


}
