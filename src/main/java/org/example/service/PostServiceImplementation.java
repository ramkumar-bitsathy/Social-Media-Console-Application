package org.example.service;

import org.example.controller.FollowController;
import org.example.dao.PostDaoImplementation;
import org.example.model.Category;
import org.example.model.Post;
import org.example.model.User;
import org.example.service.interfaces.PostServiceInterface;

import java.util.LinkedList;
import java.util.List;
import java.util.Set;

public class PostServiceImplementation implements PostServiceInterface {

    public static final PostDaoImplementation postDAO = new PostDaoImplementation();

    @Override
    public boolean createPost(Post post) {
        return postDAO.createPost(post);
    }

    @Override
    public List<Post> getPostList(User user){
        return postDAO.getPostsByUserId(user.getUserId());
    }

    @Override
    public LinkedList<Post> getAllFeeds(){
        return postDAO.getAllPosts();
    }

    @Override
    public LinkedList<Post> getFollowingFeeds(User user){
        LinkedList<Post> followingFeed = new LinkedList<>();
        LinkedList<Post> allFeed = postDAO.getAllPosts();
        Set<Integer> followingIds = FollowController.getFollowingIdSet(user);
        for(Post post : allFeed){
            if (followingIds.contains(post.getUserId())){
                followingFeed.add(post);
            }
        }
        return followingFeed;
    }

    @Override
    public LinkedList<Post> getFeedByCategoryService(Category category) {
        LinkedList<Post> allFeed = postDAO.getAllPosts();
        LinkedList<Post> categoryFeed = new LinkedList<>();

        for(Post post : allFeed){
            if (post.getCategoryId() == category.getCategoryId()){
                categoryFeed.add(post);
            }
        }
        return categoryFeed;
    }

    @Override
    public boolean deletePostService(int postIdToBeDeleted,User loggedInUser) {
        Post postOfId = postDAO.getPostById(postIdToBeDeleted);
        if (postOfId.getUserId() == loggedInUser.getUserId()){
            return postDAO.deletePost(postIdToBeDeleted);
        }
        return false;
    }

    @Override
    public Post getPostByIdService(int postIdToBeDeleted) {
        return postDAO.getPostById(postIdToBeDeleted);
    }

    @Override
    public boolean editPostService(Post post,User loggedInUser) {
        if(post.getUserId() == loggedInUser.getUserId()){
            return postDAO.updatePost(post);
        }
        return false;
    }
}