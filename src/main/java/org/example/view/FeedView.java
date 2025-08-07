package org.example.view;

import org.example.controller.*;
import org.example.model.Category;
import org.example.model.Post;
import org.example.model.User;
import org.example.utils.ScannerSingleton;

import java.util.*;

public class FeedView {
    Scanner scanner = ScannerSingleton.getInstance();

    /**
     * Feed view
     * @param loggedInUser
     */
    public void showFeedMenu(User loggedInUser) {
        while (true) {
            System.out.println("---------------------------------------");
            System.out.println("Feed Page");
            System.out.println("---------------------------------------");
            System.out.println("1. All Feed.");
            System.out.println("2. For you.");
            System.out.println("0. Back to Home.");
            System.out.println("---------------------------------------");
            System.out.print("Enter here: ");
            int feedOption = -1;
            try {
                feedOption = Integer.parseInt(scanner.nextLine());
            }catch (NumberFormatException e){
                System.out.println("Enter the option in correct number format.");
            }

            switch (feedOption) {
                case 1:
                    LinkedList<Post> allFeed = PostController.getAllFeed();
                    showFeedScroll(allFeed,loggedInUser);
                    break;
                case 2:
                    showForYouFeed(loggedInUser);
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    public void showFeedScroll(LinkedList<Post> allFeed,User loggedInUser) {
        ListIterator<Post> iterator  = allFeed.listIterator();
        Post currentPost = null;

        while(iterator.hasNext()){
            boolean rightFlag = true;
            currentPost = iterator.next();
            while(true) {
                System.out.println("--------------------------------------------------------");
                System.out.println("Post id:" + currentPost.getPostId() + "                  " + "postCategory:" + CategoryController.getCategoryName(currentPost.getCategoryId()));
                User currentUser = UserController.getUserByIdController(currentPost.getUserId());
                System.out.println("Posted By: "+ProfileController.getProfileOfUserController(currentUser).getProfileName());
                System.out.println("Content:\n" + currentPost.getContent());
                System.out.println("--------------------------------------------------------");
                System.out.println("Like count:" + LikeController.getLikeCount(currentPost) + "     " + "Comments: " + CommentController.getCommentCount(currentPost));
                System.out.println("--------------------------------------------------------");
                if (LikeController.isUserLiked(loggedInUser,currentPost))
                    System.out.println("1.UnLike |  2.Comment |  3.Next | 4. Previous | 5.Back   |");
                else
                    System.out.println("1.Like |  2.Comment |  3.Next | 4. Previous | 5.Back   |");
                System.out.println("--------------------------------------------------------");
                System.out.print("Enter here:");
                int option = -1;
                try {
                    option = Integer.parseInt(scanner.nextLine());
                }catch (NumberFormatException e){
                    System.out.println("Enter the option in correct number format.");
                }
                boolean isFeedEnded = false;

                switch (option) {
                    case 1:
                        System.out.println("Liked!");
                        if(LikeController.isUserLiked(loggedInUser,currentPost)){
                            LikeController.removeLike(loggedInUser,currentPost);
                        }
                        else{
                            LikeController.addLike(loggedInUser, currentPost);
                        }
                        break;
                    case 2:
                        CommentView.showCommentMenu(loggedInUser,currentPost);
                        break;
                    case 3:
                        if (!rightFlag){
                            if (iterator.hasNext()) iterator.next();// handling when moving in opposite direction
                            rightFlag = false;
                        }
                        if (iterator.hasNext()) currentPost = iterator.next();
                        else{
                            System.out.println("--->END OF FEED<---");
                            isFeedEnded = true;
                            break;
                        }
                        System.out.println("Moving to next feed.");
                        break;
                    case 4:
                        if(rightFlag){
                            if(iterator.hasPrevious()) iterator.previous(); // moves one more step previous when changed direction
                            rightFlag = !rightFlag;
                        }
                        if (iterator.hasPrevious()) currentPost = iterator.previous();
                        break;
                    case 5:
                        System.out.println("Going back to Feed Page.");
                        return;
                    default:
                        System.out.println("Invalid option.");
                }
                if(isFeedEnded){
                    return;
                }
            }
        }
    }

    public void showForYouFeed(User loggedInUser){
        while(loggedInUser.getLoggedIn()){
            System.out.println("---------------------------------------");
            System.out.println("1. Get posts of your followers.");
            System.out.println("2. view post by category.");
            System.out.println("0. Back to Post Manager.");
            System.out.println("----------------------------------------");
            int forYouOption = -1;
            try{
                System.out.print("Enter here:");
                forYouOption = Integer.parseInt(scanner.nextLine());
            }catch (NumberFormatException e){
                System.out.println("Exception");
            }

            switch (forYouOption){
                case 1:
                    LinkedList<Post> followingFeed = PostController.getFollowingFeed(loggedInUser);
                    showFeedScroll(followingFeed,loggedInUser);
                    break;
                case 2:
                    List<Category> categories = CategoryController.getAllCategoryController();
                    for(int i = 0;i<categories.size();i++){
                        Category category = categories.get(i);
                        System.out.println(category.getCategoryId()+"."+category.getCategory());
                    }
                    int categoryOption = -1;
                    try{
                        System.out.print("Enter here:");
                        categoryOption = Integer.parseInt(scanner.nextLine());
                    }catch (NumberFormatException e){
                        System.out.println("Enter option in correct number format.");
                    }

                    LinkedList<Post> categoryFeed = PostController.getFeedByCategoryController(categories.get(categoryOption-1));
                    showFeedScroll(categoryFeed,loggedInUser);
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid Input.");

            }
        }
    }


}