package org.example.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.example.database.DBFunctions;
import org.example.model.KamarHotel;

public class KamarHotelDAO {
    private boolean isKamarHotelSeeded() {
        String sql = "SELECT COUNT(*) FROM kamar_hotel";
        try (Connection conn = DBFunctions.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("Error saat memeriksa data kamar hotel: " + e.getMessage());
        }
        return false;
    }

    /**
     * Mengisi tabel kamar_hotel dengan data awal jika tabel masih kosong.
     * Metode ini akan dipanggil sekali saat aplikasi pertama kali dijalankan.
     */
    public void seedKamarHotelData() {
        if (isKamarHotelSeeded()) {
            System.out.println("Data kamar hotel sudah ada, proses seeding dilewati.");
            return;
        }

        System.out.println("Memasukkan data awal kamar hotel...");
        String sql = "INSERT INTO kamar_hotel(nama_hotel, rating, lokasi, image_path) VALUES(?, ?, ?, ?)";

        try (Connection conn = DBFunctions.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            List<KamarHotel> dummyData = List.of(
                new KamarHotel("Hotel Santika", 4.1, "Yogyakarta", "/images/hotel_santika.png"),
                new KamarHotel("Hotel Mewah", 4.8, "Jakarta", "/images/logres.png"),
                new KamarHotel("Hotel A", 4.5, "Yogyakarta", "/images/hotel_santika.png"),
                new KamarHotel("Hotel B", 4.8, "Bandung", null),
                new KamarHotel("Hotel C", 4.8, "Jakarta", null)
            );
            
            for (KamarHotel hotel : dummyData) {
                pstmt.setString(1, hotel.getName());
                pstmt.setDouble(2, hotel.getRating());
                pstmt.setString(3, hotel.getLocation());
                pstmt.setString(4, hotel.getImageUrl());
                pstmt.executeUpdate();
            }

            System.out.println("Seeding data kamar hotel berhasil.");

        } catch (SQLException e) {
            System.err.println("Error saat seeding data kamar hotel: " + e.getMessage());
        }
    }

    /**
     * Mengambil semua data kamar hotel dari database.
     * @return sebuah List dari objek KamarHotel.
     */
    public List<KamarHotel> getAllKamarHotels() {
        String sql = "SELECT nama_hotel, rating, lokasi, image_path FROM kamar_hotel";
        List<KamarHotel> daftarHotel = new ArrayList<>();

        try (Connection conn = DBFunctions.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                String nama = rs.getString("nama_hotel");
                double rating = rs.getDouble("rating");
                String lokasi = rs.getString("lokasi");
                String imagePath = rs.getString("image_path");
                
                // Pastikan nama getter di KamarHotel.java sesuai
                KamarHotel hotel = new KamarHotel(nama, rating, lokasi, imagePath);
                daftarHotel.add(hotel);
            }
        } catch (SQLException e) {
            System.err.println("Error saat mengambil data kamar hotel: " + e.getMessage());
        }
        return daftarHotel;
    }

    public List<KamarHotel> searchHotelbyName(String search){
        String sql = "SELECT nama_hotel, rating, lokasi, image_path FROM kamar_hotel WHERE nama_hotel LIKE '%" + search + "%'";
        List<KamarHotel> daftarHotel = new ArrayList<>();

        try (Connection conn = DBFunctions.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                String nama = rs.getString("nama_hotel");
                double rating = rs.getDouble("rating");
                String lokasi = rs.getString("lokasi");
                String imagePath = rs.getString("image_path");
                
                // Pastikan nama getter di KamarHotel.java sesuai
                KamarHotel hotel = new KamarHotel(nama, rating, lokasi, imagePath);
                daftarHotel.add(hotel);
            }
        } catch (SQLException e) {
            System.err.println("Error saat mengambil data kamar hotel: " + e.getMessage());
        }
        return daftarHotel;
    }
}