package org.nomis.central.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.nomis.central.entity.Audit;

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
    @Column(name = "uid")
    private Object uid;
    @Basic
    @Column(name = "cbo_uid")
    private Object cboUid;
    @Basic
    @Column(name = "donor_uid")
    private Object donorUid;
    @Basic
    @Column(name = "implementer_uid")
    private Object implementerUid;
    @OneToMany(mappedBy = "cboProjectByCboProjectId")
    private Collection<ApplicationUserCboProject> applicationUserCboProjectsById;
    @ManyToOne
    @JoinColumn(name = "cbo_id", referencedColumnName = "id")
    private Cbo cboByCboId;
    @ManyToOne
    @JoinColumn(name = "donor_id", referencedColumnName = "id")
    private Donor donorByDonorId;
    @ManyToOne
    @JoinColumn(name = "implementer_id", referencedColumnName = "id")
    private Implementer implementerByImplementerId;
    @OneToMany(mappedBy = "cboProjectByCboProjectId")
    private Collection<CboProjectLocation> cboProjectLocationsById;

}
