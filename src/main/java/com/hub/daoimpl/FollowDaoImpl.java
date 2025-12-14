package com.hub.daoimpl;

import com.hub.dao.FollowDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class FollowDaoImpl implements FollowDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public void follow(Long userId, Long trainerId) {
        String sql = "INSERT IGNORE INTO follows (user_id, trainer_id) VALUES (?, ?)";
        jdbcTemplate.update(sql, userId, trainerId);
    }

    @Override
    public void unfollow(Long userId, Long trainerId) {
        String sql = "DELETE FROM follows WHERE user_id=? AND trainer_id=?";
        jdbcTemplate.update(sql, userId, trainerId);
    }

    @Override
    public List<Long> findFollowedTrainerIds(Long userId) {
        String sql = "SELECT trainer_id FROM follows WHERE user_id=?";
        return jdbcTemplate.query(sql, (rs, i) -> rs.getLong(1), userId);
    }
}