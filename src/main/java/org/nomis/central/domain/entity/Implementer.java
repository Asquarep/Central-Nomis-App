package org.nomis.central.domain.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Collection;

@Entity
@Data
@EqualsAndHashCode(callSuper = false)
@Table(name = "implementer", schema = "public", catalog = "nomis")
public class Implementer extends Audit {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "id")
    private long id;
    @Basic
    @Column(name = "name")
    private String name;
    @Basic
    @Column(name = "description")
    private String description;
    @Basic
    @Column(name = "code")
    private String code;
    @Basic
    @Column(name = "uid", insertable = false, updatable = false)
    private String uid;
    @Basic
    @Column(name = "mechanism")
    private String mechanism;
    @Basic
    @Column(name = "mechanism_id")
    private String mechanismId;
    @OneToMany(mappedBy = "implementerByImplementerId")
    private Collection<CboProject> cboProjects;

    @Basic
    @Column(name = "archived")
    private int archived=0;


}
