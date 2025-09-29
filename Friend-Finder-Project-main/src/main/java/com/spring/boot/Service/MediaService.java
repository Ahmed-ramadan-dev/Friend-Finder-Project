package com.spring.boot.Service;

import com.spring.boot.Dto.RequestCreatePostDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.multipart.MultipartFile;

public interface MediaService {
    void createPost(String text, MultipartFile image, MultipartFile video);
}
