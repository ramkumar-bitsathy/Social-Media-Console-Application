package org.example.model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Follow implements Serializable {
    private int id;
    private int userId;
    private int followingId;
    private LocalDateTime followedAt;

    // no-arg constructor
    public Follow() {}

    public Follow(int id, int userId, int followingId, LocalDateTime followedAt) {
        this.id = id;
        this.userId = userId;
        this.followingId = followingId;
        this.followedAt = followedAt;
    }

    public Follow(int userId, int followingId) {
        this.userId = userId;
        this.followingId = followingId;
        this.followedAt = LocalDateTime.now();
    }

    // Getters
    public int getId() {
        return id;
    }

    public int getUserId() {
        return userId;
    }

    public int getFollowingId() {
        return followingId;
    }

    public LocalDateTime getFollowedAt() {
        return followedAt;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setFollowingId(int followingId) {
        this.followingId = followingId;
    }

    public void setFollowedAt(LocalDateTime followedAt) {
        this.followedAt = followedAt;
    }

    @Override
    public String toString() {
        return "Follow{" +
                "id=" + id +
                ", userId=" + userId +
                ", followingId=" + followingId +
                ", followedAt=" + followedAt +
                '}';
    }
}
