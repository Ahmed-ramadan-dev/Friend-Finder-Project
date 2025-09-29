package com.spring.boot.Dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Schema(
        name = "RequestCreatePostDto",
        description = "DTO representing the request payload for creating a new Post"
)
public class RequestCreatePostDto {
    @Schema(
            description = "Text content of the Post",
            example = "This is my first post!"
    )
    private String text;
    @Schema(
            description = "Image attached to the Post, if provided"
    )
    private ResponseImagesDto responseImagesDto;
    @Schema(
            description = "Video attached to the Post, if provided"
    )
    private ResponseVideoDto responseVideoDto;
}
