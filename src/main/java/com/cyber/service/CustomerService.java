package com.cyber.service;

import com.cyber.dto.PcZonesDTO;
import com.cyber.model.Booking;
import com.cyber.model.Order;

import java.util.List;

public interface CustomerService {
    boolean deposit(int userId, double amount);
    boolean createBooking(int userId, int pcId, int hours, double totalPrice);
    List<Booking> getBookingHistory(int customerId);
    List<Order> getOrderHistory(int customerId);
}
