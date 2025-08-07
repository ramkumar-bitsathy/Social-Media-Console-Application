package org.example.dao.interfaces;

import org.example.model.User;

import java.util.List;

public interface UserDaoInterface {
    User getById(int id);
    User getByUsername(String username);
    List<User> getAll();
    boolean insert(User user);
    boolean update(User user);
    boolean delete(int id);
    boolean containsUser(String username);
    List<User> getSimilarUsernames(String searchUser);

}