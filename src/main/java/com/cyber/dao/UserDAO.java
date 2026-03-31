package com.cyber.dao;

import com.cyber.model.User;

import java.util.List;

public interface UserDAO {
    User findByUsername(String username);
    boolean existsByUsername(String username);
    boolean save(User user);
    List<User> findAll();
    User findById(int id);
    boolean update(User user);
    boolean delete(int id);
    boolean updateBalance(int userId, double newBalance);
}
