package org.nomis.central.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.nomis.central.domain.dto.ImplementerDTO;

import java.util.Collection;

@Entity
@Data
@Builder
@RequiredArgsConstructor
@AllArgsConstructor
//@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
@Table(name = "implementer", schema = "public", catalog = "nomis")
public class Implementer extends Audit {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "id")
    private Long id;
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
    private Integer archived=0;

    public static Implementer fromDto(ImplementerDTO dto){
        return Implementer.builder()
                .id(dto.getId())
                .name(dto.getName())
                .description(dto.getDescription())
                .code(dto.getCode())
                .uid(String.valueOf(dto.getUid()))
                .mechanism(dto.getMechanism())
                .mechanismId(dto.getMechanismId())
                .build();
    }


}
