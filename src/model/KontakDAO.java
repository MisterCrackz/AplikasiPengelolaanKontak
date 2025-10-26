package model;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KontakDAO {

    // Method untuk mengambil semua data kontak di tabel
    public List<Kontak> getAllContacts() throws SQLException {
        List<Kontak> contacts = new ArrayList<>();
        String sql = "SELECT * FROM contacts";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Kontak contact = new Kontak(
                        rs.getInt("id"),
                        rs.getString("nama"),
                        rs.getString("nomor_telepon"),
                        rs.getString("kategori"));
                contacts.add(contact);
            }
        }
        return contacts;
    }

    // Method untuk menambahkan kontak ke tabel
    public void addContact(Kontak contact) throws SQLException {
        String sql = "INSERT INTO contacts (nama, nomor_telepon, kategori) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, contact.getNama());
            pstmt.setString(2, contact.getNomorTelepon());
