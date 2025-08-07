package org.example.dao;

import org.example.dao.interfaces.LikeDaoInterface;
import org.example.utils.AppLogger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.logging.Logger;

public class LikeDaoImplementation implements LikeDaoInterface {

    private final Connection connection = AbstractDao.getConnection();
    Logger logger = AppLogger.getLogger();

    /**
     * Likes the given post
     * @param userId
     * @param postId
     * @return
     */
    @Override
    public boolean likePost(int userId, int postId) {
        String sql = "INSERT INTO likes (userid, postid) VALUES (?, ?) ON CONFLICT DO NOTHING";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, postId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            logger.severe(e+"");
            System.out.println("Transaction failed due to some reasons. Try again.");
        }
        return false;
    }

    /**
     * unlikes the given post
     * @param userId
     * @param postId
     * @return
     */
    @Override
    public boolean unlikePost(int userId, int postId) {
        String sql = "DELETE FROM likes WHERE userid = ? AND postid = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, postId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            logger.severe(e+"");
            System.out.println("Transaction failed due to some reasons. Try again.");
        }
        return false;
    }

    /**
     * gets like count for the given post id
     * @param postId
     * @return
     */
    @Override
    public int getLikeCount(int postId) {
        String sql = "SELECT COUNT(*) FROM likes WHERE postid = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, postId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            logger.severe(e+"");
            System.out.println("Transaction failed due to some reasons. Try again.");
        }
        return 0;
    }

    /**
     * checks where the user liked given post id
     * @param userId
     * @param postId
     * @return
     */
    @Override
    public boolean hasUserLiked(int userId, int postId) {
        String sql = "SELECT 1 FROM likes WHERE userid = ? AND postid = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, postId);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) {
            logger.severe(e+"");
            System.out.println("Transaction failed due to some reasons. Try again.");
        }
        return false;
    }
}
