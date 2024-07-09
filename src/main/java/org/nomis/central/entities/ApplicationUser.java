package org.nomis.central.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.nomis.central.entity.Audit;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.Collection;

@Entity
@Data
@EqualsAndHashCode(callSuper = false)
@Table(name = "application_user", schema = "public")
public class ApplicationUser extends Audit {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "id")
    private long id;
    @Basic
    @Column(name = "user_name")
    private String userName;
    @Basic
    @Column(name = "password")
    private String password;
    @Basic
    @Column(name = "first_name")
    private String firstName;
    @Basic
    @Column(name = "last_name")
    private String lastName;
    @Basic
    @Column(name = "other_names")
    private String otherNames;
    @Basic
    @Column(name = "email")
    private String email;
    @Basic
    @Column(name = "phone_number")
    private String phoneNumber;
    @Basic
    @Column(name = "current_cbo_project_id")
    private Long currentCboProjectId;
    @Basic
    @Column(name = "date_created")
    private Timestamp dateCreated;
    @Basic
    @Column(name = "activation_key")
    private String activationKey;
    @Basic
    @Column(name = "date_reset")
    private Date dateReset;
    @Basic
    @Column(name = "reset_key")
    private String resetKey;
    @Basic
    @Column(name = "time_uploaded")
    private Object timeUploaded;
    @Basic
    @Column(name = "archived")
    private Integer archived;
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
    @Column(name = "gender")
    private String gender;
    @Basic
    @Column(name = "uid")
    private Object uid;
    @OneToMany(mappedBy = "applicationUserByApplicationUserId")
    private Collection<ApplicationUserCboProject> applicationUserCboProjectsById;
    //@OneToMany(mappedBy = "applicationUserByUserId")
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "user_role",
            joinColumns = @JoinColumn(name = "applicationUserByUserId"),
            inverseJoinColumns = @JoinColumn(name = "role_id"))
    private Collection<ApplicationUserRole> applicationUserRolesById;

}
