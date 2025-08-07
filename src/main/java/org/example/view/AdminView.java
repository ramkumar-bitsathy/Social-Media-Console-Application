package org.example.view;

import org.example.controller.AdminController;
import org.example.controller.CommentController;
import org.example.controller.PostController;
import org.example.controller.UserController;
import org.example.model.Admin;
import org.example.model.Comment;
import org.example.model.Post;
import org.example.model.User;
import org.example.utils.ScannerSingleton;

import java.util.List;
import java.util.Scanner;

public class AdminView {
    Scanner scanner = ScannerSingleton.getInstance();

    /**
     * Shows admin view
     * @param loggedInAdmin
     */
    public void showAdminMenu(Admin loggedInAdmin){
        while(loggedInAdmin!=null) {

            System.out.println("-----------------------------------------");
            System.out.println("Welcoming Admin");
            System.out.println("-----------------------------------------");
            System.out.println("What you can do?");
            System.out.println("1. Remove an account from this social media");
            System.out.println("2. Remove a post");
            System.out.println("3. Remove a comment");
            System.out.println("4. logout as admin");
            int adminOption = -1;
            try {
                System.out.print("Enter option:");
                adminOption = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Enter valid number format.");
            }

            switch (adminOption) {
                case 1:
                    System.out.println("All users are listed below:");
                    List<User> users = UserController.getAllUsers();
                    for (User user : users) {
                        System.out.println(user.getUserId() + " - " + user.getUsername());
                    }
                    System.out.println(0 + " - Don't remove any account");
                    System.out.println("Enter a id to delete: ");
                    int userIdToDelete = -1;
                    try {
                        userIdToDelete = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Enter option in valid number format.");
                    }
                    try {
                        boolean isAccountRemoved = AdminController.removeAccountController(UserController.getUserByIdController(userIdToDelete));
                        if (isAccountRemoved)System.out.println("Account removed");
                    }catch (NullPointerException e){
                        System.out.println("Null in there. Enter only shown user ids");
                    }
                    break;
                case 2:
                    List<Post> allPosts = PostController.getAllFeed();
                    System.out.println("All posts are displayed here:");
                    for(Post post:allPosts){
                        System.out.println(post);
                    }
                    System.out.println(0 + " - Don't remove any post");
                    int postIdToBeDeleted = -1;
                    try {
                        postIdToBeDeleted = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Enter option in valid number format.");
                    }
                    try {
                        boolean isPostRemoved = AdminController.removePostController(PostController.getPostByIdController(postIdToBeDeleted));
                        if(isPostRemoved) System.out.println("Post removed");
                    }catch (NullPointerException e){
                        System.out.println("Null in there. Enter only shown post ids");
                    }
                    break;
                case 3:
                    List<Comment> allComments = CommentController.getAllCommentsController();
                    System.out.println("All comments are displayed here:");
                    for(Comment comment:allComments){
                        System.out.println(comment);
                    }
                    System.out.println(0 + " - Don't remove any post");
                    int commentIdToBeDeleted = -1;
                    try {
                        commentIdToBeDeleted = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Enter option in valid number format.");
                    }
                    try {
                        boolean isCommentRemoved = AdminController.removeCommentController(CommentController.getCommentByIdController(commentIdToBeDeleted));
                        if(isCommentRemoved) System.out.println("Comment successfully removed.");
                    }catch (NullPointerException e){
                        System.out.println("Null in there. Enter only shown comment ids");
                    }
                    break;
                case 4:
                    loggedInAdmin.setLoggedIn(false);
                    return;
                default:
                    System.out.println("Invalid option");
            }
        }
    }
}
