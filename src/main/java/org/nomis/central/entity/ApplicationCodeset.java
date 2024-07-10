package org.nomis.central.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;


@Entity
@Data
@EqualsAndHashCode(callSuper = false)
@Table(name = "application_codeset", schema = "public")
public class ApplicationCodeset  extends Audit {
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
    @Column(name = "uid", insertable = false, updatable = false)
    private String uid;

    @Basic
    @Column(name = "archived")
    private int archived;

}
