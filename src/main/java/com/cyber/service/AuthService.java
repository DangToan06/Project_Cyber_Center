package com.cyber.service;

import com.cyber.exception.AuthenticationException;
import com.cyber.model.User;

public interface AuthService {
    User login(String username, String password) throws AuthenticationException;
    boolean signup(User user) throws Exception;
}
