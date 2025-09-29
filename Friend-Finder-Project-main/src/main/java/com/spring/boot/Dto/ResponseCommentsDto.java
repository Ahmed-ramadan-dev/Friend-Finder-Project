package com.spring.boot.Dto;

import com.spring.boot.Model.User;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ResponseCommentsDto {
    private String userName;
    private String photo;
    private String text;
    private LocalDateTime createdAt;
}
