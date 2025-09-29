package com.spring.boot.Repo;

import com.spring.boot.Model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PostRepo extends JpaRepository<Post,Long> {
    List<Post> findAllByUser_Id(Long id);
    Optional<Post> findById(Long id);
    List<Post> findAllByTextContainingIgnoreCase(String key);
}
