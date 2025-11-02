package dao;

import database.DatabaseHelper;
import model.Kontak;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KontakDAO {
    
    // CREATE - Tambah kontak
    public boolean tambahKontak(Kontak kontak) {
        String sql = "INSERT INTO kontak(nama, nomor_telepon, kategori) VALUES(?,?,?)";
        
        try (Connection conn = DatabaseHelper.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, kontak.getNama());
            pstmt.setString(2, kontak.getNomorTelepon());
            pstmt.setString(3, kontak.getKategori());
            pstmt.executeUpdate();
            return true;
            
        } catch (SQLException e) {
            System.out.println("Error tambah kontak: " + e.getMessage());
            return false;
        }
    }
    
    // READ - Ambil semua kontak
    public List<Kontak> getAllKontak() {
        List<Kontak> kontakList = new ArrayList<>();
        String sql = "SELECT * FROM kontak ORDER BY nama";
        
        try (Connection conn = DatabaseHelper.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Kontak kontak = new Kontak(
                    rs.getInt("id"),
                    rs.getString("nama"),
                    rs.getString("nomor_telepon"),
                    rs.getString("kategori")
                );
                kontakList.add(kontak);
            }
            
        } catch (SQLException e) {
            System.out.println("Error get all kontak: " + e.getMessage());
        }
        
        return kontakList;
    }
    
    // READ - Cari kontak berdasarkan nama atau nomor
    public List<Kontak> cariKontak(String keyword) {
        List<Kontak> kontakList = new ArrayList<>();
        String sql = "SELECT * FROM kontak WHERE nama LIKE ? OR nomor_telepon LIKE ? ORDER BY nama";
        
        try (Connection conn = DatabaseHelper.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            String searchPattern = "%" + keyword + "%";
            pstmt.setString(1, searchPattern);
            pstmt.setString(2, searchPattern);
            
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Kontak kontak = new Kontak(
                    rs.getInt("id"),
                    rs.getString("nama"),
                    rs.getString("nomor_telepon"),
                    rs.getString("kategori")
                );
                kontakList.add(kontak);
            }
            
        } catch (SQLException e) {
            System.out.println("Error cari kontak: " + e.getMessage());
        }
        
        return kontakList;
    }
    
    // UPDATE - Edit kontak
    public boolean updateKontak(Kontak kontak) {
        String sql = "UPDATE kontak SET nama = ?, nomor_telepon = ?, kategori = ? WHERE id = ?";
        
        try (Connection conn = DatabaseHelper.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, kontak.getNama());
            pstmt.setString(2, kontak.getNomorTelepon());
            pstmt.setString(3, kontak.getKategori());
            pstmt.setInt(4, kontak.getId());
            pstmt.executeUpdate();
            return true;
            
        } catch (SQLException e) {
            System.out.println("Error update kontak: " + e.getMessage());
            return false;
        }
    }
    
    // DELETE - Hapus kontak
    public boolean hapusKontak(int id) {
        String sql = "DELETE FROM kontak WHERE id = ?";
        
        try (Connection conn = DatabaseHelper.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            return true;
            
        } catch (SQLException e) {
            System.out.println("Error hapus kontak: " + e.getMessage());
            return false;
        }
    }
}