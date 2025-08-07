package org.example.controller;

import org.example.model.Follow;
import org.example.model.User;
import org.example.service.FollowServiceImplementation;

import java.util.List;
import java.util.Set;

public class FollowController {
    static FollowServiceImplementation followServiceImplementation = new FollowServiceImplementation();


    // adds new Follow
    public static boolean newFollowController(Follow follow){
        return followServiceImplementation.newFollowService(follow);
    }

    // gets list of users that a given user follows
    public static List<String> getFollowingListController(User user){
        return followServiceImplementation.getFollowingListService(user);
    }

    // gets list of users who follows given user
    public static List<String> getFollowerListController(User user){
        return followServiceImplementation.getFollowerListService(user);
    }

    // checks given user follows another given user
    public static boolean isFollowingController(int userId, int followingId) {
        return followServiceImplementation.isFollowingService(userId,followingId);
    }

    // unfollows the given follow
    public static boolean unFollowController(Follow follow) {
        return followServiceImplementation.unFollowService(follow);
    }

    // gets follower counts
    public static int getFollowerCountService(User loggedInUser) {
        return followServiceImplementation.getFollowerCountService(loggedInUser);
    }

    public static int getFollowingCountService(User loggedInUser) {
        return followServiceImplementation.getFollowingCountService(loggedInUser);
    }

    public static Set<Integer> getFollowingIdSet(User user) {
        return followServiceImplementation.getFollowingIdSet(user);
    }

    public static List<String> getFollowerListService(User loggedInUser) {
        return followServiceImplementation.getFollowerListService(loggedInUser);
    }

    public static List<String> getFollowingListService(User loggedInUser) {
        return followServiceImplementation.getFollowingListService(loggedInUser);
    }
}
