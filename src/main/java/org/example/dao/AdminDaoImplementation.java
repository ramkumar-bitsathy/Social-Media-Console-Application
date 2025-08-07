package org.example.dao;


import org.example.dao.interfaces.AdminDaoInterface;
import org.example.model.Admin;
import org.example.utils.AppLogger;

import java.sql.*;
import java.util.logging.Logger;

public class AdminDaoImplementation implements AdminDaoInterface {

    Logger logger = AppLogger.getLogger();
    private final Connection connection = AbstractDao.getConnection();

    /**
     * Gets Admin by Username
     * @param username - given username
     * @return - Admin
     */
    @Override
    public Admin getByUsername(String username) {
        try (PreparedStatement ps = connection.prepareStatement("SELECT * FROM admins WHERE admin_username = ?")) {
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            if (rs.next())
                return new Admin(rs.getInt("admin_id"), rs.getString("admin_username"), rs.getString("admin_password"));
        } catch (Exception e) {
            logger.severe(e+"");
            System.out.println("Transaction failed due to some reasons. Try again.");
        }
        return null;
    }

    /**
     * inserts admin to admins table
     * @param admin - given admin
     * @return - boolean
     */
    @Override
    public boolean insert(Admin admin) {
        try (PreparedStatement ps = connection.prepareStatement("INSERT INTO admins (admin_username, admin_password) VALUES (?, ?)")) {
            ps.setString(1, admin.getAdminUsername());
            ps.setString(2, admin.getAdminPassword());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            logger.severe(e+"");
            System.out.println("Transaction failed due to some reasons. Try again."+e);
        }
        return false;
    }

    /**
     * checks whether given Username admin is present in db or not
     * @param username - given username
     * @return - boolean
     */
    @Override
    public boolean containsUser(String username){
        try (PreparedStatement ps = connection.prepareStatement("SELECT * FROM admins WHERE admin_username = ?")) {
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) {
            logger.severe(e+"");
            System.out.println("Transaction failed due to some reasons. Try again.");
        }
        return false;
    }
}
