package org.example.dao;

import org.example.dao.interfaces.ProfileDaoInterface;
import org.example.model.Profile;
import org.example.utils.AppLogger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.logging.Logger;

public class ProfileDaoImplementation implements ProfileDaoInterface {

    private final Connection connection = AbstractDao.getConnection();
    Logger logger = AppLogger.getLogger();

    /**
     * gets user by given id
     * @param userId
     * @return
     */
    @Override
    public Profile getByUserId(int userId) {
        String sql = "SELECT * FROM profiles WHERE profileid = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Profile(
                        rs.getInt("profileid"),
                        rs.getString("profilename"),
                        rs.getString("bio"),
                        rs.getString("location"),
                        rs.getString("website"),
                        rs.getString("phone"),
                        rs.getString("email")
                );
            }
        } catch (Exception e) {
            logger.severe(e+"");
            System.out.println("Transaction failed due to some reasons. Try again.");
        }
        return null;
    }

    /**
     * inserts profile into db
     * @param profile
     * @return
     */
    @Override
    public boolean insert(Profile profile) {
        String sql = "INSERT INTO profiles (profileid, bio, location, website,phone,email,profilename) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, profile.getProfileId());
            ps.setString(2, profile.getBio());
            ps.setString(3, profile.getLocation());
            ps.setString(4, profile.getWebsite());
            ps.setString(5, profile.getPhone());
            ps.setString(6, profile.getEmail());
            ps.setString(7,profile.getProfileName());

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            logger.severe(e+"");
            System.out.println("Transaction failed due to some reasons. Try again.");
        }
        return false;
    }

    /**
     * updates the profile
     * @param profile
     * @return
     */
    @Override
    public boolean update(Profile profile) {
        String sql = "UPDATE profiles SET bio = ?, location = ?, website = ?, phone = ?, email = ?, profilename = ? WHERE profileid = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, profile.getBio());
            ps.setString(2, profile.getLocation());
            ps.setString(3, profile.getWebsite());
            ps.setString(4,profile.getPhone());
            ps.setString(5,profile.getEmail());
            ps.setString(6,profile.getProfileName());
            ps.setInt(7, profile.getProfileId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            logger.severe(e+"");
            System.out.println("Transaction failed due to some reasons. Try again.");
        }
        return false;
    }

    /**
     * deletes the prfile from db
     * @param userId
     * @return
     */
    @Override
    public boolean delete(int userId) {
        String sql = "DELETE FROM profiles WHERE profileid = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, userId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            logger.severe(e+"");
            System.out.println("Transaction failed due to some reasons. Try again.");
        }
        return false;
    }
}
