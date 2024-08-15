package org.nomis.central.domain.entity;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.ResultCheckStyle;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;
import org.hibernate.proxy.HibernateProxy;
import org.nomis.central.domain.dto.SchoolDTO;


import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "school")
@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
@SQLDelete(sql = "UPDATE public.school SET archived = 1, date_modified = CURRENT_TIMESTAMP WHERE id = ?", check = ResultCheckStyle.COUNT)
@Where(clause = "archived = 0")
public class School extends Audit implements Serializable{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    @NotNull(message = "State is required")
    private Long stateId;
    @Column(nullable = false)
    @NotNull(message = "LGA is required")
    private Long lgaId;
    @Column(nullable = false)
    @NotNull(message = "Name is required")
    private String name;
    @Basic
    @Column(name = "type")
    private String type;
    private String address;
    private Integer archived = 0;
    private UUID uid;

    @Column(name = "state_uid")
    private UUID stateUid;
    @Column(name = "lga_uid")
    private UUID lgaUid;

    public School(Long id, Long stateId, Long lgaId, String name, String type, String address, Integer archived) {
        this.id = id;
        this.stateId = stateId;
        this.lgaId = lgaId;
        this.name = name;
        this.type = type;
        this.address = address;
        this.archived = archived;
    }

    @PrePersist
    public void update() {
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
        School school = (School) o;
        return getId() != null && Objects.equals(getId(), school.getId());
    }

    @Override
    public final int hashCode() {
        return getClass().hashCode();
    }

    public static School fromDTO(SchoolDTO schoolDTO) {
        return School.builder()
                .id(schoolDTO.getId())
                .stateId(schoolDTO.getStateId())
                .lgaId(schoolDTO.getLgaId())
                .name(schoolDTO.getName())
                .type(schoolDTO.getType())
                .address(schoolDTO.getAddress())
                .archived(schoolDTO.getArchived())
                .uid(schoolDTO.getUid())
                .build();
    }
}
