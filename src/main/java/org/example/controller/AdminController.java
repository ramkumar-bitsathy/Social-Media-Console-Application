package org.example.controller;

import org.example.model.Admin;
import org.example.model.Comment;
import org.example.model.Post;
import org.example.model.User;
import org.example.service.AdminServiceImplementation;

/**
 * AdminController - controller for admin
 */
public class AdminController {

    static AdminServiceImplementation adminServiceImplementation = new AdminServiceImplementation();

    /**
     * Controller method for removing account from db by admin
     * @param user - account user
     * @return - boolean
     */
    public static boolean removeAccountController(User user){
        return adminServiceImplementation.removeAccountService(user);
    }

    /**
     * Controller method for removing post from db by admin
     * @param post - post to remove
     * @return - boolean
     */
    public static boolean removePostController(Post post) {
        return adminServiceImplementation.removePostService( post);
    }

    /**
     * Controller method for removing comment from db by admin
     * @param comment - comment to remove
     * @return - boolean
     */
    public static boolean removeCommentController(Comment comment){
        return adminServiceImplementation.removeCommentService(comment);
    }

    /**
     * Controller that gets the Admin using username
     * @param username - admin with username
     * @return - Admin
     */
    public static Admin getAdmin(String username) {
        return adminServiceImplementation.getAdmin(username);
    }


    /**
     * Checks wheter user with username exits
     * @param username - Admin with username
     * @return - Boolean
     */
    public static boolean doesUserExist(String username) {
        return adminServiceImplementation.desAdminExist(username);
    }

    /**
     * Controller for registering new admin in db
     * @param user - new Admin user
     * @return - boolean
     */
    public static boolean registerUser(Admin user) {
        return adminServiceImplementation.registerAdmin(user);
    }
}
