package org.example.service;

import org.example.controller.UserController;
import org.example.dao.FollowDaoImplementation;
import org.example.model.Follow;
import org.example.model.User;
import org.example.service.interfaces.FollowServiceInterface;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FollowServiceImplementation implements FollowServiceInterface {
    private static final FollowDaoImplementation followDAO = new FollowDaoImplementation();

    // gets follower count
    public int getFollowerCountService(User user){
        List<Integer> followerIdList = followDAO.getFollowers(user.getUserId());
        return followerIdList.size();
    }

    // gets list of followers
    public List<String> getFollowerListService(User user){
        List<Integer> list = followDAO.getFollowers(user.getUserId());
        List<String> followerNameList = new ArrayList<>();
        for(int userId:list){
            followerNameList.add(UserController.getUserById(userId));
        }
        return followerNameList;
    }

    // gets follower Id set
    public Set<Integer> getFollowingIdSet(User user){
        return new HashSet<>(followDAO.getFollowing(user.getUserId()));
    }


    // gets following count
    public int getFollowingCountService(User user){
        List<Integer> followingIdList = followDAO.getFollowing(user.getUserId());
        return followingIdList.size();
    }

    // gets following list
    public List<String> getFollowingListService(User user){
        List<Integer> list = followDAO.getFollowing(user.getUserId());
        List<String> followingNameList = new ArrayList<>();

        for(int userId:list){
            followingNameList.add(UserController.getUserById(userId));
        }

        return followingNameList;
    }

    // adda new follow
    public boolean newFollowService(Follow follow) {
        return followDAO.follow(follow.getUserId(),follow.getFollowingId());
    }

    // checks follow
    public boolean isFollowingService(int userId, int followingId) {
        return followDAO.isFollowing(userId, followingId);
    }

    // unfollows a follow
    public boolean unFollowService(Follow follow) {
        return followDAO.unfollow(follow.getUserId(),follow.getFollowingId());
    }
}
