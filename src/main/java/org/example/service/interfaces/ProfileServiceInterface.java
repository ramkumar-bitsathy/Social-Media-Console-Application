package org.example.service.interfaces;

import org.example.model.Profile;
import org.example.model.User;

public interface ProfileServiceInterface {
    Profile getProfile(User user);
    boolean registerProfile(Profile newProfile);
    boolean updateProfile(Profile profile);
}
