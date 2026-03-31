package com.cyber.dao.impl;

import com.cyber.dao.BookingDAO;
import com.cyber.util.ColorConsole;
import com.cyber.util.DBConnection;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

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
}
