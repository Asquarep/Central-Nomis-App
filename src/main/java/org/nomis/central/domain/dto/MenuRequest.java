package org.nomis.central.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.nomis.central.domain.entity.Menu;

import java.util.Set;
import java.util.TreeSet;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MenuRequest {

    private Long id;
    private String name;

    private String state;

    private int archived=0;

    private String type ="LINK";

    private String level = "LEVEL_1";

    private Integer position = 1;

    private String icon;

    private String code;

    private UUID uuid;

    private String tooltip;

    private String breadcrumb;

    private String url;

    private Boolean disabled = false;

    private String parentName;

    private Integer parentId;
    private Set<Menu> subs = new TreeSet<>();
}
