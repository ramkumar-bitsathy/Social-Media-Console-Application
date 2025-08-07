package org.example.controller;

import org.example.model.Profile;

import org.example.model.User;
import org.example.service.ProfileServiceImplementation;

import org.example.utils.ScannerSingleton;

import java.util.Scanner;

public class ProfileController {
    static Scanner scanner = ScannerSingleton.getInstance();
    static ProfileServiceImplementation profileServiceImplementation = new ProfileServiceImplementation();

    /**
     * Edits the profile by changeing the preferences
     * @param profile - given profile
     * @return - edited profile
     */
    public static boolean editProfile(Profile profile) {
        return profileServiceImplementation.updateProfile(profile);
    }

    // gets profile of given user
    public static Profile getProfileOfUserController(User user){
        return profileServiceImplementation.getProfile(user);
    }

    // gets profile of loggedInUser
    public static Profile getProfile(User loggedInUser) {
        return profileServiceImplementation.getProfile(loggedInUser);
    }

    // to register profile to database
    public static boolean registerProfile(Profile newProfile) {
        return profileServiceImplementation.registerProfile(newProfile);
    }

}