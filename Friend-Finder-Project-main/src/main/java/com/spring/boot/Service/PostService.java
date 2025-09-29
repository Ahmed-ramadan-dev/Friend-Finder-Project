package com.spring.boot.Service;

import com.spring.boot.Dto.ResponseCommentsDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

public interface PostService {
    public void createLike(long postId);
    public Long getAllLikes(long postId);
    public void createComment( long postId,  String comment);
    public List< ResponseCommentsDto>getAllComments(long postId);
}
