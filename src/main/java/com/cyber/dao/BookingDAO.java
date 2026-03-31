package com.cyber.dao;

public interface BookingDAO {
    boolean callCreateBookingProcedure(int userId, int pcId, int hours, double totalPrice);
}
