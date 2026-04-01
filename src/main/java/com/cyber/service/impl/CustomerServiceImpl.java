package com.cyber.service.impl;

import com.cyber.dao.BookingDAO;
import com.cyber.dao.PCDAO;
import com.cyber.dao.UserDAO;
import com.cyber.dao.OrderDAO;
import com.cyber.dao.impl.BookingDAOImpl;
import com.cyber.dao.impl.PCDAOImpl;
import com.cyber.dao.impl.UserDAOImpl;
import com.cyber.dao.impl.OrderDAOImpl;
import com.cyber.model.PC;
import com.cyber.model.Booking;
import com.cyber.model.Order;
import com.cyber.service.CustomerService;
import java.util.List;


public class CustomerServiceImpl implements CustomerService {
    private final UserDAO userDAO = new UserDAOImpl();
    private final PCDAO pcDAO = new PCDAOImpl();
    private final BookingDAO customerDAO = new BookingDAOImpl();
    private final OrderDAO orderDAO = new OrderDAOImpl();

    @Override
    public boolean deposit(int userId, double amount) {
        if (amount <= 0) {
            System.err.println("Số tiền nạp phải lớn hơn 0.");
            return false;
        }
        return userDAO.updateBalance(userId, amount);
    }

    @Override
    public boolean createBooking(int userId, int pcId, int hours, double totalPrice) {
        if (hours <= 0 || totalPrice < 0) return false;

        return customerDAO.callCreateBookingProcedure(userId, pcId, hours, totalPrice);
    }

    @Override
    public List<Booking> getBookingHistory(int customerId) {
        return customerDAO.getBookingsByCustomer(customerId);
    }

    @Override
    public List<Order> getOrderHistory(int customerId) {
        return orderDAO.getOrdersByCustomer(customerId);
    }
}
