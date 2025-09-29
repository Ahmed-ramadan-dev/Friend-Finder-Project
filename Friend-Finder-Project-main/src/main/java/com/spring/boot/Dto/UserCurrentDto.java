package com.spring.boot.Dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class UserCurrentDto {
    private Long id;
    private String password;
    private String username;
    private RoleDto roleDto;
}

