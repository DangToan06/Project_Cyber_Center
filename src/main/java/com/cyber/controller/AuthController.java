package com.cyber.controller;


import com.cyber.model.User;

import java.util.Scanner;

public interface AuthController {
    void handleWorkspace(User user);
    User login(Scanner scanner);
    boolean signup(Scanner scanner);
}
