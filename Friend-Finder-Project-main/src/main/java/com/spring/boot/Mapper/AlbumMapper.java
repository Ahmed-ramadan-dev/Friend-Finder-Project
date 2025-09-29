package com.spring.boot.Mapper;

import com.spring.boot.Dto.ResponseAlbumDto;
import com.spring.boot.Dto.ResponseImagesDto;
import com.spring.boot.Dto.ResponseVideoDto;
import com.spring.boot.Model.Album;
import com.spring.boot.Model.Image;
import com.spring.boot.Model.Video;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AlbumMapper {
    AlbumMapper ALBUM_MAPPER = Mappers.getMapper(AlbumMapper.class);

    @Mapping(source = "images", target = "responseImagesDtos")
    @Mapping(source = "videos", target = "responseVideoDtos")
    ResponseAlbumDto toResponseAlbumDto(Album album);

    ResponseImagesDto toResponseImagesDto(Image image);
    ResponseVideoDto toResponseVideoDto(Video video);
}
