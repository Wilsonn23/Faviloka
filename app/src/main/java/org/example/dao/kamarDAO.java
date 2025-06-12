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
import org.example.model.KamarHotel.Room;

public class kamarDAO{
    public static void seedData() {
        // SQL untuk memeriksa apakah data sudah ada
        String checkSql = "SELECT COUNT(id) FROM hotel";
        
        try (Connection conn = DBFunctions.connect();
             Statement checkStmt = conn.createStatement();
             ResultSet rs = checkStmt.executeQuery(checkSql)) {

            // Jika data sudah ada (COUNT > 0), lewati proses seeding
            if (rs.next() && rs.getInt(1) > 0) {
                System.out.println("Data hotel sudah ada, proses seeding dilewati.");
                return;
            }

        } catch (SQLException e) {
            System.err.println("Error saat memeriksa data hotel: " + e.getMessage());
            return; // Keluar jika gagal memeriksa
        }
        
        System.out.println("Mulai proses seeding data hotel...");

        // 1. Membuat data contoh di dalam Java
        List<KamarHotel> daftarHotelContoh = new ArrayList<>();

        // Hotel Contoh 1: Hotel Santika
        List<Room> kamarSantika = List.of(
            new Room("Deluxe King", 850000, "/images/rooms/santika_deluxe.png"),
            new Room("Executive Suite", 1200000, "/images/rooms/santika_executive.png")
        );
        List<String> gambarSantika = List.of(
            "/images/gallery/santika_1.png", 
            "/images/gallery/santika_2.png", 
            "/images/gallery/santika_3.png"
        );
        daftarHotelContoh.add(new KamarHotel("Hotel Santika Bandung", 4.5, "Jl. Sumatera No.52-54, Bandung", 
                                            "/images/hotel_santika.png", gambarSantika, kamarSantika));
        
        // Hotel Contoh 2: GH Universal
        List<Room> kamarGH = List.of(
            new Room("Superior Queen", 1100000, "/images/rooms/gh_superior.png"),
            new Room("Princess Suite", 2500000, "/images/rooms/gh_princess.png"),
            new Room("Royal Suite", 4000000, "/images/rooms/gh_royal.png")
        );
        List<String> gambarGH = List.of(
            "/images/gallery/gh_1.png", 
            "/images/gallery/gh_2.png"
        );
        daftarHotelContoh.add(new KamarHotel("GH Universal Hotel", 4.8, "Jl. Dr. Setiabudi No.376, Bandung", 
                                            "/images/gh_universal.png", gambarGH, kamarGH));


        // 2. SQL untuk memasukkan data
        String hotelSql = "INSERT INTO hotel(nama_hotel, rating, lokasi, gambar_utama_url) VALUES(?,?,?,?)";
        String kamarSql = "INSERT INTO kamar(hotel_id, nama_kamar, harga, gambar_url) VALUES(?,?,?,?)";
        String gambarSql = "INSERT INTO gambar_hotel(hotel_id, image_url) VALUES(?,?)";

        // 3. Proses memasukkan data ke database
        try (Connection conn = DBFunctions.connect()) {
            // Nonaktifkan auto-commit untuk transaksi yang lebih aman
            conn.setAutoCommit(false); 

            try (PreparedStatement hotelPstmt = conn.prepareStatement(hotelSql, Statement.RETURN_GENERATED_KEYS);
                 PreparedStatement kamarPstmt = conn.prepareStatement(kamarSql);
                 PreparedStatement gambarPstmt = conn.prepareStatement(gambarSql)) {

                for (KamarHotel hotel : daftarHotelContoh) {
                    // --- Insert ke tabel 'hotel' ---
                    hotelPstmt.setString(1, hotel.getName());
                    hotelPstmt.setDouble(2, hotel.getRating());
                    hotelPstmt.setString(3, hotel.getLocation());
                    hotelPstmt.setString(4, hotel.getImageUrl());
                    hotelPstmt.executeUpdate();

                    // Dapatkan ID hotel yang baru saja dibuat
                    long hotelId;
                    try (ResultSet generatedKeys = hotelPstmt.getGeneratedKeys()) {
                        if (generatedKeys.next()) {
                            hotelId = generatedKeys.getLong(1);
                        } else {
                            throw new SQLException("Gagal mendapatkan ID hotel, tidak ada ID yang dibuat.");
                        }
                    }

                    // --- Insert ke tabel 'kamar' ---
                    for (Room kamar : hotel.getRooms()) {
                        kamarPstmt.setLong(1, hotelId);
                        kamarPstmt.setString(2, kamar.getName());
                        kamarPstmt.setInt(3, kamar.getPrice());
                        kamarPstmt.setString(4, kamar.getImageUrl());
                        kamarPstmt.addBatch(); // Tambahkan ke batch untuk eksekusi sekaligus
                    }
                    kamarPstmt.executeBatch();

                    // --- Insert ke tabel 'gambar_hotel' ---
                    for (String imageUrl : hotel.getImageUrls()) {
                        gambarPstmt.setLong(1, hotelId);
                        gambarPstmt.setString(2, imageUrl);
                        gambarPstmt.addBatch();
                    }
                    gambarPstmt.executeBatch();
                }
                
                conn.commit(); // Simpan semua perubahan jika berhasil
                System.out.println("Proses seeding data hotel berhasil.");

            } catch (SQLException e) {
                conn.rollback(); // Batalkan semua perubahan jika terjadi error
                System.err.println("Seeding gagal, transaksi dibatalkan: " + e.getMessage());
                e.printStackTrace();
            }

        } catch (SQLException e) {
            System.err.println("Error koneksi database saat seeding: " + e.getMessage());
            e.printStackTrace();
        }
    }

}