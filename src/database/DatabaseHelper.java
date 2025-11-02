package database;

import java.sql.*;

public class DatabaseHelper {
    private static final String DB_URL = "jdbc:sqlite:kontak.db";
    private static Connection conn = null;
    
    // Method untuk koneksi database
    public static Connection connect() {
        try {
            if (conn == null || conn.isClosed()) {
                conn = DriverManager.getConnection(DB_URL);
                createTable();
            }
        } catch (SQLException e) {
            System.out.println("Error koneksi: " + e.getMessage());
        }
        return conn;
    }
    
    // Method untuk membuat tabel
    private static void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS kontak ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "nama TEXT NOT NULL,"
                + "nomor_telepon TEXT NOT NULL,"
                + "kategori TEXT NOT NULL"
                + ");";
        
        try (Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Error create table: " + e.getMessage());
        }
    }
    
    // Method untuk close connection
    public static void closeConnection() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        } catch (SQLException e) {
            System.out.println("Error closing connection: " + e.getMessage());
        }
    }
}