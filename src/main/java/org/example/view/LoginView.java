package org.example.view;

import org.example.controller.LoginController;
import org.example.controller.ProfileController;
import org.example.controller.UserController;
import org.example.model.Admin;
import org.example.model.Profile;
import org.example.model.User;

import org.example.utils.AppLogger;
import org.example.utils.PasswordUtil;
import org.example.utils.ScannerSingleton;
import java.util.Scanner;
import java.util.logging.Logger;

public class LoginView {
    static Scanner scanner = ScannerSingleton.getInstance();
    Logger logger = AppLogger.getLogger();
    protected User loggedInUser;
    protected Admin loggedInAdmin;

    public void start() {
        logger.info("Application started.");
        showWelcomeMenu();
    }

    /**
     * Login view
     */
    public void showWelcomeMenu() {
        while (true) {
            System.out.println("------------------------------------");
            System.out.println("\nWelcome to Social Media 🎉");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("3. Admin login");
            System.out.println("4. Exit");
            System.out.println("------------------------------------");
            System.out.print("Choose option: ");
            int choice =-1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            }catch (NumberFormatException e){
                logger.severe("Number format exception occurred but handled");
                System.out.println("Enter the option in correct number format.");
            }

            switch (choice) {
                case 1:
                    while(loggedInUser==null){
                        logger.info("User chose to login existing user");
                        System.out.println("-----------------------------------");
                        System.out.println("Enter your login credentials");
                        System.out.print("username:");
                        String username = scanner.nextLine();
                        System.out.print("password:");
                        String password = scanner.nextLine();
                        System.out.println("------------------------------------");
                        loggedInUser = LoginController.handleLogin(username, password);
                        if(loggedInUser == null){
                            System.out.println("Invalid Credentials.");
                        }
                    }
                    loggedInUser = new HomeView().showHomeMenu(loggedInUser);
                    break;
                case 2:
                    logger.info("User chose to register as new user");
                    User registeredUser = handleRegistration(scanner);
                    if(registeredUser != null) new HomeView().showHomeMenu(registeredUser);
                    break;
                case 3:
                    logger.fine("Admin wants to log in.");
                    while(loggedInAdmin==null) {
                        System.out.println("-----------------------------------");
                        System.out.println("Enter your login credentials");
                        System.out.print("username:");
                        String username = scanner.nextLine();
                        System.out.print("password:");
                        String password = scanner.nextLine();
                        System.out.println("------------------------------------");
                        loggedInAdmin = LoginController.handleAdminLogin(username, password);
                        if(loggedInAdmin==null){
                            System.out.println("Invalid credentials.");
                        }
                    }
                    new AdminView().showAdminMenu(loggedInAdmin);
                    break;

                case 4:
                    logger.info("Application finishes executing.");
                    System.out.println("Bye!");
                    System.exit(0);
                default:
                    logger.info("Invalid option is entered");
                    System.out.println("Invalid option.");
            }
        }
    }


    // get profile details for registered user
    public static Profile getProfileDetails(User registeredUser){
        System.out.print("Display Name:");
        String name = scanner.nextLine();
        System.out.print("Bio: ");
        String bio = scanner.nextLine();
        System.out.print("Location: ");
        String location = scanner.nextLine();
        System.out.print("Website: ");
        String website = scanner.nextLine();
        System.out.print("Phone: ");
        String phone = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();

        // Create a Profile Bean
        Profile newProfile = new Profile(registeredUser.getUserId(), name, bio, location, website, phone, email);
        return newProfile;
    }




    /**
     * Handles Registration process for the User
     * @param scanner - given scanner for getting input
     * @return - User
     */
    public static User handleRegistration(Scanner scanner) {
        User registeredUser = null;

        while (true) {
            System.out.println("Enter your registration details:");

            System.out.print("Username: ");
            String username = scanner.nextLine();

            // Check if user already exists
            boolean userExists = UserController.doesUserExist(username);
            if (userExists) {
                System.out.println("Username already exists. Please try a different one.");
                continue;
            }

//            Console console = System.console();
//            if (console == null) {
//                System.out.println("No console available. Run in a real terminal.");
//            }

            System.out.print("Set Password: ");
            //String password = new String(console.readPassword());
            String password = scanner.nextLine();
            if(!isValidPassword(password)){
                System.out.println("Enter password with one upper , one lower and numbers - minimum of length 8.");
                continue;
            }
            password = PasswordUtil.hashPassword(password);
            boolean isUserRegistered = UserController.registerUser(new User(-1,username,password));

            if(isUserRegistered) {
                registeredUser = UserController.getUser(username);
                registeredUser.setLoggedIn(true);
                System.out.println("Registration successful!");
                System.out.println("Set up you profile now");

                Profile newProfile = LoginView.getProfileDetails(registeredUser);
                // Save the user using UserService
                boolean isProfileRegistered = ProfileController.registerProfile(newProfile);
                if (isProfileRegistered){
                    System.out.println("Profile is Created😊");
                    System.out.println("You are now logged In");
                    break;
                }
            }
            else{
                System.out.println("Registration failed. Please try again.");
                break;
            }
        }
        return registeredUser;
    }


    public static boolean isValidPassword(String password) {
        String regex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{8,}$";
        return password.matches(regex);
    }
}