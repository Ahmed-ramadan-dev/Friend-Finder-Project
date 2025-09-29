package com.spring.boot.Controller;

import com.spring.boot.Dto.*;
import com.spring.boot.Service.HomeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/home")
@Tag(name = "HomeController", description = "APIs for home, timeline, search, and user details")
public class HomeController {
    @Autowired
    private HomeService homeService;

    @GetMapping("/search")
    @Operation(summary = "Search users", description = "Search for users by a keyword.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Search results returned successfully"),
            @ApiResponse(responseCode = "404", description = "No users found matching the keyword")
    })
    public ResponseEntity<ResponseSearchDto> searchUsers(@RequestParam String key) {
        return ResponseEntity.ok(homeService.searchUsers(key));

    }

    @GetMapping("/timeline-post-current-user")
    @Operation(summary = "Get timeline posts of current user", description = "Retrieve all posts of the authenticated user.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Posts retrieved successfully"),
            @ApiResponse(responseCode = "401", description = "User not authenticated")
    })
    public ResponseEntity<List<ResponsePostDto>> getAllPostCCureentUser() {
        return ResponseEntity.ok(homeService.getAllPostCCureentUser());
    }


    @GetMapping("/timeline-get-Album")
    @Operation(summary = "Get all albums", description = "Retrieve all albums in the user's timeline.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Albums retrieved successfully"),
            @ApiResponse(responseCode = "401", description = "User not authenticated")
    })
    public ResponseEntity<List<ResponseAlbumDto>> getAllAlbum() {
        return ResponseEntity.ok(homeService.getAllAlbum().getBody());

    }

    @GetMapping("/get-UserDetails")
    @Operation(summary = "Get user details", description = "Retrieve details of the current authenticated user.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "User details retrieved successfully"),
            @ApiResponse(responseCode = "401", description = "User not authenticated"),
            @ApiResponse(responseCode = "404", description = "User not found")
    })
    public ResponseEntity<List<ResponseDetailsDto>> getUserDetails() {
        return ResponseEntity.ok(homeService.getUserDetails().getBody());
    }
}

