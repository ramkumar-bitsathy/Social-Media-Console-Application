package org.example.view;

import org.example.controller.CategoryController;
import org.example.controller.PostController;
import org.example.model.Category;
import org.example.model.Post;
import org.example.model.User;
import org.example.utils.ScannerSingleton;
import org.example.utils.UtilMethods;

import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class CreatePostView {
    static Scanner scanner = ScannerSingleton.getInstance();

    /**
     * Post creation view
     * @param loggedInUser
     */
    public void showCreatePostMenu(User loggedInUser){
        List<Post> myAllPosts = null;
        while(loggedInUser.getLoggedIn()){
            System.out.println("----------------------------------");
            System.out.println("POST Manager");
            System.out.println("----------------------------------");
            System.out.println("1. My posts.");
            System.out.println("2. Create post.");
            System.out.println("3. Delete a post.");
            System.out.println("4. Edit a post.");
            System.out.println("0. Back to Home.");
            System.out.println("-----------------------------------");
            System.out.print("Enter option:");
            int option = -1;
            try {
                option = Integer.parseInt(scanner.nextLine());
            }catch (NumberFormatException e){
                System.out.println("Enter the option in correct number format.");
            }
            switch (option){
                // My posts
                case 1:
                    System.out.println("----------------------------------");
                    System.out.println("My posts");
                    System.out.println("----------------------------------");
                    List<Post> myPosts = PostController.getPostOfUserController(loggedInUser);
                    new FeedView().showFeedScroll(new LinkedList<>(myPosts),loggedInUser);
                    break;
                // Create post
                case 2:
                    System.out.println("------------------------------------------");
                    System.out.println("Post Creation");
                    System.out.println("------------------------------------------");
                    System.out.println("Write the content below:");
                    String content = scanner.nextLine();
                    System.out.println("Choose a Category:");
                    List<Category> categories = CategoryController.getAllCategoryController();
                    for(int i = 0;i<categories.size();i++){
                        Category category = categories.get(i);
                        System.out.println(category.getCategoryId()+"."+category.getCategory());
                    }

                    int categoryId = -1;
                    try{
                        System.out.print("Enter a category id:");
                        categoryId = Integer.parseInt(scanner.nextLine());
                    }catch (NumberFormatException e){
                        System.out.println("Enter option in correct number format.");
                    }
                    if(categoryId<1 || categoryId>categories.size()){
                        System.out.println("Category id Invalid. Consider as 1 (general).");
                        categoryId = 1;
                    }
                    boolean isCreated = PostController.createPost(loggedInUser,content,categoryId);
                    if(isCreated){
                        System.out.println("Post successfully created.");
                    }else{
                        System.out.println("Post Creation failed. Try again.");
                    }
                    break;

                // Delete posts
                case 3:
                    myAllPosts = PostController.getPostOfUserController(loggedInUser);
                    System.out.println("Your posts:");
                    UtilMethods.printPostList(myAllPosts);
                    System.out.print("Enter a post id to delete:");
                    int postIdToDelete = -1;
                    try{
                        postIdToDelete = Integer.parseInt(scanner.nextLine());
                    }catch (NumberFormatException e){
                        System.out.println("Enter a valid number format.");
                    }

                    if(postIdToDelete>0){
                        boolean isDeleted = PostController.deletePostController(postIdToDelete,loggedInUser);
                        if (isDeleted){
                            System.out.println("Deleted post:"+postIdToDelete);
                        }
                        else{
                            System.out.println("Deletion could not be done.\n You don't have any post with id:"+postIdToDelete);
                        }
                    }
                    break;
                // Edit posts
                case 4:
                    myAllPosts = PostController.getPostOfUserController(loggedInUser);
                    System.out.println("Your posts:");
                    UtilMethods.printPostList(myAllPosts);
                    System.out.print("Enter a post id to edit:");
                    int postIdToEdit = -1;
                    try{
                        postIdToEdit = Integer.parseInt(scanner.nextLine());
                    }catch (NumberFormatException e){
                        System.out.println("Enter a valid number format.");
                        continue;
                    }

                    System.out.print("Enter edited post content:");
                    String editedPostContent = scanner.nextLine();
                    if(postIdToEdit>0){
                        boolean isEdited = PostController.editPostController(postIdToEdit,editedPostContent,loggedInUser);
                        if (isEdited){
                            System.out.println("Edit successful for post id:"+postIdToEdit);
                        }
                        else {
                            System.out.println("Edit couldn't be done.You don't have any post with id:"+postIdToEdit);
                        }
                    }
                    break;
                // Going back
                case 0:
                    return;
                default:
                    System.out.println("Invalid option.");
                    break;
            }
        }
    }
}