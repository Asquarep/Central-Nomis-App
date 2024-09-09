package org.nomis.central.domain.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Set;
import java.util.TreeSet;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "menu")
public class Menu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String label;

    private int archived=0;

    private String type ="LINK";

    private String level = "LEVEL_1";

    private Integer position = 1;

    private String icon;
    private String iconSource;

    private String code;

    private String tooltip;

    private String breadcrumb;

    private String url;

    private Boolean disabled = false;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "parent_id", referencedColumnName = "id", insertable = false, updatable = false)
    private Menu parent;

    private String parentName;

    @Column(name = "parent_id")
    private Integer parentId;

    @OneToMany(mappedBy = "parent", fetch = FetchType.LAZY)
    private Set<Menu> children = new TreeSet<>();

//    @ManyToMany(fetch = FetchType.LAZY)
//    @JoinTable(
//            name = "role_menu",
//            joinColumns = @JoinColumn(name = "menu_id"),
//            inverseJoinColumns = @JoinColumn(name = "role_id"))
//    private Set<Role> roles;
}
