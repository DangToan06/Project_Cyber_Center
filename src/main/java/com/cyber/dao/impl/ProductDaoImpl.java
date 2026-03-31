package com.cyber.dao.impl;

import com.cyber.dao.ProductDAO;
import com.cyber.enums.Category;
import com.cyber.model.Product;
import com.cyber.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductDaoImpl implements ProductDAO {
    @Override
    public List<Product> findAll() {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT * FROM products";
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Product newProduct = new Product();
                newProduct.setProductId(rs.getInt("product_id"));
                newProduct.setProductName(rs.getString("product_name"));
                newProduct.setDescription(rs.getString("description"));
                newProduct.setPrice(rs.getDouble("price"));
                newProduct.setStockQuantity(rs.getInt("stock_quantity"));
                newProduct.setCategory(Category.valueOf(rs.getString("category")));
                list.add(newProduct);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } ;
        return list;
    }

    @Override
    public Product findById(int id) {
        String sql = "SELECT * FROM products WHERE product_id = ?";
        try (Connection conn = DBConnection.getInstance().getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql);){
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                Product newProduct = new Product();
                newProduct.setProductId(rs.getInt("product_id"));
                newProduct.setProductName(rs.getString("product_name"));
                newProduct.setDescription(rs.getString("description"));
                newProduct.setPrice(rs.getDouble("price"));
                newProduct.setStockQuantity(rs.getInt("stock_quantity"));
                newProduct.setCategory(Category.valueOf(rs.getString("category")));
                return newProduct;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public boolean existsById(int id) {
        String sql = "SELECT COUNT(*) FROM products WHERE product_id = ?";
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean save(Product p) {
        String sql = "INSERT INTO products (product_name, description, price, stock_quantity, category) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getInstance().getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, p.getProductName());
            pstmt.setString(2, p.getDescription());
            pstmt.setDouble(3, p.getPrice());
            pstmt.setInt(4, p.getStockQuantity());
            pstmt.setString(5, p.getCategory().name());
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean update(Product p) {
        String sql = "UPDATE products SET product_name=?, description=?, price=?, stock_quantity=?, category=? WHERE product_id=?";
        try(Connection conn = DBConnection.getInstance().getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, p.getProductName());
            pstmt.setString(2, p.getDescription());
            pstmt.setDouble(3, p.getPrice());
            pstmt.setInt(4, p.getStockQuantity());
            pstmt.setString(5, p.getCategory().name());
            pstmt.setInt(6, p.getProductId());
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM products WHERE product_id = ?";
        try(Connection conn = DBConnection.getInstance().getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
