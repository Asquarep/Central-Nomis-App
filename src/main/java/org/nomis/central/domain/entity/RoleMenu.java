package org.nomis.central.domain.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;


//@Entity
//@Getter
//@Setter
//@EqualsAndHashCode
//@Table(name = "role_menu")

@Entity
@Data
@EqualsAndHashCode
@Table(name = "role_menu", schema = "public", catalog = "nomis")
@IdClass(RoleMenuPK.class)
public class RoleMenu  implements Serializable{

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "role_id")
    private Long roleId;

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "menu_id")
    private Long menuId;

    @Basic
    @Column(name = "uid", insertable = false, updatable = false)
    private String uid;

    @ManyToOne
    @JoinColumn(name = "menu_id", referencedColumnName = "id", insertable = false, updatable = false)
    private Menu menuByMenuId;


}
