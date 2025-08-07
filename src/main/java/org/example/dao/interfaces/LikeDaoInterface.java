package org.example.dao.interfaces;

public interface LikeDaoInterface {
    boolean likePost(int userId, int postId);
    boolean unlikePost(int userId, int postId);
    int getLikeCount(int postId);
    boolean hasUserLiked(int userId, int postId);
}
