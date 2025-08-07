package org.example.model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Like implements Serializable {
    private int id;
    private int userId;
    private int postId;
    private LocalDateTime likedAt;

    // no-arg constructor
    public Like() {}

    public Like(int id, int userId, int postId, LocalDateTime likedAt) {
        this.id = id;
        this.userId = userId;
        this.postId = postId;
        this.likedAt = likedAt;
    }

    public Like(int userId, int postId) {
        this.userId = userId;
        this.postId = postId;
        this.likedAt = LocalDateTime.now();
    }

    // Getters
    public int getId() {
        return id;
    }

    public int getUserId() {
        return userId;
    }

    public int getPostId() {
        return postId;
    }

    public LocalDateTime getLikedAt() {
        return likedAt;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setPostId(int postId) {
        this.postId = postId;
    }

    public void setLikedAt(LocalDateTime likedAt) {
        this.likedAt = likedAt;
    }

    @Override
    public String toString() {
        return "Like{" +
                "id=" + id +
                ", userId=" + userId +
                ", postId=" + postId +
                ", likedAt=" + likedAt +
                '}';
    }
}
