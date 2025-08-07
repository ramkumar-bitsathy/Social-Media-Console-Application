package org.example.service.interfaces;

import org.example.model.Category;
import org.example.model.Post;
import org.example.model.User;

import java.util.LinkedList;
import java.util.List;

public interface PostServiceInterface {
    boolean createPost(Post post);
    List<Post> getPostList(User user);
    LinkedList<Post> getAllFeeds();
    LinkedList<Post> getFollowingFeeds(User user);
    LinkedList<Post> getFeedByCategoryService(Category category);
    boolean deletePostService(int postIdToBeDeleted,User loggedInUser);

    Post getPostByIdService(int postIdToBeDeleted);

    boolean editPostService(Post post,User loggedInUser);
}
