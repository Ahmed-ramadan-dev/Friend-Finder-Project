package com.spring.boot.Mapper;

import com.spring.boot.Dto.ResponseVideoDto;
import com.spring.boot.Model.Video;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface VideoMapper {
    VideoMapper VIDEO_MAPPER = Mappers.getMapper(VideoMapper.class);
    List<ResponseVideoDto>toResponseVideoDto(List<Video> videos);
}
