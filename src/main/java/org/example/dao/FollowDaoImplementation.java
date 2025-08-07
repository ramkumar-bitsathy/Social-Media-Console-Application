package org.example.dao;

import org.example.dao.interfaces.FollowDaoInterface;
import org.example.utils.AppLogger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class FollowDaoImplementation implements FollowDaoInterface {

    private final Connection connection = AbstractDao.getConnection();
    Logger logger = AppLogger.getLogger();

    /**
     * adds new follow from userid to given followingid
     * @param userId
     * @param followingId
     * @return
     */
    @Override
    public boolean follow(int userId, int followingId) {
        String sql = "INSERT INTO follows (userid, followingid) VALUES (?, ?) ON CONFLICT DO NOTHING";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, followingId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            logger.severe(e+"");
            System.out.println("Transaction failed due to some reasons. Try again.");
        }
        return false;
    }

    /**
     * unfollows given user id and its following
     * @param userId
     * @param followingId
     * @return
     */
    @Override
    public boolean unfollow(int userId, int followingId) {
        String sql = "DELETE FROM follows WHERE followingid = ? AND userid = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, followingId);
            ps.setInt(2, userId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            logger.severe(e+"");
            System.out.println("Transaction failed due to some reasons. Try again.");
        }
        return false;
    }

    /**
     * gets follower list of given userid
     * @param userId
     * @return
     */
    @Override
    public List<Integer> getFollowers(int userId) {
        String sql = "SELECT userid FROM follows WHERE followingid = ?";
        List<Integer> followers = new ArrayList<>();
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                followers.add(rs.getInt("userid"));
            }
        } catch (Exception e) {
            logger.severe(e+"");
            System.out.println("Transaction failed due to some reasons. Try again.");
        }
        return followers;
    }

    /**
     * gets following list of given user id
     * @param userId
     * @return
     */
    public List<Integer> getFollowing(int userId) {
        String sql = "SELECT followingid FROM follows WHERE userid = ?";
        List<Integer> following = new ArrayList<>();
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                following.add(rs.getInt("followingid"));
            }
        } catch (Exception e) {
            logger.severe(e+"");
            System.out.println("Transaction failed due to some reasons. Try again.");
        }
        return following;
    }

    /**
     * checks whether given user follows the another user
     * @param userId
     * @param followingId
     * @return
     */
    @Override
    public boolean isFollowing(int userId, int followingId) {
        String sql = "SELECT 1 FROM follows WHERE followingid = ? AND userid = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, followingId);
            ps.setInt(2, userId);
            ResultSet rs = ps.executeQuery();
            return rs.next(); // returns true if any row exists
        } catch (Exception e) {
            logger.severe(e+"");
            System.out.println("Transaction failed due to some reasons. Try again.");
        }
        return false;
    }
}
