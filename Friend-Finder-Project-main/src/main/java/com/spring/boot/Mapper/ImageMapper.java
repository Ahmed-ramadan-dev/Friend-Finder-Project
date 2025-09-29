package com.spring.boot.Mapper;

import com.spring.boot.Dto.ResponseImagesDto;
import com.spring.boot.Model.Image;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface ImageMapper {
    ImageMapper IMAGE_MAPPER = Mappers.getMapper(ImageMapper.class);
   List<ResponseImagesDto> toResponseImageDto(List<Image>image);
}
