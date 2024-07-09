package org.nomis.central.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.sql.Timestamp;

@Entity
@Data
@EqualsAndHashCode
@Table(name = "application_codeset")
public class ApplicationCodeset {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "id")
    private long id;
    @Basic
    @Column(name = "codeset_group")
    private String codesetGroup;
    @Basic
    @Column(name = "display")
    private String display;
    @Basic
    @Column(name = "language")
    private String language;
    @Basic
    @Column(name = "version")
    private String version;
    @Basic
    @Column(name = "code")
    private String code;
    @Basic
    @Column(name = "date_created")
    private Timestamp dateCreated;
    @Basic
    @Column(name = "created_by")
    private String createdBy;
    @Basic
    @Column(name = "date_modified")
    private Timestamp dateModified;
    @Basic
    @Column(name = "modified_by")
    private String modifiedBy;
    @Basic
    @Column(name = "archived")
    private Integer archived;
    @Basic
    @Column(name = "uid")
    private String uid;
}
