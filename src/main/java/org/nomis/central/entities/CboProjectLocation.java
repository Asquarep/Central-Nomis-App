package org.nomis.central.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@EqualsAndHashCode
@Table(name = "cbo_project_location", schema = "public", catalog = "nomis")
public class CboProjectLocation {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Basic
    @Column(name = "id")
    private long id;
    @Basic
    @Column(name = "cbo_project_id")
    private Long cboProjectId;
    @Basic
    @Column(name = "organisation_unit_id")
    private Long organisationUnitId;
    @Basic
    @Column(name = "archived")
    private Integer archived;
    @Basic
    @Column(name = "uid")
    private Object uid;
    @Basic
    @Column(name = "cbo_project_uid")
    private Object cboProjectUid;
    @Basic
    @Column(name = "organisation_unit_uid")
    private Object organisationUnitUid;
    @ManyToOne
    @JoinColumn(name = "cbo_project_id", referencedColumnName = "id")
    private CboProject cboProjectByCboProjectId;
    @ManyToOne
    @JoinColumn(name = "organisation_unit_id", referencedColumnName = "id")
    private OrganisationUnit organisationUnitByOrganisationUnitId;


}
