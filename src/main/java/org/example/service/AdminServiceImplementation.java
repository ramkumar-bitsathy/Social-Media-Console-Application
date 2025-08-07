package org.example.service;

import org.example.dao.AdminDaoImplementation;
import org.example.dao.CommentDaoImplementation;
import org.example.dao.PostDaoImplementation;
import org.example.dao.UserDaoImplementation;
import org.example.model.Admin;
import org.example.model.Comment;
import org.example.model.Post;
import org.example.model.User;
import org.example.service.interfaces.AdminServiceInterface;

public class AdminServiceImplementation implements AdminServiceInterface {
    private static final UserDaoImplementation userDao = new UserDaoImplementation();
    private static final PostDaoImplementation postDao = new PostDaoImplementation();
    private static final CommentDaoImplementation commentDao = new CommentDaoImplementation();
    private static final AdminDaoImplementation adminDao = new AdminDaoImplementation();

    @Override
    public boolean removeAccountService(User user) {
        return userDao.delete(user.getUserId());
    }

    @Override
    public boolean removePostService(Post post) {
        return postDao.deletePost(post.getPostId());
    }

    @Override
    public Admin getAdmin(String username) {
        return adminDao.getByUsername(username);
    }

    @Override
    public boolean desAdminExist(String username) {
        return adminDao.containsUser(username);
    }

    @Override
    public boolean registerAdmin(Admin user) {
        return adminDao.insert(user);
    }

    public boolean removeCommentService(Comment comment){
        return commentDao.deleteComment(comment.getId(),comment.getUserId());
    }
}
