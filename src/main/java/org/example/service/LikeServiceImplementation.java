package org.example.service;

import org.example.dao.LikeDaoImplementation;
import org.example.model.Post;
import org.example.model.User;
import org.example.service.interfaces.LikeServiceInterface;

public class LikeServiceImplementation implements LikeServiceInterface {
    public static final LikeDaoImplementation likeDAO = new LikeDaoImplementation();

    public boolean addLike(User user, Post post){
        return likeDAO.likePost(user.getUserId(), post.getPostId());
    }

    public int getLikeCount(Post post){
        return likeDAO.getLikeCount(post.getPostId());
    }

    public boolean isUserLiked(User user,Post post){
        return likeDAO.hasUserLiked(user.getUserId(),post.getPostId());
    }

    public boolean removeLike(User loggedInUser, Post currentPost) {
        return likeDAO.unlikePost(loggedInUser.getUserId(), currentPost.getPostId());
    }
}