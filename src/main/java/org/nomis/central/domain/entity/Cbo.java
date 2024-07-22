package org.nomis.central.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.nomis.central.domain.dto.CboDTO;

import java.util.Collection;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
@Table(name = "cbo", schema = "public", catalog = "nomis")
public class Cbo extends Audit {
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
    @Column(name = "uid", insertable = false, updatable = false)
    private String uid;

    @OneToMany(mappedBy = "cboByCboId")
    private Collection<CboProject> cboProjects;

    @Basic
    @Column(name = "archived")
    private Integer archived;

    public static Cbo fromDto(CboDTO cboDTO){
        return Cbo.builder()
                .id(cboDTO.getId())
                .name(cboDTO.getName())
                .description(cboDTO.getDescription())
                .code(cboDTO.getCode())
                .build();
    }


}
