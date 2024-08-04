package org.nomis.central.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RoleResponse {

    private String name;
    private String description;
    private String code;
    private Set<PermissionResponse> permissions;
    private Set<MenuResponse> menus;
}
