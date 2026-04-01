package com.cyber.service;

import com.cyber.dto.PcZonesDTO;
import com.cyber.model.PC;

import java.util.List;

public interface PCService {
    List<PC> getAllPCs();
    List<PcZonesDTO> getAvailablePCs();
    boolean addPC(String name, int zoneId, String configuration);
    boolean updatePc(PC pc);
    boolean deletePC(int id) throws Exception;
    PC getPCById(int id) throws Exception;
    boolean toggleMaintenance(int pcId);
}
