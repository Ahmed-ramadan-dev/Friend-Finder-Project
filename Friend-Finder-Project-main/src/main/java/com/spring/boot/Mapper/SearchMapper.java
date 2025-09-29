package com.spring.boot.Mapper;

import com.spring.boot.Dto.PostSearchDto;
import com.spring.boot.Dto.UserSearchDto;
import com.spring.boot.Model.Post;
import com.spring.boot.Model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface SearchMapper {
    SearchMapper SEARCH_MAPPER = Mappers.getMapper(SearchMapper.class);
    UserSearchDto toUserSearchDto(User user);
    @Mapping(source ="image" , target = "responseImagesDto")
    @Mapping(source ="video" , target = "responseVideoDto")
    PostSearchDto toPostSearchDto(Post post);
    List<UserSearchDto> toUserSearchDtos(List<User> users);
    List<PostSearchDto> toPostSearchDtos(List<Post> posts);
}

