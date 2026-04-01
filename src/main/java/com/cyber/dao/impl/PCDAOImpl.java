package com.cyber.dao.impl;

import com.cyber.dao.PCDAO;
import com.cyber.dto.PcZonesDTO;
import com.cyber.enums.StatusPC;
import com.cyber.model.PC;
import com.cyber.util.DBConnection;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PCDAOImpl implements PCDAO {
    @Override
    public List<PC> findAll() {
        String sql = "SELECT * FROM PCS ORDER BY pc_id";
        List<PC> pcs = new ArrayList<>();
        try(Connection conn = DBConnection.getInstance().getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);){

            ResultSet rs = pstmt.executeQuery();

            if (rs == null) {
                System.err.println("Lỗi getAllPC: ResultSet trả về null");
                return null;
            }

            while (rs.next()) {
                PC pc = new PC();
                pc.setPcId( rs.getInt("pc_id"));
                pc.setPcName( rs.getString("pc_name"));
                pc.setZoneId(rs.getInt("zone_id"));
                pc.setConfiguration(rs.getString("configuration"));
                pc.setStatus(StatusPC.valueOf(rs.getString("status")));
                pcs.add(pc);
            }

        } catch (SQLException e) {
            System.err.println("Lỗi getAllPC: " + e.getMessage());
            return null;
        }

        return pcs;
    }

    @Override
    public List<PcZonesDTO> findAvailable() {
        List<PcZonesDTO> list = new ArrayList<>();
        String sql = "SELECT p.*, z.zone_name, z.price_per_hour FROM pcs p " +
                "JOIN pc_zones z ON p.zone_id = z.zone_id WHERE p.status = 'AVAILABLE'";

        try(Connection conn = DBConnection.getInstance().getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql);){

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                PcZonesDTO dto = new PcZonesDTO();
                dto.setId(rs.getInt("pc_id"));
                dto.setPc_name(rs.getString("pc_name"));
                dto.setStatus(StatusPC.valueOf(rs.getString("status")));
                dto.setZone_name(rs.getString("zone_name"));
                dto.setPrice_per_hour(BigDecimal.valueOf(rs.getDouble("price_per_hour")));
                list.add(dto);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return list;
    }

    @Override
    public PC findById(int id) {
        String sql = "SELECT * FROM PCS WHERE pc_id = ?";
        try (Connection conn = DBConnection.getInstance().getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql);){

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if(rs.next()) {
                PC pc = new PC();
                pc.setPcId( rs.getInt("pc_id"));
                pc.setPcName( rs.getString("pc_name"));
                pc.setZoneId(rs.getInt("zone_id"));
                pc.setStatus(StatusPC.valueOf(rs.getString("status")));
                pc.setConfiguration(rs.getString("configuration"));
                return pc;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    @SuppressWarnings("CallToPrintStackTrace")
    public boolean save(PC pc) {
        String sql = "INSERT INTO pcs (pc_name, zone_id, status, configuration) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getInstance().getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);){

            ps.setString(1, pc.getPcName());
            ps.setInt(2, pc.getZoneId());
            ps.setString(3, String.valueOf(pc.getStatus()));
            ps.setString(4, pc.getConfiguration());
            return ps.executeUpdate() > 0;

        }catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean update(PC pc) {
        String sql = "UPDATE pcs SET pc_name = ?, zone_id = ?, configuration = ?, status = ? WHERE pc_id = ?";
        try (Connection conn = DBConnection.getInstance().getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql);) {
            pstmt.setString(1, pc.getPcName());
            pstmt.setInt(2, pc.getZoneId());
            pstmt.setString(3, pc.getConfiguration());
            pstmt.setString(4, String.valueOf(pc.getStatus()));

            pstmt.setInt(5, pc.getPcId());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }

    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM pcs WHERE pc_id = ?";
        try(Connection conn = DBConnection.getInstance().getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql);) {

            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean toggleMaintenance(int pcId) {
        String sql = "UPDATE pcs SET status = CASE " +
                     "WHEN status = 'AVAILABLE' THEN 'MAINTENANCE' " +
                     "WHEN status = 'MAINTENANCE' THEN 'AVAILABLE' " +
                     "ELSE status END WHERE pc_id = ?";
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, pcId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
