package com.hub.daoimpl;
import com.hub.dao.PlanDao;
import com.hub.pojo.Plan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PlanDaoImpl implements PlanDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public Long create(Plan p) {
        String sql = "INSERT INTO plans (trainer_id, title, description, price, duration_days) VALUES (?,?,?,?,?)";
        try {
            jdbcTemplate.update(sql, p.getTrainerId(), p.getTitle(), p.getDescription(), p.getPrice(), p.getDurationDays());
            return jdbcTemplate.queryForObject("SELECT LAST_INSERT_ID()", Long.class);
        } catch (Exception e) {
            e.printStackTrace();
            return -1L;
        }
    }

    @Override
    public void update(Plan p) {
        String sql = "UPDATE plans SET title=?, description=?, price=?, duration_days=?, updated_at=NOW() WHERE id=? AND trainer_id=?";
        jdbcTemplate.update(sql, p.getTitle(), p.getDescription(), p.getPrice(), p.getDurationDays(), p.getId(), p.getTrainerId());
    }

    @Override
    public void delete(Long planId, Long trainerId) {
        String sql = "DELETE FROM plans WHERE id=? AND trainer_id=?";
        jdbcTemplate.update(sql, planId, trainerId);
    }

    @Override
    public Plan findById(Long id) {
        String sql = "SELECT id, trainer_id AS trainerId, title, description, price, duration_days AS durationDays FROM plans WHERE id=?";
        try {
            return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Plan.class), id);
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public List<Plan> findAll() {
        String sql = "SELECT id, trainer_id AS trainerId, title, description, price, duration_days AS durationDays FROM plans ORDER BY created_at DESC";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Plan.class));
    }

    @Override
    public List<Plan> findByTrainer(Long trainerId) {
        String sql = "SELECT id, trainer_id AS trainerId, title, description, price, duration_days AS durationDays FROM plans WHERE trainer_id=? ORDER BY created_at DESC";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Plan.class), trainerId);
    }

    @Override
    public List<Plan> findByTrainerIds(List<Long> trainerIds) {
        if (trainerIds == null || trainerIds.isEmpty()) return List.of();
        String inSql = String.join(",", trainerIds.stream().map(id -> "?").toList());
        String sql = "SELECT id, trainer_id AS trainerId, title, description, price, duration_days AS durationDays FROM plans WHERE trainer_id IN (" + inSql + ") ORDER BY created_at DESC";
        return jdbcTemplate.query(sql, trainerIds.toArray(), new BeanPropertyRowMapper<>(Plan.class));
    }
}