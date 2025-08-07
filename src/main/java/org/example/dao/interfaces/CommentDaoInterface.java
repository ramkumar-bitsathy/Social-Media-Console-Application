package org.example.dao.interfaces;

import org.example.model.Comment;

import java.util.List;

public interface CommentDaoInterface {
    List<Comment> getCommentsByPostId(int postId);
    boolean addComment(Comment comment);
    boolean deleteComment(int commentId,int UserId);

    List<Comment> getAllComments();

    Comment getCommentById(int commentId);
}
