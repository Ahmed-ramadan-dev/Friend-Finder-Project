package com.spring.boot.Repo;

import com.spring.boot.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FriendsRepo extends JpaRepository<User, Long>  {
    @Query("SELECT u.friends FROM User u WHERE u.id = :userId")
    List<User> findAllFriendsByUserId(@Param("userId") Long userId);
}
