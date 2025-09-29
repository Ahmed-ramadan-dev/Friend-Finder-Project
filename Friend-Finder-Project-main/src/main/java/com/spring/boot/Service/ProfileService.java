package com.spring.boot.Service;

import com.spring.boot.Dto.ResponseFriendsDto;
import com.spring.boot.Dto.ResponseImagesDto;
import com.spring.boot.Dto.ResponseVideoDto;
import com.spring.boot.Dto.UserProfileDto;

import java.util.List;

public interface ProfileService {
    public UserProfileDto getUserProfile();
    public List<ResponseFriendsDto> getAllFriends();
    List<ResponseImagesDto> getAllImages();
    public List<ResponseVideoDto> getAllVideos();
}
