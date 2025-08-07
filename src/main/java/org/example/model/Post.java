package org.example.model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Post implements Serializable {
    private int postId;
    private int userId;
    private String content;
    private LocalDateTime createdAt;
    private int categoryId; // optional, used for display if needed

    // no-arg constructor
    public Post() {}

    public Post(int userId,String content, int categoryId) {
        this.userId = userId;
        this.content = content;
        this.categoryId = categoryId;
    }

    // Getters and setters
    public int getPostId() { return postId; }
    public void setPostId(int postId) { this.postId = postId; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }

    @Override
    public String toString() {
        return "Post{" +
                "postId=" + postId +
                ", userId=" + userId +
                ", content='" + content + '\'' +
                ", createdAt=" + createdAt +
                ", author='" + categoryId + '\'' +
                '}';
    }
}
