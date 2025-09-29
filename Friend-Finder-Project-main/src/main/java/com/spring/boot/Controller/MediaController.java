package com.spring.boot.Controller;

import com.spring.boot.Dto.RequestCreatePostDto;
import com.spring.boot.Service.MediaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.net.URI;

@RestController
@RequestMapping("/media")
@Tag(name = "MediaController", description = "APIs for creating and managing posts with media (images and videos)")
public class MediaController {

    @Autowired
    private MediaService mediaService;


    @PostMapping(value = "/create-post", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Operation(
            summary = "Create a new post",
            description = "Allows the authenticated user to create a post with text, and optionally upload an image or a video."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Post created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request (e.g., empty text or invalid file)"),
            @ApiResponse(responseCode = "401", description = "User not authenticated"),
            @ApiResponse(responseCode = "500", description = "File upload failed or internal server error")
    })
    public ResponseEntity<String> createPost(
            @RequestParam("text") String text,
            @RequestParam(value = "image", required = false) MultipartFile image,
            @RequestParam(value = "video", required = false) MultipartFile video) {

        mediaService.createPost(text, image, video);
        return ResponseEntity.ok("Post created successfully");
    }
}

