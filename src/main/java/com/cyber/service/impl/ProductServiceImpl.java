package com.cyber.service.impl;

import com.cyber.dao.ProductDAO;
import com.cyber.dao.impl.ProductDaoImpl;
import com.cyber.model.Product;
import com.cyber.service.ProductService;

import java.util.List;

public class ProductServiceImpl implements ProductService {
    private ProductDAO productDAO = new ProductDaoImpl();

    @Override
    public void addProduct(Product p) throws Exception {
        if (productDAO.existsById(p.getProductId())) throw new Exception("Lỗi: ID sản phẩm đã tồn tại!");
        validateProduct(p);
        productDAO.save(p);
    }

    @Override
    public void updateProduct(Product p) throws Exception {
        if (!productDAO.existsById(p.getProductId())) throw new Exception("Lỗi: Sản phẩm không tồn tại!");
        validateProduct(p);
        productDAO.update(p);
    }

    @Override
    public void deleteProduct(int id) throws Exception {
        if (!productDAO.existsById(id)) throw new Exception("Lỗi: ID sản phẩm không tồn tại!");
        productDAO.delete(id);
    }

    @Override
    public Product getById(int id) throws Exception {
        Product p = productDAO.findById(id);
        if (p == null) throw new Exception("Lỗi: Không tìm thấy sản phẩm!");
        return p;
    }

    @Override
    public List<Product> getAll() {
        return productDAO.findAll();
    }

    @Override
    public void validateProduct(Product p) throws Exception {
        if (p.getProductName().trim().isEmpty()) throw new Exception("Tên sản phẩm không được để trống!");
        if (p.getPrice() < 0) throw new Exception("Giá bán không được âm!");
        if (p.getStockQuantity() < 0) throw new Exception("Số lượng tồn kho không được âm!");
    }

    @Override
    public boolean orderProduct(int customerId, int productId, int quantity, double totalPrice) throws Exception {
        if (quantity <= 0) throw new Exception("Số lượng không hợp lệ!");
        if (totalPrice < 0) throw new Exception("Tổng số tiền không hợp lệ!");
        return productDAO.orderProduct(customerId, productId, quantity, totalPrice);
    }
}
