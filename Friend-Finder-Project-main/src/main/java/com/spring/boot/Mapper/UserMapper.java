package com.spring.boot.Mapper;

import com.spring.boot.Dto.TokenRequestDto;
import com.spring.boot.Dto.UserProfileDto;
import com.spring.boot.Dto.UserSignUpDto;
import com.spring.boot.Model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UserMapper {
    UserMapper USER_MAPPER = Mappers.getMapper(UserMapper.class);
    User toUser(UserSignUpDto userSignUpDto);
    @Mapping(source = "role",target = "roleDto")
    TokenRequestDto toTokenRequestDto(User user);
    UserProfileDto toUserProfileDto(User user);
}
