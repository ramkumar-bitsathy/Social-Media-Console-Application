package org.example.dao.interfaces;


import java.util.List;

public interface FollowDaoInterface {
    boolean follow(int followerId, int followingId);
    boolean unfollow(int followerId, int followingId);
    boolean isFollowing(int followerid, int userid);
    List<Integer> getFollowers(int userId);
}