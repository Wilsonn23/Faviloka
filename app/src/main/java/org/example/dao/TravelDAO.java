package org.example.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.example.database.DBFunctions;
import org.example.model.Travel;

public class TravelDAO {
    private boolean isTravelSeeded() {
        String sql = "SELECT COUNT(*) FROM travel";
        try (Connection conn = DBFunctions.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("Error saat memeriksa data travel: " + e.getMessage());
        }
        return false;
    }

    /**
     * Mengisi tabel kamar_hotel dengan data awal jika tabel masih kosong.
     * Metode ini akan dipanggil sekali saat aplikasi pertama kali dijalankan.
     */
    public void seedTravelData() {
        if (isTravelSeeded()) {
            System.out.println("Data travel sudah ada, proses seeding dilewati.");
            return;
        }

        System.out.println("Memasukkan data awal travel...");
        String sql = "INSERT INTO kamar_hotel(nama_travel, rating, lokasi, image_path) VALUES(?, ?, ?, ?)";

        try (Connection conn = DBFunctions.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            List<Travel> dummyData = List.of(
                new Travel("Hotel Santika", 4.1, "Yogyakarta", "/images/hotel_santika.png"),
                new Travel("Hotel Mewah", 4.8, "Jakarta", "/images/logres.png"),
                new Travel("Hotel A", 4.5, "Yogyakarta", "/images/hotel_santika.png"),
                new Travel("Hotel B", 4.8, "Bandung", null),
                new Travel("Hotel C", 4.8, "Jakarta", null)
            );
            
            for (Travel hotel : dummyData) {
                pstmt.setString(1, hotel.getName());
                pstmt.setDouble(2, hotel.getRating());
                pstmt.setString(3, hotel.getLocation());
                pstmt.setString(4, hotel.getImageUrl());
                pstmt.executeUpdate();
            }

            System.out.println("Seeding data travel berhasil.");

        } catch (SQLException e) {
            System.err.println("Error saat seeding data travel: " + e.getMessage());
        }
    }

    /**
     * Mengambil semua data kamar hotel dari database.
     * @return sebuah List dari objek KamarHotel.
     */
    public List<Travel> getAllTravels() {
        String sql = "SELECT nama_travel, rating, lokasi, image_path FROM kamar_travel";
        List<Travel> daftarHotel = new ArrayList<>();

        try (Connection conn = DBFunctions.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                String nama = rs.getString("nama_travel");
                double rating = rs.getDouble("rating");
                String lokasi = rs.getString("lokasi");
                String imagePath = rs.getString("image_path");
                
                // Pastikan nama getter di Travel.java sesuai
                Travel hotel = new Travel(nama, rating, lokasi, imagePath);
                daftarHotel.add(hotel);
            }
        } catch (SQLException e) {
            System.err.println("Error saat mengambil data kamar hotel: " + e.getMessage());
        }
        return daftarHotel;
    }

    public List<Travel> searchHotelbyName(String search){
        String sql = "SELECT nama_travel, rating, lokasi, image_path FROM kamar_hotel LIKE %" + search + "%";
        List<Travel> daftarHotel = new ArrayList<>();

        try (Connection conn = DBFunctions.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                String nama = rs.getString("nama_travel");
                double rating = rs.getDouble("rating");
                String lokasi = rs.getString("lokasi");
                String imagePath = rs.getString("image_path");
                
                // Pastikan nama getter di Travel.java sesuai
                Travel hotel = new Travel(nama, rating, lokasi, imagePath);
                daftarHotel.add(hotel);
            }
        } catch (SQLException e) {
            System.err.println("Error saat mengambil data kamar hotel: " + e.getMessage());
        }
        return daftarHotel;
    }
}
