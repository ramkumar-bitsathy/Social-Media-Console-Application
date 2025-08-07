package org.example.view;

import org.example.controller.*;
import org.example.model.Follow;
import org.example.model.Post;
import org.example.model.Profile;
import org.example.model.User;

import org.example.utils.AppLogger;
import org.example.utils.ScannerSingleton;
import org.example.utils.UtilMethods;

import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Scanner;
import java.util.logging.Logger;

public class ProfileView {
    Scanner scanner = ScannerSingleton.getInstance();
    Logger logger = AppLogger.getLogger();

    /**
     * Profile Menu
     * @param loggedInUser
     */
    public void showProfileMenu(User loggedInUser) {
        while(loggedInUser.getLoggedIn()){
            System.out.println("----------------------------------");
            System.out.println("My Profile");
            Profile profile = ProfileController.getProfile(loggedInUser);
            while(profile==null){
                System.out.println("You don't have a profile yet.");
                Profile profileToAdd =  LoginView.getProfileDetails(loggedInUser);
                ProfileController.registerProfile(profileToAdd);
                profile = ProfileController.getProfile(loggedInUser);
                if(profile == null){
                    System.out.println("Few of entered details might be already in use by some one.");
                }
            }

            System.out.println("-------------------------------------------------------------------");
            System.out.println("-Name:"+profile.getProfileName());
            System.out.println("-Bio: "+profile.getBio());
            System.out.println("-Location: "+profile.getLocation());
            System.out.println("-Website: "+profile.getWebsite());
            System.out.println("-Phone: "+profile.getPhone());
            System.out.println("-Email: "+profile.getEmail());
            System.out.println("------------------------------------------------------------------");
            System.out.println("Profile Menu ");
            System.out.println("------------------------------------------------------------------");
            System.out.println("1. Edit Profile | 2. Show followers | 3. Show following. | 0. Back");
            System.out.println("------------------------------------------------------------------");
            System.out.print("Enter here:");
            int option =-1;
            try {
                option = Integer.parseInt(scanner.nextLine());
            }catch (NumberFormatException e){
                logger.severe("Number format exception in getting profile option.");
                System.out.println("Enter the option in correct number format.");
            }

            switch (option){
                case 1:
                    logger.info("Profile updation started.");
                    System.out.println("Enter fields to be updated.Leave empty no update needed.");
                    profile = editProfile(profile);
                    boolean isUpdatedProfile = ProfileController.editProfile(profile);
                    if (isUpdatedProfile){
                        logger.info("Profile updated successfully");
                        System.out.println("Profile successfully updated.");
                    }
                    break;
                case 2:
                    logger.info("Follower count and list requested.");
                    System.out.println("-------------------------------------");
                    int followerCount = FollowController.getFollowerCountService(loggedInUser);
                    System.out.println("Followers count: "+ followerCount);
                    if(followerCount>0){
                        System.out.println("Followers List:");
                        List<String> followerNameList = FollowController.getFollowerListController(loggedInUser);
                        UtilMethods.printListWithSerialNumber(followerNameList);
                        logger.info("Follower count and list is got and displayed");
                    }
                    else{
                        System.out.println(loggedInUser.getUsername()+" has no followers.");
                    }

                    // Just waits for user to view and enter
                    System.out.print("\nPress Enter to go back to profile");
                    while(scanner.nextLine()!=null){
                        break;
                    }
                    break;
                case 3:
                    logger.info("Following count and list requested.");
                    System.out.println("-------------------------------------");
                    int followingCount = FollowController.getFollowingCountService(loggedInUser);
                    System.out.println("Following count: "+ followingCount);
                    if(followingCount>0) {
                        System.out.println("Username of followings:");
                        List<String> followingNameList = FollowController.getFollowingListController(loggedInUser);
                        UtilMethods.printListWithSerialNumber(followingNameList);
                        logger.info("Following count and list is got and displayed");
                    }
                    else{
                        System.out.println(loggedInUser.getUsername()+" is not following anyone.");
                    }
                    // Just waits for user to view and enter
                    System.out.print("\nPress Enter to go back to profile");
                    while(scanner.nextLine()!=null){
                        break;
                    }
                    break;

                case 0:
                    return;
                default:
                    System.out.println("Choose a valid option.");
            }
        }
    }


    public Profile editProfile(Profile profile){
        boolean isChanges = false;

        System.out.println("Enter details to be updated. Leave empty if don't want to update.");
        System.out.print("Display Name:");
        String name = scanner.nextLine();
        if(name.isBlank()){
            name = profile.getProfileName();
        }else isChanges = true;

        System.out.print("Bio: ");
        String bio = scanner.nextLine();
        if(bio.isBlank()){
            bio = profile.getBio();
        }else isChanges = true;

        System.out.print("Location: ");
        String location = scanner.nextLine();
        if(location.isBlank()){
            location = profile.getLocation();
        }else isChanges = true;

        System.out.print("Website: ");
        String website = scanner.nextLine();
        if(website.isBlank()){
            website = profile.getWebsite();
        }else isChanges = true;

        System.out.print("Phone: ");
        String phone = scanner.nextLine();
        if(phone.isBlank()){
            phone = profile.getPhone();
        }else isChanges = true;

        System.out.print("Email: ");
        String email = scanner.nextLine();
        if(email.isBlank()){
            email = profile.getEmail();
        }else isChanges = true;

        if (!isChanges){
            System.out.println("No changes made.Back to My profile.");
            return profile;
        }

        // Setting up bean
        profile.setProfileName(name);
        profile.setBio(bio);
        profile.setLocation(location);
        profile.setWebsite(website);
        profile.setEmail(email);
        profile.setPhone(phone);
        return profile;
    }


