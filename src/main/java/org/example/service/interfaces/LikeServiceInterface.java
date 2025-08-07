package org.example.service.interfaces;

import org.example.model.Post;
import org.example.model.User;

public interface LikeServiceInterface {
    boolean removeLike(User loggedInUser, Post currentPost);
    boolean isUserLiked(User user,Post post);
    int getLikeCount(Post post);
    boolean addLike(User user, Post post);
}
