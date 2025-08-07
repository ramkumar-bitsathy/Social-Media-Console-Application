package org.example.service.interfaces;

import org.example.model.Follow;
import org.example.model.User;

import java.util.List;
import java.util.Set;

public interface FollowServiceInterface {
    int getFollowerCountService(User user);
    List<String> getFollowerListService(User user);
    Set<Integer> getFollowingIdSet(User user);
    int getFollowingCountService(User user);
    List<String> getFollowingListService(User user);
    boolean newFollowService(Follow follow);
    boolean isFollowingService(int userId, int followingId);
    boolean unFollowService(Follow follow);
}
