package com.spring.boot.Dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ResponseDetailsDto {
    private String username;
    private String name;
    private String photoProfile;
    private int friendCount;

}
