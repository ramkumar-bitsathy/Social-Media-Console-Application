package org.example.view;

import org.example.model.User;
import org.example.utils.ScannerSingleton;

import java.util.Scanner;

public class HomeView {

    Scanner scanner = ScannerSingleton.getInstance();

    /**
     * Home menu view
     * @param loggedInUser
     */
    public User showHomeMenu(User loggedInUser) {
        while (loggedInUser.getLoggedIn()) {
            System.out.println("------------------------------------");
            System.out.println("Home - Logged in as " + loggedInUser.getUsername());
            System.out.println("------------------------------------");
            System.out.println("1. My Profile");
            System.out.println("2. Settings");
            System.out.println("3. Post");
            System.out.println("4. Feed Scroll");
            System.out.println("5. Search Users");
            System.out.println("9. Logout");
            System.out.println("------------------------------------");
            System.out.print("Choose option: ");
            int choice =-1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            }catch (NumberFormatException e){
                System.out.println("Enter the option in correct number format.");
            }
            switch (choice) {
                case 1:
                    new ProfileView().showProfileMenu(loggedInUser);
                    break;
                case 2:
                    new SettingsView().showSettingsMenu(loggedInUser);
                    break;
                case 3:
                    new CreatePostView().showCreatePostMenu(loggedInUser);
                    break;
                case 4:
                    new FeedView().showFeedMenu(loggedInUser);
                    break;
                case 5:
                    new SearchView().showSearchMenu(loggedInUser);
                    break;
                case 9:
                    loggedInUser = null;
                    System.out.println("Logged out.");
                    return null;
                default:
                    System.out.println("Invalid option.");
            }
        }
        return null;
    }
}
