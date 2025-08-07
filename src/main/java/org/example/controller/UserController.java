package org.example.controller;

import org.example.model.User;
import org.example.service.UserServiceImplementation;

import java.util.List;

public class UserController {
    static UserServiceImplementation userServiceImplementation = new UserServiceImplementation();

    public static User getUserByName(String username) {
        return userServiceImplementation.getUser(username);
    }

    public static boolean doesUserExist(String username) {
        return userServiceImplementation.doesUserExist(username);
    }

    public static boolean registerUser(User user) {
        return userServiceImplementation.registerUser(user);
    }

    public static String getUsernameById(int userId) {
        return userServiceImplementation.getUserById(userId);
    }

    public static boolean deleteUserController(User user) {
        return userServiceImplementation.deleteUserService(user);
    }

    public static User getUserByIdController(int id){
        return userServiceImplementation.getUserByIdService(id);
    }

    public static List<User> searchUsernameController(String searchUser){
        return userServiceImplementation.getSimilarUsersService(searchUser);
    }

    public static User getUser(String username) {
        return userServiceImplementation.getUser(username);
    }

    public static String getUserById(int userId) {
        return userServiceImplementation.getUserById(userId);
    }

    public static List<User> getAllUsers() {
        return userServiceImplementation.getAllUserService();
    }

    public static boolean updateUsername(User loggedInUser,String newUsername) {
        User updatedUser = new User();
        System.out.println(newUsername);
        updatedUser.setUsername(newUsername);
        updatedUser.setPassword(loggedInUser.getPassword());
        updatedUser.setId(loggedInUser.getUserId());
        return userServiceImplementation.updateUsername(updatedUser);
    }
}
