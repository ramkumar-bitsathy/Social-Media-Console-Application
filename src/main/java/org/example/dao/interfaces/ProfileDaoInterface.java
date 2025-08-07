package org.example.dao.interfaces;

import org.example.model.Profile;

public interface ProfileDaoInterface {
    Profile getByUserId(int userId);
    boolean insert(Profile profile);
    boolean update(Profile profile);
    boolean delete(int userId);
}
