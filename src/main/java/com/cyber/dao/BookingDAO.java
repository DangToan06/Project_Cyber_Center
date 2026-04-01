package com.cyber.dao;

import com.cyber.model.Booking;
import java.util.List;

public interface BookingDAO {
    boolean callCreateBookingProcedure(int userId, int pcId, int hours, double totalPrice);
    List<Booking> getBookingsByCustomer(int customerId);
    List<Booking> getPendingBookings();
    boolean confirmBooking(int pcId);
}
