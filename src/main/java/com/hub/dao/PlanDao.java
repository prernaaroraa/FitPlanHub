package com.hub.dao;

import com.hub.pojo.Plan;
import java.util.List;

public interface PlanDao {
    Long create(Plan plan);
    void update(Plan plan);
    void delete(Long planId, Long trainerId); // ownership check
    Plan findById(Long id);
    List<Plan> findAll();
    List<Plan> findByTrainer(Long trainerId);
    List<Plan> findByTrainerIds(java.util.List<Long> trainerIds);
}