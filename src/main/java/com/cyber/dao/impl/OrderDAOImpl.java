package com.cyber.dao.impl;

import com.cyber.dao.OrderDAO;
import com.cyber.enums.StatusOrder;
import com.cyber.model.Order;
import com.cyber.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class OrderDAOImpl implements OrderDAO {

    @Override
    public List<Order> getOrdersByCustomer(int customerId) {
        List<Order> orders = new ArrayList<>();
        String sql = "SELECT * FROM orders WHERE customer_id = ? ORDER BY order_time DESC";

        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, customerId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Order order = new Order();
                order.setOrderId(rs.getInt("order_id"));
                
                Object bookingId = rs.getObject("booking_id");
                if (bookingId != null) {
                    order.setBookingId((Integer) bookingId);
                }
                
                order.setCustomerId(rs.getInt("customer_id"));
                
                Timestamp orderTime = rs.getTimestamp("order_time");
                if (orderTime != null) order.setOrderTime(orderTime.toLocalDateTime());
                
                order.setStatus(StatusOrder.valueOf(rs.getString("status")));
                order.setTotalAmount(rs.getDouble("total_amount"));
                order.setDiscountCode(rs.getString("discount_code"));
                
                orders.add(order);
            }
        } catch (SQLException e) {
            System.err.println("Database error during getOrdersByCustomer: " + e.getMessage());
            e.printStackTrace();
        }
        return orders;
    }

    @Override
    public List<Order> getPendingOrPreparingOrders() {
        List<Order> orders = new ArrayList<>();
        String sql = "SELECT * FROM orders WHERE status IN ('PENDING', 'PREPARING') ORDER BY order_time ASC";

        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Order order = new Order();
                order.setOrderId(rs.getInt("order_id"));
                
                Object bookingId = rs.getObject("booking_id");
                if (bookingId != null) {
                    order.setBookingId((Integer) bookingId);
                }
                
                order.setCustomerId(rs.getInt("customer_id"));
                
                Timestamp orderTime = rs.getTimestamp("order_time");
                if (orderTime != null) order.setOrderTime(orderTime.toLocalDateTime());
                
                order.setStatus(StatusOrder.valueOf(rs.getString("status")));
                order.setTotalAmount(rs.getDouble("total_amount"));
                order.setDiscountCode(rs.getString("discount_code"));
                
                orders.add(order);
            }
        } catch (SQLException e) {
            System.err.println("Database error during getPendingOrPreparingOrders: " + e.getMessage());
            e.printStackTrace();
        }
        return orders;
    }

    @Override
    public boolean processOrder(int orderId) {
        String sql = "UPDATE orders SET status = CASE " +
                     "WHEN status = 'PENDING' THEN 'PREPARING' " +
                     "WHEN status = 'PREPARING' THEN 'SERVED' " +
                     "ELSE status END WHERE order_id = ?";

        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, orderId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
