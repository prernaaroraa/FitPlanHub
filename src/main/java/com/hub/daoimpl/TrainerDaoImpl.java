package com.hub.daoimpl;

import com.hub.dao.TrainerDao;
import com.hub.pojo.TrainerProfile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class TrainerDaoImpl implements TrainerDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public TrainerProfile findById(Long trainerId) {
        String sql = "SELECT id, bio, experience_years AS experienceYears FROM trainers WHERE id = ?";
        try {
            return jdbcTemplate.queryForObject(sql,
                    new BeanPropertyRowMapper<>(TrainerProfile.class), trainerId);
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public void create(TrainerProfile p) {
        String sql = "INSERT INTO trainers (id, bio, experience_years) VALUES (?,?,?)";
        jdbcTemplate.update(sql, p.getId(), p.getBio(), p.getExperienceYears());
    }

    @Override
    public void update(TrainerProfile p) {
        String sql = "UPDATE trainers SET bio = ?, experience_years = ? WHERE id = ?";
        jdbcTemplate.update(sql, p.getBio(), p.getExperienceYears(), p.getId());
    }
}