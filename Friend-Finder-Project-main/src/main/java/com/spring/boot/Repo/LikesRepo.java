package com.spring.boot.Repo;

import com.spring.boot.Model.Likes;
import com.spring.boot.Model.Post;
import com.spring.boot.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LikesRepo extends JpaRepository<Likes, Long> {
    boolean existsByUserAndPost(User user, Post post);
    List<Likes>findAllByPost_Id(long postId);
}
