package org.nomis.central.domain.entity;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
@Entity
@EqualsAndHashCode(callSuper = false)
@Table(name = "application_user_cbo_project", schema = "public")
public class ApplicationUserCboProject extends Audit {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "id")
    private long id;

    @Basic
    @Column(name = "application_user_id")
    private Long applicationUserId;
    @Basic
    @Column(name = "archived")
    private Integer archived;
    @Basic
    @Column(name = "cbo_project_id")
    private Long cboProjectId;
    @Basic
    @Column(name = "uid", insertable = false, updatable = false)
    private String uid;
    @ManyToOne
    @JoinColumn(name = "application_user_id", referencedColumnName = "id", insertable = false, updatable = false)
    private User applicationUserByUserId;
    @ManyToOne
    @JoinColumn(name = "cbo_project_id", referencedColumnName = "id", insertable = false, updatable = false)
    private CboProject cboProjectByCboProjectId;

    @ManyToOne
    @JoinColumn(name = "application_user_id", referencedColumnName = "id", insertable = false, updatable = false)
    private User applicationUserByApplicationUserId;

}
