package org.example.view;

import org.example.controller.UserController;
import org.example.model.User;
import org.example.utils.PasswordUtil;
import org.example.utils.ScannerSingleton;
import org.example.utils.UtilMethods;

import java.util.Scanner;

public class SettingsView {
    private Scanner scanner = ScannerSingleton.getInstance();
    public void showSettingsMenu(User loggedInUser) {
        while (loggedInUser.getLoggedIn()) {
            System.out.println("\n⚙️ Settings");
            System.out.println("-------------------------------------");
            System.out.println("1. Delete Account");
            System.out.println("2. Change username");
            System.out.println("0. Back to Home");
            System.out.println("-------------------------------------");
            int input = -1;
            try {
                System.out.print("Enter Here:");
                input = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Enter the option in correct number format.");
            }

            switch (input){
                case 1:
                    boolean isDeleted = UserController.deleteUserController(loggedInUser);
                    if (isDeleted){
                        loggedInUser.setLoggedIn(false);
                        System.out.println("Deleted account successfully.");
                        return;
                    }
                    break;

                case 2:
                    System.out.print("Enter new username:");
                    String newUsername = scanner.nextLine();
                    boolean isExists = UserController.doesUserExist(newUsername);
                    if (!isExists) {
                        String password = UserController.getUser(loggedInUser.getUsername()).getPassword();
                        System.out.print("Enter password for security:");
                        String enteredPassword = scanner.nextLine();
                        if(PasswordUtil.checkPassword(enteredPassword,password)){
                            boolean isUsernameUpdated = UserController.updateUsername(loggedInUser,newUsername);
                            if(isUsernameUpdated) System.out.println("Username updated to "+newUsername);
                            else System.out.println("Username not updated.");
                        }
                        else{
                            System.out.println("Username cannot be changed.");
                        }
                    }
                    else{
                        System.out.println("Username already exits.");
                    }
                    break;

                case 0:
                    return;
                default:
                    System.out.println("Invalid Input.");
                    break;
            }

        }
    }
}
