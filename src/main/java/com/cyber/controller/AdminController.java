package com.cyber.controller;

import com.cyber.model.User;

public interface AdminController {
    void handleWorkspace(User admin);
    void handlePCManagement();
    void handleMenuManagement();
    void handleAccountManagement();
    void handleRevenueReport();
}
