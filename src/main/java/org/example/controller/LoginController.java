package org.example.controller;

import org.example.model.Admin;
import org.example.model.User;

import org.example.service.LoginServiceImplementation;

import org.example.utils.ScannerSingleton;
import org.postgresql.shaded.com.ongres.scram.common.StringPreparation;

import java.util.Scanner;

public class LoginController {

    static Scanner scanner = ScannerSingleton.getInstance();
    static LoginServiceImplementation loginServiceImplementation = new LoginServiceImplementation();

    /**
     * Handles login for User
     * @return - User
     */
    public static User handleLogin(String username, String password) {
        User loggedInUser = null;

        boolean isValidUser = loginServiceImplementation.validateLogin(username,password);
        if (isValidUser){
            loggedInUser = UserController.getUser(username);
            loggedInUser.setLoggedIn(true);
        }
        return loggedInUser;
    }

    /**
     * Handles login for admin
     * @return - Admin
     */
    public static Admin handleAdminLogin(String username,String password) {
        Admin loggedInAdmin = null;

        boolean isValidUser = loginServiceImplementation.validateAdminLogin(username,password);
        if (isValidUser){
            loggedInAdmin = AdminController.getAdmin(username);
            loggedInAdmin.setLoggedIn(true);
        }

        return loggedInAdmin;
    }
}