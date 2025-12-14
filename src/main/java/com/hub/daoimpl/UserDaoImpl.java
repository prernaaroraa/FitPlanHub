package com.hub.daoimpl;


import com.hub.dao.UserDao;
import com.hub.pojo.User;
import com.hub.pojo.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class UserDaoImpl implements UserDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public Long create(User u) {
        String sql = "INSERT INTO users (name, email, password_hash, role) VALUES (?,?,?,?)";
        try {
            jdbcTemplate.update(sql, u.getName(), u.getEmail(), u.getPasswordHash(), u.getRole().name());
            return jdbcTemplate.queryForObject("SELECT LAST_INSERT_ID()", Long.class);
        } catch (Exception e) {
            e.printStackTrace();
            return -1L;
        }
    }

    @Override
    public User findByEmail(String email) {
        String sql = "SELECT id, name, email, password_hash, role FROM users WHERE email = ?";
        try {
            User user = jdbcTemplate.queryForObject(sql,
                    new BeanPropertyRowMapper<>(User.class), email);
            // Map role string to enum if BeanPropertyRowMapper didn't
            if (user != null && user.getRole() == null) {
                user.setRole(Role.valueOf(jdbcTemplate.queryForObject(
                        "SELECT role FROM users WHERE id=?", String.class, user.getId())));
            }
            return user;
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public User findById(Long id) {
        String sql = "SELECT id, name, email, password_hash, role FROM users WHERE id = ?";
        try {
            User user = jdbcTemplate.queryForObject(sql,
                    new BeanPropertyRowMapper<>(User.class), id);
            if (user != null && user.getRole() == null) {
                user.setRole(Role.valueOf(jdbcTemplate.queryForObject(
                        "SELECT role FROM users WHERE id=?", String.class, id)));
            }
            return user;
        } catch (Exception e) {
            return null;
        }
    }
}
