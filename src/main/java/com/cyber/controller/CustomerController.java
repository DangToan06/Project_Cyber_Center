package com.cyber.controller;

import com.cyber.model.User;

public interface CustomerController {
    void handleWorkspace(User customer);
    void handleBooking(User customer);
    void handleOrdering(User customer);
    void handleDeposit(User customer);
    void handleHistory(User customer);
}
