package org.example.service.interfaces;

import org.example.model.Comment;
import org.example.model.Post;
import org.example.model.User;

import java.util.List;

public interface CommentServiceInterface {

    int getCommentCount(Post post);
    boolean addComment(Comment comment);
    List<Comment> getMyComments(User user, Post post);
    List<Comment> getAllComments(User user, Post post);
    boolean deleteComment(Comment comment);

    List<Comment> getAllCommentsService();

    Comment getCommentByIdService(int commentIdToBeDeleted);
}
