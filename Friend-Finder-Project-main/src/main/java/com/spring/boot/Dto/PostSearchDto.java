package com.spring.boot.Dto;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.spring.boot.Model.*;
import io.swagger.v3.oas.annotations.media.Schema;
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
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(
        name = "PostSearchDto",
        description = "DTO representing the response details of an Post"
)
public class PostSearchDto {
    @Schema(
            description = "Unique identifier of the Post",
            example = "1",
            requiredMode = Schema.RequiredMode.AUTO
    )
    private Long id;
    @Schema(
            description = "Text content of the Post",
            example = "This is my first post!"
    )
    private String text;
    @Schema(
            description = "Date and time when the Post was created",
            example = "2025-09-28T14:30:00"
    )
    private LocalDateTime createdAt;
    @Schema(
            description = "Image associated with the Post, if available"
    )
   private ResponseImagesDto responseImagesDto;
    @Schema(
            description = "Video associated with the Post, if available"
    )
   private ResponseVideoDto responseVideoDto;

}
