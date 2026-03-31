package com.cyber.model;

public class PCZone {
    private int zoneId;
    private String zoneName;
    private double pricePerHour;

    public PCZone() {
    }

    public PCZone(String zoneName, double pricePerHour) {
        this.zoneName = zoneName;
        this.pricePerHour = pricePerHour;
    }

    public int getZoneId() {
        return zoneId;
    }

    public void setZoneId(int zoneId) {
        this.zoneId = zoneId;
    }

    public String getZoneName() {
        return zoneName;
    }

    public void setZoneName(String zoneName) {
        this.zoneName = zoneName;
    }

    public double getPricePerHour() {
        return pricePerHour;
    }

    public void setPricePerHour(double pricePerHour) {
        this.pricePerHour = pricePerHour;
    }
}
