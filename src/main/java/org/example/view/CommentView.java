package org.example.view;

import org.example.controller.CommentController;
import org.example.controller.UserController;
import org.example.model.Comment;
import org.example.model.Post;
import org.example.model.User;
import org.example.utils.ScannerSingleton;

import java.util.List;
import java.util.Scanner;

public class CommentView {
    static Scanner scanner = ScannerSingleton.getInstance();

    /**
     * Shows comment view
     * @param loggedInUser
     * @param currentPost
     */
    public static void showCommentMenu(User loggedInUser, Post currentPost){
        System.out.println("--------------------------------------------------");
        System.out.println("Comment options.");
        System.out.println("1. Add comment");
        System.out.println("2. View comments");
        System.out.println("3. Delete your comments.");
        System.out.println("4. Exit comment options.");
        System.out.println("--------------------------------------------------");
        System.out.print("Enter here:");
        int commentOption = -1;
        try {
            commentOption = Integer.parseInt(scanner.nextLine());
        }catch (NumberFormatException e){
            System.out.println("Enter the option in correct number format.");
        }
        if(commentOption == 1){
            System.out.println("----------------------------------");
            System.out.print("Enter your comment:");
            String comment = scanner.nextLine();
            System.out.println("----------------------------------");
            boolean isCommented = CommentController.addComment(loggedInUser,currentPost,comment);
            if (isCommented) System.out.println("Commented added to the post: "+comment);
            else System.out.println("Comment not added. Something went wrong!");
            // Just waits for user to view and enter
            System.out.print("\nPress Enter to go back to comment.");
            while(scanner.nextLine()!=null){
                break;
            }
        }
        else if(commentOption == 2){
            List<Comment> commentsList = CommentController.getCommentsController(loggedInUser,currentPost);
            int commentSerial = 1;
            System.out.println("--------------------------------------------------");
            System.out.println("ALL COMMENTS");
            System.out.println("--------------------------------------------------");
            for(Comment comment: commentsList){
                System.out.println("Comment by:"+ UserController.getUsernameById(comment.getUserId()));
                System.out.println("Comment "+(commentSerial++)+":"+comment.getContent());
                System.out.println();
            }
            // Just waits for user to view and enter
            System.out.print("\nPress Enter to go back to Feed.");
            while(scanner.nextLine()!=null){
                break;
            }
        }
        else if(commentOption == 3){
            List<Comment> commentsList = CommentController.getMyCommentsController(loggedInUser,currentPost);
            System.out.println("Your comments:");
            int commentSerial = 1;
            System.out.println("--------------------------------------------------");
            for(Comment comment: commentsList){
                System.out.println("Comment "+(commentSerial++)+":"+comment.getContent());
            }
            if (commentsList.isEmpty()){
                System.out.println("You have no comments in this post.");

            }
            else {
                System.out.println("--------------------------------------------------");
                System.out.print("Enter comment number to delete:");
                int optionToDelete = -1;
                try {
                    optionToDelete = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Enter the option in correct number format.");
                }
                if (optionToDelete > 0 && optionToDelete <= commentsList.size()) {
                    Comment comment = commentsList.get(optionToDelete - 1);
                    System.out.println(comment);
                    boolean isDeleted = CommentController.deleteComment(comment);
                    if (isDeleted) System.out.println("Comment deleted.");
                    else System.out.println("1. Not deleted.");
                } else {
                    System.out.println("Enter valid comment number next time when deleting.");
                }

            }
            // Just waits for user to view and enter
            System.out.print("\nPress Enter to go back to feed");
            while (scanner.nextLine() != null) {
                break;
            }

        }
        else{
            System.out.println("Exiting comment options");
            try{
                Thread.sleep(500);
            }catch (InterruptedException e){

            }
        }
    }
}
