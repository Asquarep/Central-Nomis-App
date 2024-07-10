package org.nomis.central.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.nomis.central.entity.Audit;

import java.sql.Timestamp;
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
    @Column(name = "uid")
    private Object uid;
    @Basic
    @Column(name = "mechanism")
    private String mechanism;
    @Basic
    @Column(name = "mechanism_id")
    private String mechanismId;
    @OneToMany(mappedBy = "implementerByImplementerId")
    private Collection<CboProject> cboProjectsById;


}
