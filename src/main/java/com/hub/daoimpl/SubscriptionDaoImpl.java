package com.hub.daoimpl;

import com.hub.dao.SubscriptionDao;
import com.hub.pojo.Plan;
import com.hub.pojo.Subscription;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SubscriptionDaoImpl implements SubscriptionDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public boolean isSubscribed(Long userId, Long planId) {
        String sql = "SELECT COUNT(*) FROM subscriptions WHERE user_id=? AND plan_id=?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, userId, planId);
        return count != null && count > 0;
    }

    @Override
    public Long subscribe(Long userId, Long planId) {
        String sql = "INSERT INTO subscriptions (user_id, plan_id) VALUES (?, ?)";
        try {
            jdbcTemplate.update(sql, userId, planId);
            return jdbcTemplate.queryForObject("SELECT LAST_INSERT_ID()", Long.class);
        } catch (Exception e) {
            e.printStackTrace();
            return -1L;
        }
    }

    @Override
    public List<Plan> findPurchasedPlans(Long userId) {
        String sql = """
          SELECT p.id, p.trainer_id AS trainerId, p.title, p.description, p.price, p.duration_days AS durationDays
          FROM subscriptions s
          JOIN plans p ON p.id = s.plan_id
          WHERE s.user_id = ?
          ORDER BY s.subscribed_at DESC
        """;
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Plan.class), userId);
    }
}