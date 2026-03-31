package com.cyber.dto;

import com.cyber.enums.StatusPC;

import java.math.BigDecimal;

public class PcZonesDTO {
    private int id;
    private String pc_name;
    private StatusPC status;
    private String zone_name;
    private BigDecimal price_per_hour;

    public PcZonesDTO() {
    }

    public PcZonesDTO(String pc_name, StatusPC status, String zone_name, BigDecimal price_per_hour) {
        this.pc_name = pc_name;
        this.zone_name = zone_name;
        this.price_per_hour = price_per_hour;
    }

    public StatusPC getStatus() {
        return status;
    }

    public void setStatus(StatusPC status) {
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPc_name() {
        return pc_name;
    }

    public void setPc_name(String pc_name) {
        this.pc_name = pc_name;
    }

    public String getZone_name() {
        return zone_name;
    }

    public void setZone_name(String zone_name) {
        this.zone_name = zone_name;
    }

    public BigDecimal getPrice_per_hour() {
        return price_per_hour;
    }

    public void setPrice_per_hour(BigDecimal price_per_hour) {
        this.price_per_hour = price_per_hour;
    }
}
