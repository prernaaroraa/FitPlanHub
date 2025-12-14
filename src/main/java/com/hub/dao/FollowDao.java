package com.hub.dao;

import java.util.List;

public interface FollowDao {
    void follow(Long userId, Long trainerId);
    void unfollow(Long userId, Long trainerId);
    List<Long> findFollowedTrainerIds(Long userId);
}