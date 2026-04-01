package com.cyber.service.impl;

import com.cyber.dao.PCDAO;
import com.cyber.dao.impl.PCDAOImpl;
import com.cyber.dto.PcZonesDTO;
import com.cyber.enums.StatusPC;
import com.cyber.model.PC;
import com.cyber.service.PCService;

import java.util.List;

public class PCServiceImpl implements PCService {
    private final PCDAO pcDAO = new PCDAOImpl();

    @Override
    public List<PC> getAllPCs() {
        return pcDAO.findAll();
    }

    @Override
    public List<PcZonesDTO> getAvailablePCs() {
        return pcDAO.findAvailable();
    }

    @Override
    public boolean addPC(String name, int zoneId, String configuration) {
        if (name == null || name.trim().isEmpty()) return false;
        PC pc = new PC();
        pc.setPcName(name);
        pc.setZoneId(zoneId);
        pc.setStatus(StatusPC.valueOf("AVAILABLE"));
        pc.setConfiguration(configuration);
        return pcDAO.save(pc);
    }

    @Override
    public boolean updatePc(PC pc) {
        return pcDAO.update(pc);
    }

    @Override
    public boolean deletePC(int id) throws Exception {
        PC pc = pcDAO.findById(id);
        if (pc == null) throw new Exception("Máy không tồn tại!");

        if (pc.getStatus() == StatusPC.IN_USE || pc.getStatus() == StatusPC.BOOKED) {
            throw new Exception("Máy đang được sử dụng hoặc đã được đặt trước, không thể thực hiện thao tác này!");
        }

        return pcDAO.delete(id);
    }

    @Override
    public PC getPCById(int id) throws Exception {
        PC pc = pcDAO.findById(id);
        if (pc == null) throw new Exception("Lỗi: Không tìm thấy máy có ID: " + id);
        return pc;
    }

    @Override
    public boolean toggleMaintenance(int pcId) {
        return pcDAO.toggleMaintenance(pcId);
    }
}
