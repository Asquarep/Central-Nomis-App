package org.nomis.central.dto;

import lombok.*;
import org.nomis.central.entity.Organization;
import org.nomis.central.entity.Role;

import java.security.Permission;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserResponseDTO {
    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private String email;
    private String phoneNumber;
    private String userUuid;
    private Set<Role> roles;
    private Set<Permission> permissions;
    private Organization organization;
}
