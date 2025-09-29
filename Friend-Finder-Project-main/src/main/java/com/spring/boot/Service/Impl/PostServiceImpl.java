package com.spring.boot.Service.Impl;

import com.spring.boot.Dto.ResponseCommentsDto;
import com.spring.boot.Dto.TokenRequestDto;
import com.spring.boot.Dto.UserCurrentDto;
import com.spring.boot.Exception.SystemException;
import com.spring.boot.Help.CurrentUser;
import com.spring.boot.Mapper.CommentMapper;
import com.spring.boot.Model.Comment;
import com.spring.boot.Model.Likes;
import com.spring.boot.Model.Post;
import com.spring.boot.Model.User;
import com.spring.boot.Repo.CommentRepo;
import com.spring.boot.Repo.LikesRepo;
import com.spring.boot.Repo.PostRepo;
import com.spring.boot.Repo.UserRepo;
import com.spring.boot.Service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostServiceImpl implements PostService {
    @Autowired
    private CurrentUser currentUser;
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private PostRepo postRepo;
    @Autowired
    private LikesRepo likesRepo;
    @Autowired
    private CommentRepo commentRepo;


    @Override
    public void createLike(long postId) {
        TokenRequestDto tokenRequestDto = currentUser.getCurrentUser();
        User user = userRepo.findById(tokenRequestDto.getId())
                .orElseThrow(() -> new SystemException("User.not.found", HttpStatus.NOT_FOUND));

        Post post = postRepo.findById(postId)
                .orElseThrow(() -> new SystemException("Post.not.found", HttpStatus.NOT_FOUND));

        if (likesRepo.existsByUserAndPost(user, post)) {
            throw new SystemException("Like.already.exists", HttpStatus.BAD_REQUEST);
        }

        Likes like = new Likes();
        like.setUser(user);
        like.setPost(post);

        likesRepo.save(like);
    }

    @Override
    public Long getAllLikes(long postId) {
    List<Likes> likes = likesRepo.findAllByPost_Id(postId);
    return (long) likes.size();

    }

    @Override
    public void createComment(long postId, String comment) {
        TokenRequestDto tokenRequestDto = currentUser.getCurrentUser();
        User user = userRepo.findById(tokenRequestDto.getId())
                .orElseThrow(() -> new SystemException("User.not.found", HttpStatus.NOT_FOUND));
        if(comment.equals("")){
            throw new SystemException("Comment.not.empty", HttpStatus.BAD_REQUEST);
        }
        Post post = postRepo.findById(postId)
                .orElseThrow(() -> new SystemException("Post.not.found", HttpStatus.NOT_FOUND));
        Comment comm = new Comment();
        comm.setUser(user);
        comm.setPost(post);
        comm.setText(comment);
        commentRepo.save(comm);

    }

    @Override
    public List<ResponseCommentsDto> getAllComments(long postId) {
        List<Comment> comment = commentRepo.findAllByPostId(postId);
          return  CommentMapper.COMMENT_MAPPER.toResponseCommentsDtoList(comment);


    }
}

