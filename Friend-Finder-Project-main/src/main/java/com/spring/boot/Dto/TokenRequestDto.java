package com.spring.boot.Dto;

import com.spring.boot.Model.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class TokenRequestDto {
    private Long id;
    private String password;
    private String username;
    private RoleDto roleDto;
}
