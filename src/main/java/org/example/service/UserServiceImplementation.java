package org.example.service;

import org.example.dao.UserDaoImplementation;
import org.example.model.User;
import org.example.service.interfaces.UserServiceInterface;

import java.util.List;

public class UserServiceImplementation implements UserServiceInterface {

    static UserDaoImplementation userDao = new UserDaoImplementation();

    @Override
    public User getUser(String username) {
        User user = null;
        if(userDao.containsUser(username)){
            user = userDao.getByUsername(username);
        }
        return user;
    }

    @Override
    public boolean doesUserExist(String username) {
        return userDao.containsUser(username);
    }

    @Override
    public boolean updateUsername(User loggedInUser) {
        return userDao.update(loggedInUser);
    }

    @Override
    public boolean registerUser(User user) {
        return userDao.insert(user);
    }

    @Override
    public String getUserById(int userId) {
        return userDao.getById(userId).getUsername();
    }

    @Override
    public boolean deleteUserService(User user) {
        return userDao.delete(user.getUserId());
    }

    @Override
    public User getUserByIdService(int id) {
        return userDao.getById(id);
    }

    @Override
    public List<User> getSimilarUsersService(String searchUser){
        return userDao.getSimilarUsernames(searchUser);
    }

    @Override
    public List<User> getAllUserService() {
        return userDao.getAll();
    }
}
