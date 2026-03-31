package com.cyber.service.impl;

import com.cyber.dao.UserDAO;
import com.cyber.dao.impl.UserDAOImpl;
import com.cyber.exception.AuthenticationException;
import com.cyber.model.User;
import com.cyber.service.AuthService;

import static com.cyber.util.HashUtil.checkPassword;

public class AuthServiceImpl implements AuthService {
    private final UserDAO userDAO = new UserDAOImpl();

    @Override
    public User login(String username, String password) throws AuthenticationException {

        User user = userDAO.findByUsername(username);

        if (user == null) {
            throw new AuthenticationException("Tài khoản '" + username + "' không tồn tại!");
        }

        if (!checkPassword(password,  user.getPasswordHash())) {
            throw new AuthenticationException("Mật khẩu nhập vào không chính xác!");
        }

        return user;
    }

    @Override
    public boolean signup(User user) {
        if (user.getUsername().length() < 5) {
            throw new RuntimeException("Username phải có tối thiểu 5 ký tự!");
        }

        if (userDAO.existsByUsername(user.getUsername())) {
            throw new RuntimeException("Tên user đã tồn tại trong hệ thống!");
        }

        if (!user.getPhone().matches("^[0]\\d{9}$")) {
            throw new RuntimeException("Số điện thoại không đúng định dạng!");
        }

        if (userDAO.save(user)){
            return true;
        }
        return  false;
    }


}
