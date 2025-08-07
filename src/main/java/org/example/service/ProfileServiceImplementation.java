package org.example.service;

import org.example.dao.ProfileDaoImplementation;
import org.example.model.Profile;
import org.example.model.User;
import org.example.service.interfaces.ProfileServiceInterface;

public class ProfileServiceImplementation implements ProfileServiceInterface {
    private static final ProfileDaoImplementation profileDAO = new ProfileDaoImplementation();


    public Profile getProfile(User user) {
        Profile profile = null;

        if(profileDAO.getByUserId(user.getUserId())!=null){
            profile = profileDAO.getByUserId(user.getUserId());
        }
        return profile;
    }

    public boolean registerProfile(Profile newProfile) {
        return profileDAO.insert(newProfile);
    }

    public boolean updateProfile(Profile profile) {
        return profileDAO.update(profile);
    }
}