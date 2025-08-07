package org.example.dao;

import org.example.dao.interfaces.CommentDaoInterface;
import org.example.model.Comment;
import org.example.utils.AppLogger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class CommentDaoImplementation implements CommentDaoInterface {

    private final Connection connection = AbstractDao.getConnection();
    Logger logger = AppLogger.getLogger();


    /**
     * adds comment
     * @param comment
     * @return
     */
    @Override
    public boolean addComment(Comment comment) {
        String sql = "INSERT INTO comments (userid, postid, content) VALUES (?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, comment.getUserId());
            ps.setInt(2, comment.getPostId());
            ps.setString(3, comment.getContent());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            logger.severe(e+"");
            System.out.println("Transaction failed due to some reasons. Try again.");
        }
        return false;
    }

    /**
     * gets comments by given postid
     * @param postId
     * @return
     */
    @Override
    public List<Comment> getCommentsByPostId(int postId) {
        String sql = "SELECT * FROM comments WHERE postid = ? ORDER BY createdat ASC";
        List<Comment> comments = new ArrayList<>();
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, postId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Comment comment = new Comment(
                        rs.getInt("commentid"),
                        rs.getInt("userid"),
                        rs.getInt("postid"),
                        rs.getString("content"),
                        rs.getTimestamp("createdat").toLocalDateTime()
                );
                comments.add(comment);
            }
        } catch (Exception e) {
            logger.severe(e+"");
            System.out.println("Transaction failed due to some reasons. Try again.");
        }
        return comments;
    }

    /**
     * deletes comment by given comment id and user id
     * @param commentId
     * @param userId
     * @return
     */
    @Override
    public boolean deleteComment(int commentId, int userId) {
        String sql = "DELETE FROM comments WHERE commentid = ? AND userid = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, commentId);
            ps.setInt(2, userId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            logger.severe(e+"");
            System.out.println("Transaction failed due to some reasons. Try again.");
        }
        return false;
    }

    /**
     * gets all comments
     * @return
     */
    @Override
    public List<Comment> getAllComments() {
        String sql = "SELECT * FROM comments";
        List<Comment> comments = new ArrayList<>();
        try(PreparedStatement ps = connection.prepareStatement(sql)){
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                Comment comment = new Comment(
                        rs.getInt("commentid"),
                        rs.getInt("userid"),
                        rs.getInt("postid"),
                        rs.getString("content"),
                        rs.getTimestamp("createdat").toLocalDateTime()
                );
                comments.add(comment);
            }

        }catch (Exception e){
            logger.severe(e+"");
            System.out.println("Transaction failed due to some reasons. Try again.");
        }
        return comments;
    }

    /**
     * gets comment by given comment id
     * @param commentId
     * @return
     */
    @Override
    public Comment getCommentById(int commentId) {
        Comment comment = null;
        String sql = "Select * from comments where commentid = ?";
        try(PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1,commentId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                comment = new Comment(rs.getInt("commentid"),
                        rs.getInt("userid"),
                        rs.getInt("postid"),
                        rs.getString("content"),
                        rs.getTimestamp("createdat").toLocalDateTime()
                );
                return comment;
            }
        }catch (Exception e){
            logger.severe(e+"");
            System.out.println("Transaction failed due to some reasons. Try again.");
        }
        return comment;
    }

    /**
     * count number of
     * @param postId - post id
     * @return - number of comment for given post id
     */
    public int commentCount(int postId){
        String sql = "SELECT COUNT(*) FROM comments WHERE postid = ?";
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
}
