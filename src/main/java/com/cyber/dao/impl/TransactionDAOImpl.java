package com.cyber.dao.impl;

import com.cyber.dao.TransactionDAO;
import com.cyber.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TransactionDAOImpl implements TransactionDAO {

    @Override
    public double getTotalRevenue(String descriptionPrefix) {
        String sql = "SELECT COALESCE(SUM(amount), 0) FROM transactions WHERE description LIKE ? AND transaction_type = 'PAYMENT'";
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, descriptionPrefix + "%");
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getDouble(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
}
