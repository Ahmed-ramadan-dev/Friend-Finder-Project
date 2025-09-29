package com.spring.boot.Service.Impl;

import com.spring.boot.Dto.*;
import com.spring.boot.Exception.SystemException;
import com.spring.boot.Help.CurrentUser;
import com.spring.boot.Mapper.FriendMapper;
import com.spring.boot.Mapper.ImageMapper;
import com.spring.boot.Mapper.UserMapper;
import com.spring.boot.Mapper.VideoMapper;
import com.spring.boot.Model.Image;
import com.spring.boot.Model.User;
import com.spring.boot.Model.Video;
import com.spring.boot.Repo.FriendsRepo;
import com.spring.boot.Repo.ImageRepo;
import com.spring.boot.Repo.UserRepo;
import com.spring.boot.Repo.VideoRepo;
import com.spring.boot.Service.ProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class ProfileServiceImpl implements ProfileService {
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private CurrentUser currentUser;

    @Autowired
    private ImageRepo imageRepo;
    @Autowired
    private VideoRepo videoRepo;
    @Autowired
    private FriendsRepo friendsRepo;
    @Override
    public UserProfileDto getUserProfile() {
        TokenRequestDto tokenRequestDto = currentUser.getCurrentUser();
        User user = userRepo.findById(tokenRequestDto.getId())
                .orElseThrow(() -> new SystemException("User.not.found", HttpStatus.NOT_FOUND));
       return UserMapper.USER_MAPPER.toUserProfileDto(user);






    }

    @Override
    public List<ResponseFriendsDto> getAllFriends() {
        TokenRequestDto tokenRequestDto = currentUser.getCurrentUser();
       List<User> friend = friendsRepo.findAllFriendsByUserId(tokenRequestDto.getId());
        return friend.isEmpty()
                ? Collections.emptyList()
                : FriendMapper.FRIEND_MAPPER.FriendDtoToResponseFriendsDto(friend);

    }

    @Override
    public List<ResponseImagesDto> getAllImages() {
        TokenRequestDto tokenRequestDto = currentUser.getCurrentUser();
        List<Image>images = imageRepo.findByUserId(tokenRequestDto.getId());
        return images.isEmpty()
                ? Collections.emptyList()
                : ImageMapper.IMAGE_MAPPER.toResponseImageDto(images);
    }

    @Override
    public List<ResponseVideoDto> getAllVideos() {
        TokenRequestDto tokenRequestDto = currentUser.getCurrentUser();
        List<Video>videos = videoRepo.findAllByUserId(tokenRequestDto.getId());
        return videos.isEmpty()
                ? Collections.emptyList()
                : VideoMapper.VIDEO_MAPPER.toResponseVideoDto(videos);
    }


}
