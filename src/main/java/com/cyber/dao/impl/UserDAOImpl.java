package com.cyber.dao.impl;

import com.cyber.dao.UserDAO;
import com.cyber.enums.Role;
import com.cyber.model.User;
import com.cyber.util.DBConnection;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import static com.cyber.util.HashUtil.hashPassword;

public class UserDAOImpl implements UserDAO {

//    Tìm kiếm tài khoản trong db khi đăng nhập
    @Override
    public User findByUsername(String username) {
        String sql = "SELECT * FROM users WHERE username = ?";
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                User user = new User();
                user.setUserId(rs.getInt("user_id"));
                user.setUsername(rs.getString("username"));
                user.setPasswordHash(rs.getString("password_hash"));
                user.setFullName(rs.getString("full_name"));
                user.setRole(Role.valueOf(rs.getString("role")));
                user.setBalance(rs.getBigDecimal("balance"));
                user.setPhone(rs.getString("phone"));
                return user;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

//    Kiểm tra xem username tồn tại chưa khi đăng ký
    @Override
    public boolean existsByUsername(String username) {
        String sql = "SELECT * FROM users WHERE username = ?";
        try (Connection conn = DBConnection.getInstance().getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

//    Lưu tài khoản vừa tạo vào cơ sở dữ liệu
    @Override
    public boolean save(User user) {
        String sql = "INSERT INTO users (username, password_hash, full_name, phone, balance) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getInstance().getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, hashPassword(user.getPasswordHash()));
            pstmt.setString(3, user.getFullName());
            pstmt.setString(4, user.getPhone());
            if (user.getBalance() == null) {
                pstmt.setBigDecimal(5, BigDecimal.valueOf(0));
            }else {
                pstmt.setBigDecimal(5, user.getBalance());
            }

            return pstmt.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<User> findAll() {
        return List.of();
    }

    @Override
    public User findById(int id) {
        return null;
    }

    @Override
    public boolean update(User user) {
        return false;
    }

    @Override
    public boolean delete(int id) {
        return false;
    }

    @Override
    public boolean updateBalance(int userId, double amount) {
        String sql = "UPDATE users SET balance = balance + ? WHERE user_id = ?";
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setBigDecimal(1, BigDecimal.valueOf(amount));
            pstmt.setInt(2, userId);

            return pstmt.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

}
