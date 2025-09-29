package com.spring.boot.Mapper;


import com.spring.boot.Dto.RequestCreatePostDto;
import com.spring.boot.Dto.ResponsePostDto;
import com.spring.boot.Model.Post;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import java.util.List;

@Mapper
public interface PostMapper {
    PostMapper POST_MAPPER = Mappers.getMapper(PostMapper.class);
    @Mapping(target = "image", source = "responseImagesDto")
    @Mapping(target = "video", source = "responseVideoDto")
    Post toPost (RequestCreatePostDto requestCreatePostDto);
    @Mapping(source = "user", target = "userProfileDto")
    @Mapping(source = "video", target = "responseVideoDto")
    @Mapping(source = "image", target = "responseImagesDto")
    ResponsePostDto toResponsePostDto (Post post);
    List<ResponsePostDto> toResponsePostDtoList(List<Post> posts);
}
