/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BUS;

import _interface.IDocGia;
import model.DocGiaModel;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.DBConnection;

/**
 *
 * @author PC
 */
public class DocGiaBUS implements IDocGia {

    public List<DocGiaModel> getAllDocGia() {
        List<DocGiaModel> list = new ArrayList<>();
        String sql = "SELECT * FROM DocGia";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                DocGiaModel dg = new DocGiaModel(
                        rs.getString("MaDocGia"),
                        rs.getString("HoTen"),
                        rs.getDate("NgaySinh"),
                        rs.getString("DiaChi"),
                        rs.getString("SoDienThoai"),
                        rs.getString("Email")
                );
                list.add(dg);
            }
            System.out.println("Số lượng độc giả: " + list.size());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public boolean addDocGia(DocGiaModel dg) {
        String sql = "INSERT INTO DocGia VALUES (?,?,?,?,?,?)";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, dg.getMaDocGia());
            ps.setString(2, dg.getHoTen());
            ps.setDate(3, new java.sql.Date(dg.getNgaySinh().getTime()));
            ps.setString(4, dg.getDiaChi());
            ps.setString(5, dg.getSoDienThoai());
            ps.setString(6, dg.getEmail());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean updateDocGia(DocGiaModel dg) {
        String sql = "UPDATE DocGia SET HoTen=?, NgaySinh=?, DiaChi=?, SoDienThoai=?, Email=? WHERE MaDocGia=?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, dg.getHoTen());
            ps.setDate(2, new java.sql.Date(dg.getNgaySinh().getTime()));
            ps.setString(3, dg.getDiaChi());
            ps.setString(4, dg.getSoDienThoai());
            ps.setString(5, dg.getEmail());
            ps.setString(6, dg.getMaDocGia());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteDocGia(String maDocGia) {
        String sql = "DELETE FROM DocGia WHERE MaDocGia=?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maDocGia);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<DocGiaModel> searchDocGia(String keyword) {
        List<DocGiaModel> list = new ArrayList<>();
        String sql = "SELECT * FROM DocGia WHERE HoTen LIKE ? OR SoDienThoai LIKE ? OR Email LIKE ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            String key = "%" + keyword + "%";
            ps.setString(1, key);
            ps.setString(2, key);
            ps.setString(3, key);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                DocGiaModel dg = new DocGiaModel(
                        rs.getString("MaDocGia"),
                        rs.getString("HoTen"),
                        rs.getDate("NgaySinh"),
                        rs.getString("DiaChi"),
                        rs.getString("SoDienThoai"),
                        rs.getString("Email")
                );
                list.add(dg);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