    /**
     * Menu for viewing other's profile while searching
     * @param loggedInUser
     * @param profile
     */
    public void showOthersProfile(User loggedInUser,Profile profile){
        while(loggedInUser.getLoggedIn()) {
            System.out.println("-----------------------------------------");
            System.out.println("-Name:" + profile.getProfileName());
            System.out.println("-Bio: " + profile.getBio());
            System.out.println("-Location: " + profile.getLocation());
            System.out.println("-Website: " + profile.getWebsite());
            System.out.println("-Phone: " + profile.getPhone());
            System.out.println("-Email: " + profile.getEmail());
            boolean isFollowing = FollowController.isFollowingController(loggedInUser.getUserId(), profile.getProfileId());

            System.out.println("-----------------------------------------");
            if (isFollowing) System.out.println("1. UnFollow | 2. Followers | 3. Following | 4. Posts | 5. Back to Search |");
            else System.out.println("1. Follow | 2. Followers | 3. Following | 4. Posts | 5. Back to Search |");
            System.out.println("-----------------------------------------");
            System.out.print("Enter here:");
            int profileOption = -1;
            try {
                profileOption = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                logger.severe("Number format exception caught");
                System.out.println("Enter option valid number format.");
            }

            User viewingUser = UserController.getUserByIdController(profile.getProfileId());
            switch (profileOption) {
                case 1:
                    if (!isFollowing) {
                        boolean isFollowed = FollowController.newFollowController(new Follow(loggedInUser.getUserId(), profile.getProfileId()));
                        if (isFollowed) {
                            logger.info(loggedInUser.getUsername()+"Following "+viewingUser.getUsername()+" successful");
                            System.out.println("You are now following " + profile.getProfileName());
                        } else {
                            System.out.println("Follow failed.");
                        }
                        break;
                    } else {
                        boolean isUnFollowed = FollowController.unFollowController(new Follow(loggedInUser.getUserId(), profile.getProfileId()));
                        if(isUnFollowed){
                            logger.info(loggedInUser.getUsername()+" unfollowed "+viewingUser.getUsername());
                            System.out.println("Unfollowed "+profile.getProfileName());
                        }
                    }

                case 2:
                    List<String> followersList = FollowController.getFollowerListController(viewingUser);
                    int followerCount = followersList.size();
                    if (followerCount>0){
                        System.out.println("Followers: "+followerCount);
                        UtilMethods.printListWithSerialNumber(followersList);
                        System.out.println("-----------------------------------------------");
                    }
                    else {
                        System.out.println(viewingUser.getUsername()+" has no followers.");
                    }
                    // Just waits for user to view and enter
                    System.out.print("\nPress Enter to go back to profile");
                    while(scanner.nextLine()!=null){
                        break;
                    }
                    break;
                case 3:
                    List<String> followingList = FollowController.getFollowingListController(viewingUser);
                    int followingCount = followingList.size();
                    if(followingCount>0){
                        System.out.println("Following: "+followingCount);
                        UtilMethods.printListWithSerialNumber(followingList);
                        System.out.println("-----------------------------------------------");
                    }
                    else{
                        System.out.println(viewingUser.getUsername()+" is not following anyone.");
                    }
                    // Just waits for user to view and enter
                    System.out.print("\nPress Enter to go back to profile");
                    while(scanner.nextLine()!=null){
                        break;
                    }
                    break;
                case 4:
                    List<Post> posts = PostController.getPostOfUserController(viewingUser);
                    showFeedScrollForProfile(new LinkedList<>(posts),loggedInUser);
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid input.");
                    break;
            }
        }
    }

    /**
     * Showing scrolling behaviour for the posts
     * @param allFeed
     * @param loggedInUser
     */
    public void showFeedScrollForProfile(LinkedList<Post> allFeed, User loggedInUser) {
        ListIterator<Post> iterator  = allFeed.listIterator();
        Post currentPost = null;
        while(iterator.hasNext()){
            currentPost = iterator.next();
            while(true) {
                System.out.println("--------------------------------------------------------");
                System.out.println("Post id:" + currentPost.getPostId() + "        " + "postCategory" + currentPost.getCategoryId());
                System.out.println("Content:\n" + currentPost.getContent());
                System.out.println("--------------------------------------------------------");
                System.out.println("Like count:" + LikeController.getLikeCount(currentPost) + "     " + "Comments: " + CommentController.getCommentCount(currentPost));
                System.out.println("--------------------------------------------------------");
                if (LikeController.isUserLiked(loggedInUser,currentPost))
                    System.out.println("1.UnLike |  2.Comment |  3.Next | 4. Previous | 5.Back to Profile  ");
                else
                    System.out.println("1.Like |  2.Comment |  3.Next | 4. Previous | 5.Back to Profile.  ");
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
                        if (iterator.hasNext()) currentPost = iterator.next();
                        else{
                            System.out.println("--->END OF FEED<---");
                            isFeedEnded = true;
                            break;
                        }
                        System.out.println("Moving to next feed.");
                        break;
                    case 4:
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
}