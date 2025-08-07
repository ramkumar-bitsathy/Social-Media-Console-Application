package org.example.dao;

import org.example.dao.interfaces.PostDaoInterface;
import org.example.model.Post;
import org.example.utils.AppLogger;

import java.sql.*;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Logger;

public class PostDaoImplementation implements PostDaoInterface {

    private final Connection connection = AbstractDao.getConnection();
    Logger logger = AppLogger.getLogger();

    /**
     * Created post
     * @param post
     * @return
     */
    @Override
    public boolean createPost(Post post) {
        String sql = "INSERT INTO posts (userid, content, createdat, categoryid) VALUES (?, ?, NOW(),?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, post.getUserId());
            ps.setString(2, post.getContent());
            ps.setInt(3, post.getCategoryId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            logger.severe(e+"");
            System.out.println("Transaction failed due to some reasons. Try again.");
        }
        return false;
    }

    /**
     * gets list of  post by given user id
     * @param userId
     * @return
     */
    @Override
    public List<Post> getPostsByUserId(int userId) {
        List<Post> posts = new ArrayList<>();
        String sql = "SELECT * FROM posts WHERE userid = ? ORDER BY createdat DESC";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                posts.add(extractPost(rs));
            }
        } catch (Exception e) {
            logger.severe(e+"");
            System.out.println("Transaction failed due to some reasons. Try again.");
        }
        return posts;
    }

    // gets list of post by random
    @Override
    public List<Post> getRandomFeed(int limit) {
        List<Post> feed = new ArrayList<>();
        String sql = "SELECT * FROM posts ORDER BY RANDOM() LIMIT ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, limit);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                feed.add(extractPost(rs));
            }
        } catch (Exception e) {
            logger.severe(e+"");
            System.out.println("Transaction failed due to some reasons. Try again.");
        }
        return feed;
    }

    /**
     * makes bean of resultset
     * @param rs
     * @return
     * @throws SQLException
     */
    private Post extractPost(ResultSet rs) throws SQLException {
        Post post = new Post();
        post.setPostId(rs.getInt("postid"));
        post.setUserId(rs.getInt("userid"));
        post.setContent(rs.getString("content"));
        post.setCreatedAt(rs.getTimestamp("createdat").toLocalDateTime());
        post.setCategoryId(rs.getInt("categoryid"));
        return post;
    }

    /**
     * Deletes given post with id
     * @param id
     * @return
     */
    @Override
    public boolean deletePost(int id) {
        try (PreparedStatement ps = connection.prepareStatement("DELETE FROM posts WHERE postid = ?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            logger.severe(e+"");
            System.out.println("Transaction failed(unable to delete) due to some reasons. Try again."+e);
        }
        return false;
    }

    /**
     * Gets all posts in social media
     * @return
     */
    @Override
    public LinkedList<Post> getAllPosts(){
        LinkedList<Post> allPosts = new LinkedList<>();
        String sql = "SELECT * FROM posts ORDER BY createdat DESC";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {

                allPosts.add(extractPost(rs));
            }
        } catch (Exception e) {
            logger.severe(e+"");
            System.out.println("Transaction failed due to some reasons. Try again."+e);
        }
        return allPosts;
    }

    /**
     * Gets post by given id
     * @param postIdToBeDeleted
     * @return
     */
    @Override
    public Post getPostById(int postIdToBeDeleted) {
        String sql = "SELECT * FROM posts where postid = ?";
        Post post = null;
        try (PreparedStatement ps = connection.prepareStatement(sql)){
            ps.setInt(1,postIdToBeDeleted);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                post = extractPost(rs);
            }
        }catch (Exception e){
            logger.severe(e+"");
            System.out.println("Transaction failed.");
        }
        return post;
    }

    @Override
    public boolean updatePost(Post post) {
        String sql = "UPDATE posts set content = ? where postid = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)){
            ps.setString(1,post.getContent());
            ps.setInt(2,post.getPostId());

            return ps.executeUpdate()>0;
        }catch (Exception e){
            logger.severe(e+"");
            System.out.println("Transaction failed.");
        }
        return false;
    }
}