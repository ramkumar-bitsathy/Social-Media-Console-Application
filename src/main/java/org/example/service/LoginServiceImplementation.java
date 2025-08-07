package org.example.service;

import org.example.dao.AdminDaoImplementation;
import org.example.dao.UserDaoImplementation;
import org.example.model.Admin;
import org.example.model.User;

import org.example.service.interfaces.LoginServiceInterface;
import org.example.utils.PasswordUtil;

public class LoginServiceImplementation implements LoginServiceInterface {

    /**
     * Validates login for the user
     * @param username
     * @param password
     * @return
     */
    public boolean validateLogin(String username, String password) {
        UserDaoImplementation userDAO = new UserDaoImplementation();
        if(userDAO.containsUser(username)){
            User user = userDAO.getByUsername(username);
            if (PasswordUtil.checkPassword(password,user.getPassword()))
                return true;
        }

        return false;
    }

    // validates login for the admin
    public boolean validateAdminLogin(String username, String password) {
        AdminDaoImplementation adminDao = new AdminDaoImplementation();
        if(adminDao.containsUser(username)){
            Admin admin = adminDao.getByUsername(username);
            if (PasswordUtil.checkPassword(password,admin.getAdminPassword()))
                return true;
        }

        return false;
    }

}
