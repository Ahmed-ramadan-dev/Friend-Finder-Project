package com.spring.boot.Service.Impl;

import com.spring.boot.Dto.RequestCreatePostDto;
import com.spring.boot.Dto.ResponseImagesDto;
import com.spring.boot.Dto.TokenRequestDto;
import com.spring.boot.Dto.UserCurrentDto;
import com.spring.boot.Exception.SystemException;
import com.spring.boot.Help.CurrentUser;
import com.spring.boot.Mapper.PostMapper;
import com.spring.boot.Model.Image;
import com.spring.boot.Model.Post;
import com.spring.boot.Model.User;
import com.spring.boot.Model.Video;
import com.spring.boot.Repo.ImageRepo;
import com.spring.boot.Repo.PostRepo;
import com.spring.boot.Repo.UserRepo;
import com.spring.boot.Repo.VideoRepo;
import com.spring.boot.Service.MediaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Objects;
import java.util.UUID;

@Service
public class MediaServiceImpl implements MediaService {
    @Autowired
    private CurrentUser currentUser;
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private PostRepo postRepo;
    @Autowired
    private VideoRepo videoRepo;
    @Autowired
    private ImageRepo imageRepo;


    @Override
    public void createPost(String text, MultipartFile image, MultipartFile video) {
        TokenRequestDto tokenRequestDto = currentUser.getCurrentUser();
        User user = userRepo.findById(tokenRequestDto.getId())
                .orElseThrow(() -> new SystemException("User.not.found", HttpStatus.NOT_FOUND));

        Post post = new Post();
        post.setText(text);
        post.setUser(user);

        if (image != null && !image.isEmpty()) {
            String imageUrl = saveFile(image, "images/");
            Image img = new Image();
            img.setImageUrl(imageUrl);
            img.setUser(user);
            post.setImage(img);
        }

        if (video != null && !video.isEmpty()) {
            String videoUrl = saveFile(video, "videos/");
            Video vid = new Video();
            vid.setVideoUrl(videoUrl);
            vid.setUser(user);
            post.setVideo(vid);
        }

        postRepo.save(post);
    }

    private String saveFile(MultipartFile file, String folder) {
        try {
            String filename = UUID.randomUUID() + "_" + file.getOriginalFilename();
            Path path = Paths.get("uploads/" + folder + filename);
            Files.createDirectories(path.getParent());
            Files.write(path, file.getBytes());
            return "/uploads/" + folder + filename;
        } catch (IOException e) {
            // رمي استثناء مخصص بدل RuntimeException
            throw new SystemException("File.upload.failed", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    }


