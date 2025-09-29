package com.spring.boot.Mapper;

import com.spring.boot.Dto.ResponseFriendsDto;
import com.spring.boot.Model.User;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface FriendMapper {
    FriendMapper FRIEND_MAPPER = Mappers.getMapper(FriendMapper.class);
   List<ResponseFriendsDto> FriendDtoToResponseFriendsDto(List<User> friends);
}
