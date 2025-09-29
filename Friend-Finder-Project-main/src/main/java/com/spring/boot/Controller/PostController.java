package com.spring.boot.Controller;

import com.spring.boot.Dto.ResponseCommentsDto;
import com.spring.boot.Model.Post;
import com.spring.boot.Service.PostService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/post")
@Tag(name = "PostController", description = "APIs for managing posts, likes, and comments")
public class PostController {
    @Autowired
    private PostService postService;

    @PostMapping("/create-like")
    @Operation(
            summary = "Create like on a post",
            description = "Allows the authenticated user to like a specific post."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Like created successfully"),
            @ApiResponse(responseCode = "400", description = "Like already exists"),
            @ApiResponse(responseCode = "401", description = "User not authenticated"),
            @ApiResponse(responseCode = "404", description = "Post not found")
    })
    public ResponseEntity<String> createLike(@RequestParam long postId) {
    postService.createLike(postId);
    return ResponseEntity.ok("Post created successfully");


    }
    @GetMapping("/get-All-likes")
    @Operation(
            summary = "Get all likes on a post",
            description = "Retrieve the total number of likes for a specific post."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Likes retrieved successfully"),
            @ApiResponse(responseCode = "401", description = "User not authenticated"),
            @ApiResponse(responseCode = "404", description = "Post not found")
    })
    public ResponseEntity<Long> getAllLikes(@RequestParam long postId) {
    return ResponseEntity.ok(postService.getAllLikes(postId));
    }



    @PostMapping("/create-comment")
    @Operation(
            summary = "Create comment on a post",
            description = "Allows the authenticated user to add a comment to a specific post."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Comment created successfully"),
            @ApiResponse(responseCode = "400", description = "Comment cannot be empty"),
            @ApiResponse(responseCode = "401", description = "User not authenticated"),
            @ApiResponse(responseCode = "404", description = "Post not found")
    })
    public ResponseEntity<String> createComment(@RequestParam long postId, @RequestParam String comment) {
        postService.createComment(postId, comment);
        return ResponseEntity.ok("Comment created successfully");
    }



@GetMapping("/get-all-comments")
@Operation(
        summary = "Get all comments on a post",
        description = "Retrieve all comments associated with a specific post."
)
@ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Comments retrieved successfully"),
        @ApiResponse(responseCode = "401", description = "User not authenticated"),
        @ApiResponse(responseCode = "404", description = "Post not found")
})
    public ResponseEntity<List<ResponseCommentsDto>> getAllComments(@RequestParam long postId) {
        postService.getAllComments(postId);
        return ResponseEntity.ok(postService.getAllComments(postId));

}


}
