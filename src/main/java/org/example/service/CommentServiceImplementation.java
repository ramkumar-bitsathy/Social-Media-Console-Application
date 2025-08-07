package org.example.service;

import org.example.dao.CommentDaoImplementation;
import org.example.model.Comment;
import org.example.model.Post;
import org.example.model.User;
import org.example.service.interfaces.CommentServiceInterface;

import java.util.ArrayList;
import java.util.List;

public class CommentServiceImplementation implements CommentServiceInterface {
    private static final CommentDaoImplementation commentDAO = new CommentDaoImplementation();

    public int getCommentCount(Post post){
        return commentDAO.commentCount(post.getPostId());
    }

    public boolean addComment(Comment comment) {
        return commentDAO.addComment(comment);
    }

    /**
     * Gets only the loggedin user's comment by filtering them
     * @param user
     * @param post
     * @return
     */
    public List<Comment> getMyComments(User user, Post post) {
        List<Comment> comments = commentDAO.getCommentsByPostId(post.getPostId());
        List<Comment> myComments = new ArrayList<>();
        for(Comment comment:comments){
            if(comment.getUserId() == user.getUserId()){
                myComments.add(comment);
            }
        }
        return myComments;
    }

    public List<Comment> getAllComments(User user,Post post){
        return commentDAO.getCommentsByPostId(post.getPostId());
    }

    public boolean deleteComment(Comment comment) {
        return commentDAO.deleteComment(comment.getId(),comment.getUserId());
    }

    @Override
    public List<Comment> getAllCommentsService() {
        return commentDAO.getAllComments();
    }

    @Override
    public Comment getCommentByIdService(int commentId) {
        return commentDAO.getCommentById(commentId);
    }
}
