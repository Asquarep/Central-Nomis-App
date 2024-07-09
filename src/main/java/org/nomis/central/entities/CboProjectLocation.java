package org.nomis.central.entities;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;

@Entity
@EqualsAndHashCode
@Table(name = "cbo_project_location", schema = "public")
public class CboProjectLocation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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

}
