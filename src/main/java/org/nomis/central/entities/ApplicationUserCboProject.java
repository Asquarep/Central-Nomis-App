package org.nomis.central.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.nomis.central.entity.Audit;

;

@Entity
@Data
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
    @Column(name = "cbo_project_id")
    private Long cboProjectId;
    @Basic
    @Column(name = "uid")
    private Object uid;

}
