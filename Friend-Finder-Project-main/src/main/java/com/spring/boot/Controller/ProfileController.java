package com.spring.boot.Controller;

import com.spring.boot.Dto.*;
import com.spring.boot.Service.ProfileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/profile")
@Tag(name = "ProfileController", description = "APIs for managing user profile, friends, images, and videos")
public class ProfileController {
    @Autowired
    private ProfileService profileService;

    @GetMapping("/get-user-profile")
    @Operation(
            summary = "Get user profile",
            description = "Retrieve the profile details of the authenticated user."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "User profile retrieved successfully"),
            @ApiResponse(responseCode = "401", description = "User not authenticated"),
            @ApiResponse(responseCode = "404", description = "User not found")
    })
    public ResponseEntity< UserProfileDto> getUserProfile() {
            return ResponseEntity.ok(profileService.getUserProfile());

    }



    @GetMapping("/get-all-friends")
    @Operation(
            summary = "Get all friends",
            description = "Retrieve the friend list of the authenticated user."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Friends retrieved successfully"),
            @ApiResponse(responseCode = "401", description = "User not authenticated")
    })
    public ResponseEntity<List<ResponseFriendsDto>> getAllFriends() {

        return ResponseEntity.ok(profileService.getAllFriends());
    }



    @GetMapping("/get-all-images")
    @Operation(
            summary = "Get all images",
            description = "Retrieve all images uploaded by the authenticated user."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Images retrieved successfully"),
            @ApiResponse(responseCode = "401", description = "User not authenticated")
    })
    public ResponseEntity<List<ResponseImagesDto>> getAllImages() {
      return ResponseEntity.ok(profileService.getAllImages());
    }




    @GetMapping("/get-all-video")
    @Operation(
            summary = "Get all videos",
            description = "Retrieve all videos uploaded by the authenticated user."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Videos retrieved successfully"),
            @ApiResponse(responseCode = "401", description = "User not authenticated")
    })
    public ResponseEntity<List<ResponseVideoDto>> getAllVideos() {
    return ResponseEntity.ok(profileService.getAllVideos());
    }


}
