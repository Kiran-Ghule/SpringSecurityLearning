package com.learning.SpringSecurity.DTO;

import com.learning.SpringSecurity.Entities.Enums.Roles;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.management.relation.Role;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SignUpDTO {

    private String email;
    private String password;
    private String name;
    private Set<Roles> roles;
}
