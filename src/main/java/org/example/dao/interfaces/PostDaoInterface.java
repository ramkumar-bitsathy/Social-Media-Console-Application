package org.example.dao.interfaces;

import org.example.model.Post;

import java.util.LinkedList;
import java.util.List;

public interface PostDaoInterface {

    List<Post> getPostsByUserId(int userId);
    boolean createPost(Post post);
    List<Post> getRandomFeed(int limit);
    boolean deletePost(int id);
    LinkedList<Post> getAllPosts();
    Post getPostById(int postIdToBeDeleted);
    boolean updatePost(Post post);
}