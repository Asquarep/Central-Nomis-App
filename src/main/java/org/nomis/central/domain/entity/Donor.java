package org.nomis.central.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.nomis.central.domain.dto.DonorDTO;

import java.util.Collection;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
@Table(name = "donor", schema = "public", catalog = "nomis")
public class Donor extends Audit {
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

    @OneToMany(mappedBy = "donorByDonorId")
    private Collection<CboProject> cboProjects;

    @Basic
    @Column(name = "archived")
    private Integer archived=0;

    public static Donor fromDto(DonorDTO dto){
        return Donor.builder()
                .id(dto.getId())
                .name(dto.getName())
                .description(dto.getDescription())
                .code(dto.getCode())
                .build();
    }

}
