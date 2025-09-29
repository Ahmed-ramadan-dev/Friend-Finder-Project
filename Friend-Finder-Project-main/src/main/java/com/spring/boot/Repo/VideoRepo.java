package com.spring.boot.Repo;

import com.spring.boot.Model.Video;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface VideoRepo extends JpaRepository<Video,Long> {
    List<Video> findAllByUserId(Long userId);
}
