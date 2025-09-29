package com.spring.boot.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String password;
    private String name;
    private String photoProfile;
    private int friendCount = getFriendsCount();
    @OneToMany(fetch = FetchType.LAZY,mappedBy = "user", cascade = CascadeType.ALL,orphanRemoval = true)
    private List<Post> posts;
    @OneToMany(fetch = FetchType.LAZY,mappedBy = "user", cascade = CascadeType.ALL,orphanRemoval = true)
    private List<Comment> comments;
    @OneToMany(fetch = FetchType.LAZY,mappedBy = "user", cascade = CascadeType.ALL,orphanRemoval = true)
    private List<Likes> likes;
    @OneToMany(fetch = FetchType.LAZY,mappedBy = "user", cascade = CascadeType.ALL,orphanRemoval = true)
     private List<Image> images;
    @OneToMany(fetch = FetchType.LAZY,mappedBy = "user", cascade = CascadeType.ALL,orphanRemoval = true)
    private List<Video> videos;
    @OneToMany(fetch = FetchType.LAZY,mappedBy = "user", cascade = CascadeType.ALL,orphanRemoval = true)
    private List<Album> albums;
    @ManyToOne(fetch = FetchType.EAGER,cascade = CascadeType.ALL)
   private Role role;

    @ManyToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinTable(
            name = "user_friends",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "friend_id")
    )
    private List<User> friends;
    @Transient
    public int getFriendsCount() {
        return friends != null ? friends.size() : 0;
    }



}
