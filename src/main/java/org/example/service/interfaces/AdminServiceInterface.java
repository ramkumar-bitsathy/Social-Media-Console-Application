package org.example.service.interfaces;

import org.example.model.Admin;
import org.example.model.Comment;
import org.example.model.Post;
import org.example.model.User;

public interface AdminServiceInterface {
    boolean removeAccountService(User user);
    boolean removeCommentService(Comment comment);
    boolean removePostService(Post post);
    Admin getAdmin(String username);
    boolean desAdminExist(String username);
    boolean registerAdmin(Admin user);
}
