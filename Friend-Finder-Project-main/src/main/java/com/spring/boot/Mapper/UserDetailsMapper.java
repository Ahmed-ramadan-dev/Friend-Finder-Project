package com.spring.boot.Mapper;

import com.spring.boot.Dto.ResponseDetailsDto;
import com.spring.boot.Model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UserDetailsMapper {
    UserDetailsMapper USER_DETAILS_MAPPER = Mappers.getMapper(UserDetailsMapper.class);
    @Mapping(target = "friendCount", expression = "java(user.getFriendsCount())")
    ResponseDetailsDto toResponseDetailsDto(User user);

}
