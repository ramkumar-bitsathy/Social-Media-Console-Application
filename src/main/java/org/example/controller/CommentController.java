package org.example.controller;

import org.example.model.Comment;
import org.example.model.Post;
import org.example.model.User;
import org.example.service.CommentServiceImplementation;

import java.util.List;


public class CommentController {


    static CommentServiceImplementation commentServiceImplementation = new CommentServiceImplementation();


    /**
     * Counts comments for given post
     * @param post - post fot which comments should be counted
     * @return - count of comments
     */
    public static int getCommentCount(Post post){
        return commentServiceImplementation.getCommentCount(post);
    }


    /**
     * Adds comment to db for given user and post
     * @param loggedInUser - current loggedInUser
     * @param currentPost - current post
     * @return - boolean
     */
    public static boolean addComment(User loggedInUser, Post currentPost,String comment) {
        // putting comment in bean
        Comment commentBean = new Comment();
        commentBean.setId(-1);
        commentBean.setContent(comment);
        commentBean.setUserId(loggedInUser.getUserId());
        commentBean.setPostId(currentPost.getPostId());

        return commentServiceImplementation.addComment(commentBean);
    }

    /**
     * gets comments for given user and post
     * @param user - given user
     * @param post - given post
     * @return - list of comments
     */
    public static List<Comment> getCommentsController(User user,Post post){
        return commentServiceImplementation.getAllComments(user,post);
    }

    /**
     * gets all comments by current loggedIn user
     * @param user - given user
     * @param post - given post
     * @return - list of comments
     */
    public static List<Comment> getMyCommentsController(User user,Post post){
        return commentServiceImplementation.getMyComments(user,post);

    }

    // deletes comments
    public static boolean deleteComment(Comment comment) {
        return commentServiceImplementation.deleteComment(comment);
    }

    // gets all comments as list
    public static List<Comment> getAllCommentsController() {
        return commentServiceImplementation.getAllCommentsService();
    }


    // gets comment by Id
    public static Comment getCommentByIdController(int commentIdToBeDeleted) {
        return commentServiceImplementation.getCommentByIdService(commentIdToBeDeleted);
    }
}
