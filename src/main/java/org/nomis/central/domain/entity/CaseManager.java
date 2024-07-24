package org.nomis.central.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.apache.commons.text.WordUtils;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.hibernate.annotations.ResultCheckStyle;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;
import org.hibernate.proxy.HibernateProxy;
import org.nomis.central.domain.dto.CaseManagerDTO;

import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "case_manager")
@SQLDelete(sql = "UPDATE public.case_manager SET archived = 1, date_modified = CURRENT_TIMESTAMP WHERE id = ?", check = ResultCheckStyle.COUNT)
@Where(clause = "archived = 0")
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CaseManager extends Audit {
    private static final long serialVersionUID = 1L;
    @Id
    @Column(name = "id", updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "first_name")
    private String firstName;
    @Column(name = "last_name")
    private String lastName;
    private String designation;
    @Column(name = "phone_number")
    private String phoneNumber;
    private String gender;
    private Integer archived;
    @Basic
    @Column(name = "cbo_project_id")
    @JsonIgnore
    private Long cboProjectId;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "cbo_project_id", referencedColumnName = "id", updatable = false, insertable = false)
    @JsonIgnore
    @ToString.Exclude
    private CboProject caseManagerByCboProjectId;
    private UUID uid;

    public String getFullName() {
        return this.firstName + " " + this.lastName;
    }

    @PrePersist
    public void persist() {
        this.firstName = WordUtils.capitalize(this.firstName);
        this.lastName = WordUtils.capitalize(this.lastName);
        this.designation = WordUtils.capitalize(this.designation);
        if (this.uid == null){
            this.uid = UUID.randomUUID();
        }
    }

    @Override
    public final boolean equals(Object o) {
        if (this == o) return true;
        if (o == null) return false;
        Class<?> oEffectiveClass = o instanceof HibernateProxy ? ((HibernateProxy) o).getHibernateLazyInitializer().getPersistentClass() : o.getClass();
        Class<?> thisEffectiveClass = this instanceof HibernateProxy ? ((HibernateProxy) this).getHibernateLazyInitializer().getPersistentClass() : this.getClass();
        if (thisEffectiveClass != oEffectiveClass) return false;
        CaseManager that = (CaseManager) o;
        return getId() != null && Objects.equals(getId(), that.getId());
    }

    @Override
    public final int hashCode() {
        return getClass().hashCode();
    }

    public static CaseManager fromDto(CaseManagerDTO caseManagerDTO){
        return CaseManager.builder()
                .id(caseManagerDTO.getId())
                .designation(caseManagerDTO.getDesignation())
                .firstName(caseManagerDTO.getFirstName())
                .lastName(caseManagerDTO.getLastName())
                .phoneNumber(caseManagerDTO.getPhoneNumber())
                .cboProjectId(caseManagerDTO.getCboProjectId())
                .gender(caseManagerDTO.getGender())
                .build();
    }
}
