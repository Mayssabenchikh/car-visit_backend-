package com.carvisit.dto;

import com.carvisit.model.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private Role role;
    private Long centerId; // Keep for backward compatibility, but will be null for CENTER role users
}

