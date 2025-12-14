package com.hub.dao;

import com.hub.pojo.TrainerProfile;

public interface TrainerDao {
    TrainerProfile findById(Long trainerId);
    void create(TrainerProfile profile);
    void update(TrainerProfile profile);
}
