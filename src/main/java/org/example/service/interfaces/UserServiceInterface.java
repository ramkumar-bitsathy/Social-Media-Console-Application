package org.example.service.interfaces;

import org.example.model.User;

import java.util.List;

public interface UserServiceInterface {

      User getUserByIdService(int id);
      boolean deleteUserService(User user);
      String getUserById(int userId);
      boolean registerUser(User user);
      User getUser(String username);
      boolean doesUserExist(String username);
      boolean updateUsername(User loggedInUser);
      List<User> getSimilarUsersService(String searchUser);
      List<User> getAllUserService();
}
