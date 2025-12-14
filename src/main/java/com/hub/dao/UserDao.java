package com.hub.dao;

import com.hub.pojo.User;

public interface UserDao {
    User findByEmail(String email);
    User findById(Long id);
    Long create(User user);
}