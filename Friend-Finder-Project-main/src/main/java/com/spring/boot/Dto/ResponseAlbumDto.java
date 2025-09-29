package com.spring.boot.Dto;

import com.spring.boot.Model.Image;
import com.spring.boot.Model.Video;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.CascadeType;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Schema(
        name = "ResponseAlbumDto",
        description = "DTO representing the response details of an Album containing images and videos"
)
public class ResponseAlbumDto {

    @Schema(
            description = "Title of the album",
            example = "Summer Vacation 2025"
    )
    private String title;

    @Schema(
            description = "Description of the album",
            example = "Photos and videos from my summer vacation trip."
    )
    private String description;

    @Schema(
            description = "List of images included in the album"
    )
    private List<ResponseImagesDto> responseImagesDtos;

    @Schema(
            description = "List of videos included in the album"
    )
    private List<ResponseVideoDto> responseVideoDtos;
}

