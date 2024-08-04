package org.nomis.central.domain.dto;


import lombok.*;
import org.nomis.central.domain.entity.Menu;

import javax.validation.constraints.NotBlank;
import java.util.Set;
import java.util.TreeSet;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MenuResponse {

    private Long id;
    @NotBlank(message = "name is mandatory")
    private String name;

    private int archived=0;

    private String code;

    private UUID uuid;

    private String url;

    private String parentName;

    public static MenuResponse fromEntity(Menu menu){
        return MenuResponse.builder()
                .id(menu.getId())
                .code(menu.getCode())
                .name(menu.getName())
                .parentName(menu.getParentName())
                .archived(menu.getArchived())
                .build();
    }


}
