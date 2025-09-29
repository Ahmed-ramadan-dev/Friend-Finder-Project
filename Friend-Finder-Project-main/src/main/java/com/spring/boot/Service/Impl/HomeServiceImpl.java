package com.spring.boot.Service.Impl;

import com.spring.boot.Dto.*;
import com.spring.boot.Help.CurrentUser;
import com.spring.boot.Mapper.AlbumMapper;
import com.spring.boot.Mapper.PostMapper;
import com.spring.boot.Mapper.SearchMapper;
import com.spring.boot.Mapper.UserDetailsMapper;
import com.spring.boot.Model.Album;
import com.spring.boot.Model.Post;
import com.spring.boot.Model.User;
import com.spring.boot.Repo.AlbumRepo;
import com.spring.boot.Repo.LikesRepo;
import com.spring.boot.Repo.PostRepo;
import com.spring.boot.Repo.UserRepo;
import com.spring.boot.Service.HomeService;
import org.mapstruct.factory.Mappers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class HomeServiceImpl implements HomeService {
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private PostRepo postRepo;
    @Autowired
    private CurrentUser currentUser;
    @Autowired
    private LikesRepo likesRepo;
    @Autowired
    private AlbumRepo albumRepo;
    private final AlbumMapper albumMapper = Mappers.getMapper(AlbumMapper.class);
    private final UserDetailsMapper userDetailsMapper = Mappers.getMapper(UserDetailsMapper.class);


    @Override
    public ResponseSearchDto searchUsers(String key) {
        List<User> users = userRepo.findAllByNameContainingIgnoreCase(key);
        List<Post> posts = postRepo.findAllByTextContainingIgnoreCase(key);
        List<UserSearchDto> userSearchDtos = SearchMapper.SEARCH_MAPPER.toUserSearchDtos(users);
        List<PostSearchDto> postSearchDtos = SearchMapper.SEARCH_MAPPER.toPostSearchDtos(posts);
        return new ResponseSearchDto(userSearchDtos, postSearchDtos);

    }

    @Override
    public List<ResponsePostDto> getAllPostCCureentUser() {
        TokenRequestDto tokenRequestDto = currentUser.getCurrentUser();
        List<Post> post = postRepo.findAllByUser_Id(tokenRequestDto.getId());
        List<ResponsePostDto> responsePostDtoList = PostMapper.POST_MAPPER.toResponsePostDtoList(post);
        return responsePostDtoList;
    }

    @Override
    public ResponseEntity<List<ResponseAlbumDto>> getAllAlbum() {
        TokenRequestDto tokenRequestDto = currentUser.getCurrentUser();

        List<Album> albums = albumRepo.findAllByUserId(tokenRequestDto.getId());
        List<ResponseAlbumDto> response = albums.stream()
                .map(albumMapper::toResponseAlbumDto)
                .toList();

        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<List<ResponseDetailsDto>> getUserDetails() {
        TokenRequestDto tokenRequestDto = currentUser.getCurrentUser();
        List<User> users = userRepo.findAll();
        List<ResponseDetailsDto> response = users.stream()
                .map(UserDetailsMapper.USER_DETAILS_MAPPER::toResponseDetailsDto)
                .toList();
        return ResponseEntity.ok(response);

    }
}