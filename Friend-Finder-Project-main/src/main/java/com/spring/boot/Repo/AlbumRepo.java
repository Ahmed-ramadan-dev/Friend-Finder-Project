package com.spring.boot.Repo;

import com.spring.boot.Model.Album;
import com.spring.boot.Model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlbumRepo extends JpaRepository<Album, Long> {
    List<Album> findAllByUserId(Long userId);
}
