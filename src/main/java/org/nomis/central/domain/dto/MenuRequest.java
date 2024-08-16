package org.nomis.central.domain.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.nomis.central.domain.entity.Menu;
import org.nomis.central.domain.entity.Permission;


import java.util.Set;
import java.util.TreeSet;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MenuRequest {

    private Long id;
    @NotBlank(message = "name is mandatory")
    private String name;

    private String label;

    private int archived=0;

    private String type ="LINK";

    private String level = "LEVEL_1";

    private Integer position = 1;

    private String icon;
    private String iconSource;

    private String code;

    private UUID uuid;

    private String tooltip;

    private String breadcrumb;

    private String url;

    private Boolean disabled = false;

    private String parentName;

    private Integer parentId;

    private Set<Menu> children = new TreeSet<>();




}
