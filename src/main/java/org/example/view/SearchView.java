package org.example.view;

import org.example.controller.ProfileController;
import org.example.controller.UserController;
import org.example.model.Profile;
import org.example.model.User;
import org.example.utils.ScannerSingleton;

import java.util.List;
import java.util.Scanner;

public class SearchView {
    Scanner scanner = ScannerSingleton.getInstance();

    /**
     * Searching menu for different user finding
     * @param loggedInUser
     */
    public void showSearchMenu(User loggedInUser) {
        while(loggedInUser.getLoggedIn()){
            System.out.println("------------------------------------------");
            System.out.println("Search Page");
            System.out.println("------------------------------------------");
            System.out.println("1. Search Users.");
            System.out.println("2. Back to Home Page.");
            int option = -1;
            try {
                option = Integer.parseInt(scanner.nextLine());
            }catch (NumberFormatException e){
                System.out.println("Enter option in correct number format.");
            }
            String searchUser = "";
            switch (option){
                case 1:
                    System.out.print("Get usernames stating/ending/containing: ");
                    searchUser = scanner.nextLine();
                    break;

                case 2:
                    return;
            }


            List<User> similarUsers =  UserController.searchUsernameController(searchUser);
            System.out.println("Similar users found:");
            int serialNumber = 1;
            for(User user:similarUsers){
                System.out.println((serialNumber++)+" "+user.getUsername());
            }
            System.out.println("-----------------------------------------");
            System.out.println("1. View any user from search result.");
            System.out.println("2. Continue search.");
            System.out.println("0. Back to Home.");
            System.out.println("-----------------------------------------");
            System.out.print("Enter here:");
            int searchOption = -1;
            try {
                searchOption = Integer.parseInt(scanner.nextLine());
            }catch (NumberFormatException e){
                System.out.println("Enter option in correct number format.");
            }

            switch (searchOption){
                case 0:
                    return;
                case 1:
                    int userNumber = -1;
                    try {
                        System.out.print("Enter username serial number from search result:");
                        userNumber = Integer.parseInt(scanner.nextLine());
                    }catch (NumberFormatException e){
                        System.out.println("Enter option in correct number format.");
                    }
                    System.out.println("Enter a number from search result:");
                    Profile profile = ProfileController.getProfileOfUserController(similarUsers.get(userNumber-1));
                    new ProfileView().showOthersProfile(loggedInUser,profile);
                    continue;
                case 2:
                    continue;

                default:
                    System.out.println("Invalid option.");
                    return;

            }
        }
    }
}
