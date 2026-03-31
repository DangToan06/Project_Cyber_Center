package com.cyber.model;

import com.cyber.enums.StatusPC;

public class PC {
    private int pcId;
    private String pcName;
    private int zoneId;
    private StatusPC status; // AVAILABLE, IN_USE, MAINTENANCE, BOOKED
    private String configuration;

    public PC() {
    }

    public PC(String pcName, int zoneId, StatusPC status, String configuration) {
        this.pcName = pcName;
        this.zoneId = zoneId;
        this.status = status;
        this.configuration = configuration;
    }

    public int getPcId() {
        return pcId;
    }

    public void setPcId(int pcId) {
        this.pcId = pcId;
    }

    public String getPcName() {
        return pcName;
    }

    public void setPcName(String pcName) {
        this.pcName = pcName;
    }

    public int getZoneId() {
        return zoneId;
    }

    public void setZoneId(int zoneId) {
        this.zoneId = zoneId;
    }

    public StatusPC getStatus() {
        return status;
    }

    public void setStatus(StatusPC status) {
        this.status = status;
    }

    public String getConfiguration() {
        return configuration;
    }

    public void setConfiguration(String configuration) {
        this.configuration = configuration;
    }
}
