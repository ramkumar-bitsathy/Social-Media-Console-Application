package org.example.controller;

import org.example.model.Post;
import org.example.model.User;
import org.example.service.LikeServiceImplementation;

public class LikeController {

    static LikeServiceImplementation likeServiceImplementation = new LikeServiceImplementation();

    // adds likes
    public static boolean addLike(User user, Post post){
        return likeServiceImplementation.addLike(user,post);
    }

    // gets like count
    public static int getLikeCount(Post post){
        return likeServiceImplementation.getLikeCount(post);
    }

    // checks whether user liked the post
    public static boolean isUserLiked(User user,Post post){
        return likeServiceImplementation.isUserLiked(user,post);
    }

    // removes like
    public static boolean removeLike(User loggedInUser, Post currentPost) {
        return likeServiceImplementation.removeLike(loggedInUser,currentPost);
    }
}
