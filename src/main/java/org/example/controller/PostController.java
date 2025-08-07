package org.example.controller;

import org.example.dao.PostDaoImplementation;
import org.example.model.Category;
import org.example.model.Post;
import org.example.model.User;
import org.example.service.PostServiceImplementation;
import org.example.utils.AppLogger;
import org.example.utils.ScannerSingleton;

import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;
import java.util.logging.Logger;

public class PostController {
    private static final PostDaoImplementation postDAO = new PostDaoImplementation();

    static Scanner scanner = ScannerSingleton.getInstance();
    static PostServiceImplementation postServiceImplementation = new PostServiceImplementation();
    static Logger logger = AppLogger.getLogger();

    /**
     * Creates post by getting content.
     * @param loggedInUser - for the current user
     * @return = boolean
     */
    public static boolean createPost(User loggedInUser,String content,int categoryId) {
        Post post = new Post(loggedInUser.getUserId(),content,categoryId);
        return postServiceImplementation.createPost(post);
    }

    // gets posts of given user
    public static List<Post> getPostOfUserController(User user){
        logger.info("given user's post is returned as List");
        return postServiceImplementation.getPostList(user);
    }

    //gets all posts
    public static LinkedList<Post> getAllFeed(){
        logger.info("requested All feeds through controller");
        return postServiceImplementation.getAllFeeds();
    }

    // gets following user's posts
    public static LinkedList<Post> getFollowingFeed(User loggedInUser) {
        return postServiceImplementation.getFollowingFeeds(loggedInUser);
    }

    // gets posts by selected category
    public static LinkedList<Post> getFeedByCategoryController(Category category) {
        return postServiceImplementation.getFeedByCategoryService(category);
    }

    // deletes post
    public static boolean deletePostController(int postIdToBeDeleted,User loggedInUser) {
        return postServiceImplementation.deletePostService(postIdToBeDeleted,loggedInUser);
    }

    // gets post by id
    public static Post getPostByIdController(int postId) {
        return postServiceImplementation.getPostByIdService(postId);
    }


    // ###new2
    public static boolean editPostController(int postId,String editedPostContent,User loggedInUser) {
        // bean creation
        Post post = postServiceImplementation.getPostByIdService(postId);
        post.setContent(editedPostContent);

        return postServiceImplementation.editPostService(post,loggedInUser);
    }
}
