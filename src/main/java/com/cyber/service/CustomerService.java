package com.cyber.service;

import com.cyber.dto.PcZonesDTO;

import java.util.List;

public interface CustomerService {
    boolean deposit(int userId, double amount);
    boolean createBooking(int userId, int pcId, int hours, double totalPrice);
}
