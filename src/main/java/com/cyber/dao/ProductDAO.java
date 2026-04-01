package com.cyber.dao;

import com.cyber.model.Product;
import java.util.List;

public interface ProductDAO {
    List<Product> findAll();
    Product findById(int id);
    boolean existsById(int id);
    boolean save(Product p);
    boolean update(Product p);
    boolean delete(int id);
    boolean orderProduct(int customerId, int productId, int quantity, double totalPrice);
}
