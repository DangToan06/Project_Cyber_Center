package com.cyber.service;

import com.cyber.model.Product;

import java.util.List;

public interface ProductService {
    void addProduct(Product p) throws Exception;
    void updateProduct(Product p) throws Exception;
    void deleteProduct(int id) throws Exception;
    Product getById(int id) throws Exception;
    List<Product> getAll();
    void validateProduct(Product p) throws Exception;
    boolean orderProduct(int customerId, int productId, int quantity, double totalPrice) throws Exception;
}
