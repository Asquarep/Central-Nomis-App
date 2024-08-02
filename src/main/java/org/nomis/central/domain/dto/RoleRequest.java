package org.nomis.central.domain.dto;


import lombok.*;
import org.nomis.central.domain.entity.Menu;

import java.util.List;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RoleRequest {
    private String name;
    private String description;
    private Set<String> permissions;
    private List<Long> menuIds;
}
