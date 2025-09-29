package com.spring.boot.Dto;

import com.spring.boot.Model.*;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ResponsePostDto {
    private String text;
    private LocalDateTime createdAt;
    private UserProfileDto userProfileDto;
    private ResponseVideoDto responseVideoDto;
    private ResponseImagesDto responseImagesDto;
}
