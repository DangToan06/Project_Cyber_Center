package com.cyber.model;

import com.cyber.enums.StatusOrder;

import java.time.LocalDateTime;

public class Order {
    private int orderId;
    private Integer bookingId;
    private int customerId;
    private LocalDateTime orderTime;
    private StatusOrder status;
    private double totalAmount;
    private String discountCode;

    public Order() {
    }

    public Order(Integer bookingId, int customerId, LocalDateTime orderTime, StatusOrder status, double totalAmount, String discountCode) {
        this.bookingId = bookingId;
        this.customerId = customerId;
        this.orderTime = orderTime;
        this.status = status;
        this.totalAmount = totalAmount;
        this.discountCode = discountCode;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public Integer getBookingId() {
        return bookingId;
    }

    public void setBookingId(Integer bookingId) {
        this.bookingId = bookingId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public LocalDateTime getOrderTime() {
        return orderTime;
    }

    public void setOrderTime(LocalDateTime orderTime) {
        this.orderTime = orderTime;
    }

    public StatusOrder getStatus() {
        return status;
    }

    public void setStatus(StatusOrder status) {
        this.status = status;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getDiscountCode() {
        return discountCode;
    }

    public void setDiscountCode(String discountCode) {
        this.discountCode = discountCode;
    }
}
