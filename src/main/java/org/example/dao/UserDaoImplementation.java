package org.example.dao;


import org.example.dao.interfaces.UserDaoInterface;
import org.example.model.User;
import org.example.utils.AppLogger;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class UserDaoImplementation implements UserDaoInterface {

    private Connection connection = AbstractDao.getConnection();
    Logger logger = AppLogger.getLogger();

    /**
     * Gets user by id
     * @param id
     * @return
     */
    @Override
    public User getById(int id) {
        try (PreparedStatement ps = connection.prepareStatement("SELECT * FROM users WHERE userid = ?")) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next())
                return new User(rs.getInt("userid"), rs.getString("username"), rs.getString("password"));
        } catch (Exception e) {
            logger.severe(e+"");
            System.out.println("Transaction failed due to some reasons. Try again.");
        }
        return null;
    }

    /**
     * gets user by give username
     * @param username
     * @return
     */
    @Override
    public User getByUsername(String username) {
        try (PreparedStatement ps = connection.prepareStatement("SELECT * FROM users WHERE username = ?")) {
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            if (rs.next())
                return new User(rs.getInt("userid"), rs.getString("username"), rs.getString("password"));
        } catch (Exception e) {
            logger.severe(e+"");
            System.out.println("Transaction failed due to some reasons. Try again.");
        }
        return null;
    }

    /**
     * gets all user in database
     * @return
     */
    @Override
    public List<User> getAll() {
        List<User> users = new ArrayList<>();
        try (PreparedStatement ps = connection.prepareStatement("SELECT * FROM users")) {
            ResultSet rs = ps.executeQuery();
            while (rs.next())
                users.add(new User(rs.getInt("userid"), rs.getString("username"), rs.getString("password")));
        } catch (Exception e) {
            logger.severe(e+"");
            System.out.println("Transaction failed due to some reasons. Try again.");
        }
        return users;
    }

    /**
     * Inserts the user in database
     * @param user
     * @return
     */
    @Override
    public boolean insert(User user) {
        try (PreparedStatement ps = connection.prepareStatement("INSERT INTO users (username, password) VALUES (?, ?)")) {
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            logger.severe(e+"");
            System.out.println("Transaction failed due to some reasons. Try again.");
        }
        return false;
    }

    /**
     * updates the user in database
     * @param user
     * @return
     */
    @Override
    public boolean update(User user) {
        try (PreparedStatement ps = connection.prepareStatement("UPDATE users SET username = ? WHERE userid = ?")) {
            ps.setString(1, user.getUsername());
            ps.setInt(2, user.getUserId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            logger.severe(e+"");
            System.out.println("Transaction failed due to some reasons. Try again."+e);
        }
        return false;
    }

    /**
     * deletes the user in database
     * @param id
     * @return
     */
    @Override
    public boolean delete(int id) {
        try (PreparedStatement ps = connection.prepareStatement("DELETE FROM users WHERE userid = ?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("Transaction failed due to some reasons. Try again.");
        }
        return false;
    }

    /**
     * Checks whether the given user is avail in database ot not
     * @param username
     * @return
     */
    @Override
    public boolean containsUser(String username){
        try (PreparedStatement ps = connection.prepareStatement("SELECT * FROM users WHERE username = ?")) {
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) {
            logger.severe(e+"");
            System.out.println("Transaction failed due to some reasons. Try again.");
        }
        return false;
    }

    @Override
    public List<User> getSimilarUsernames(String searchUser) {
        List<User> similarUsers = new ArrayList<>();
        try (PreparedStatement ps = connection.prepareStatement("SELECT * " +
                "FROM users " +
                "WHERE username ILIKE ? " +
                "   OR similarity(username, ?) > 0.4 " +
                "   OR to_tsvector(username) @@ to_tsquery(?) " +
                "ORDER BY similarity(username, ?) DESC;")) {
            ps.setString(1, searchUser);
            ps.setString(2,searchUser);
            ps.setString(3,searchUser);
            ps.setString(4,searchUser);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                similarUsers.add(new User(rs.getInt("userid"), rs.getString("username"), rs.getString("password")));
            }

        }catch (Exception e){
            logger.severe(e+"");
            System.out.println("Transaction failed due to some reasons. Try again.");
        }
        return similarUsers;
    }
}
