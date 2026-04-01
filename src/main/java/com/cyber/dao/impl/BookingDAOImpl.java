package com.cyber.dao.impl;

import com.cyber.dao.BookingDAO;
import com.cyber.util.ColorConsole;
import com.cyber.util.DBConnection;

import java.lang.reflect.Type;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.cyber.model.Booking;
import com.cyber.enums.StatusBooking;

public class BookingDAOImpl implements BookingDAO {

    @Override
    public boolean callCreateBookingProcedure(int userId, int pcId, int hours, double totalPrice) {
        String sql = "{CALL sp_create_booking(?, ?, ?, ?, ?)}";

        try (Connection conn = DBConnection.getInstance().getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            // Set các tham số đầu vào (IN)
            cstmt.setInt(1, userId);
            cstmt.setInt(2, pcId);
            cstmt.setInt(3, hours);
            cstmt.setDouble(4, totalPrice);

            // Đăng ký tham số đầu ra (OUT)
            cstmt.registerOutParameter(5, java.sql.Types.INTEGER);

            // Thực thi
            cstmt.execute();

            // Lấy mã trạng thái trả về từ Procedure
            int statusCode = cstmt.getInt(5);

            switch (statusCode) {
                case 0:
                    System.out.println(ColorConsole.GREEN + "Đặt máy thành công!" + ColorConsole.RESET);
                    return true;
                case 1:
                    System.out.println(ColorConsole.RED + "Lỗi: Máy đã có người sử dụng." + ColorConsole.RESET);
                    break;
                case 2:
                    System.out.println(ColorConsole.RED + "Lỗi: Tài khoản không đủ số dư." + ColorConsole.RESET);
                    break;
                default:
                    System.out.println(ColorConsole.RED + "Lỗi hệ thống không xác định." + ColorConsole.RESET);
                    break;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<Booking> getBookingsByCustomer(int customerId) {
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT * FROM bookings WHERE customer_id = ? ORDER BY start_time DESC";

        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, customerId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Booking booking = new Booking();
                booking.setCustomerId(rs.getInt("customer_id"));
                booking.setPcId(rs.getInt("pc_id"));
                
                Timestamp start = rs.getTimestamp("start_time");
                if (start != null) booking.setStartTime(start.toLocalDateTime());
                
                Timestamp expectedEnd = rs.getTimestamp("expected_end_time");
                if (expectedEnd != null) booking.setExpectedEndTime(expectedEnd.toLocalDateTime());
                
                Timestamp actualEnd = rs.getTimestamp("actual_end_time");
                if (actualEnd != null) booking.setActualEndTime(actualEnd.toLocalDateTime());
                
                booking.setStatus(StatusBooking.valueOf(rs.getString("status")));
                booking.setTotalFee(rs.getDouble("total_fee"));
                
                bookings.add(booking);
            }
        } catch (SQLException e) {
            System.err.println("Database error during getBookingsByCustomer: " + e.getMessage());
            e.printStackTrace();
        }
        return bookings;
    }

    @Override
    public List<Booking> getPendingBookings() {
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT * FROM bookings WHERE status = 'PENDING' ORDER BY start_time ASC";

        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Booking booking = new Booking();
                booking.setCustomerId(rs.getInt("customer_id"));
                booking.setPcId(rs.getInt("pc_id"));
                
                Timestamp start = rs.getTimestamp("start_time");
                if (start != null) booking.setStartTime(start.toLocalDateTime());
                
                Timestamp expectedEnd = rs.getTimestamp("expected_end_time");
                if (expectedEnd != null) booking.setExpectedEndTime(expectedEnd.toLocalDateTime());
                
                Timestamp actualEnd = rs.getTimestamp("actual_end_time");
                if (actualEnd != null) booking.setActualEndTime(actualEnd.toLocalDateTime());
                
                booking.setStatus(StatusBooking.valueOf(rs.getString("status")));
                booking.setTotalFee(rs.getDouble("total_fee"));
                
                bookings.add(booking);
            }
        } catch (SQLException e) {
            System.err.println("Database error during getPendingBookings: " + e.getMessage());
            e.printStackTrace();
        }
        return bookings;
    }

    @Override
    public boolean confirmBooking(int pcId) {
        String sql1 = "UPDATE bookings SET status = 'ACTIVE' WHERE pc_id = ? AND status = 'PENDING'";
        String sql2 = "UPDATE pcs SET status = 'IN_USE' WHERE pc_id = ?";
        
        try (Connection conn = DBConnection.getInstance().getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement pst1 = conn.prepareStatement(sql1);
                 PreparedStatement pst2 = conn.prepareStatement(sql2)) {
                 
                 pst1.setInt(1, pcId);
                 int rowsUpdated = pst1.executeUpdate();
                 
                 if (rowsUpdated > 0) {
                     pst2.setInt(1, pcId);
                     pst2.executeUpdate();
                     conn.commit();
                     return true;
                 } else {
                     conn.rollback();
                 }
            } catch (SQLException e) {
                conn.rollback();
                e.printStackTrace();
            } finally {
                conn.setAutoCommit(true);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
