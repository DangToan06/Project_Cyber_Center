package com.cyber.dao;

import com.cyber.dto.PcZonesDTO;
import com.cyber.model.PC;

import java.util.List;

public interface PCDAO {
    List<PC> findAll();
    List<PcZonesDTO> findAvailable();
    PC findById(int id);
    boolean save(PC pc);
    boolean update(PC pc);
    boolean delete(int id);
    boolean toggleMaintenance(int pcId);
}
