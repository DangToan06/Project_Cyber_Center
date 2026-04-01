package com.cyber.service.impl;

import com.cyber.dao.UserDAO;
import com.cyber.dao.impl.UserDAOImpl;
import com.cyber.model.User;
import com.cyber.service.UserService;

import java.util.List;

public class UserServiceImpl implements UserService {
    private final UserDAO userDAO = new UserDAOImpl();

    @Override
    public List<User> getAllUsers() {
        return userDAO.findAll();
    }

    @Override
    public User getUserById(int id) {
        return userDAO.findById(id);
    }

    @Override
    public boolean addUser(User user) {
        if (userDAO.existsByUsername(user.getUsername())) {
            System.out.println(com.cyber.util.ColorConsole.RED + "Tên đăng nhập đã tồn tại!" + com.cyber.util.ColorConsole.RESET);
            return false;
        }
        return userDAO.save(user);
    }

    @Override
    public boolean updateUser(User user) {
        return userDAO.update(user);
    }

    @Override
    public boolean deleteUser(int id) {
        return userDAO.delete(id);
    }
}
