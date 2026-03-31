package com.cyber.model;

import com.cyber.enums.StatusBooking;

import java.time.LocalDateTime;

public class Booking {
    private int customerId;
    private int pcId;
    private LocalDateTime startTime;
    private LocalDateTime expectedEndTime;
    private LocalDateTime actualEndTime;
    private StatusBooking status; // PENDING, ACTIVE, COMPLETED, CANCELLED
    private double totalFee;

    public Booking() {
    }

    public Booking(int customerId, int pcId, LocalDateTime startTime, LocalDateTime expectedEndTime, LocalDateTime actualEndTime, StatusBooking status, double totalFee) {
        this.customerId = customerId;
        this.pcId = pcId;
        this.startTime = startTime;
        this.expectedEndTime = expectedEndTime;
        this.actualEndTime = actualEndTime;
        this.status = status;
        this.totalFee = totalFee;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public int getPcId() {
        return pcId;
    }

    public void setPcId(int pcId) {
        this.pcId = pcId;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getExpectedEndTime() {
        return expectedEndTime;
    }

    public void setExpectedEndTime(LocalDateTime expectedEndTime) {
        this.expectedEndTime = expectedEndTime;
    }

    public LocalDateTime getActualEndTime() {
        return actualEndTime;
    }

    public void setActualEndTime(LocalDateTime actualEndTime) {
        this.actualEndTime = actualEndTime;
    }

    public StatusBooking getStatus() {
        return status;
    }

    public void setStatus(StatusBooking status) {
        this.status = status;
    }

    public double getTotalFee() {
        return totalFee;
    }

    public void setTotalFee(double totalFee) {
        this.totalFee = totalFee;
    }
}
