package org.nomis.central.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Collection;

@Entity
@Data
@EqualsAndHashCode
@Table(name = "cbo_project", schema = "public")
public class CboProject {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "id")
    private long id;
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
    private Long archived;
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

}
