package com.cyber.dao;

import com.cyber.model.Order;
import java.util.List;

public interface OrderDAO {
    List<Order> getOrdersByCustomer(int customerId);
    List<Order> getPendingOrPreparingOrders();
    boolean processOrder(int orderId);
}
