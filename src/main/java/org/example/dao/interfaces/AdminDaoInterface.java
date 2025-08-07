package org.example.dao.interfaces;

import org.example.model.Admin;

import java.util.List;

public interface AdminDaoInterface {
    Admin getByUsername(String username);
    boolean insert(Admin admin);
    boolean containsUser(String username);
}
