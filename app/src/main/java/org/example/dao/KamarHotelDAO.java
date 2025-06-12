package org.example.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.example.database.DBFunctions;
import org.example.model.KamarHotel;
import org.example.model.KamarHotel.Room;

public class KamarHotelDAO {

    public void seedData() {
        // Cek tabel 'hotel', bukan 'kamar_hotel'
        String checkSql = "SELECT COUNT(id) FROM hotel";
        
        try (Connection conn = DBFunctions.connect();
             Statement checkStmt = conn.createStatement();
             ResultSet rs = checkStmt.executeQuery(checkSql)) {
            if (rs.next() && rs.getInt(1) > 0) {
                System.out.println("Data hotel sudah ada, proses seeding dilewati.");
                return;
            }
        } catch (SQLException e) {
            System.err.println("Error saat memeriksa data hotel: " + e.getMessage());
            return;
        }
        
        System.out.println("Mulai proses seeding data hotel...");

        // Data contoh (sama seperti sebelumnya, sudah benar)
        List<KamarHotel> daftarHotelContoh = new ArrayList<>();
                List<Room> kamarEl = List.of(
            new Room("Twin Suite", 1200000, "/images/hotel_images/elHotelR2.png"),
            new Room("Deluxe King", 850000, "/images/hotel_images/elHotelR1.png")
        );
        List<String> gambarEl = List.of(
                     getClass().getResource("/images/hotel_images/elHotel1.png").toExternalForm(),
                    getClass().getResource("/images/hotel_images/elHotel2.png").toExternalForm(),
                    getClass().getResource("/images/hotel_images/elHotel3.png").toExternalForm(),
                    getClass().getResource("/images/hotel_images/elHotel4.png").toExternalForm()
        );
        daftarHotelContoh.add(new KamarHotel("eL Hotel Bandung", 4.7, "Bandung", 
                                            "/images/el_hotel.png", gambarEl, kamarEl));

                List<Room> kamarArion = List.of(
            new Room("Deluxe King", 700000, "/images/hotel_images/arionR1.png"),
            new Room("Executive Suite", 1000000, "/images/hotel_images/arionR2.png")
        );
        List<String> gambarArion = List.of(
                     getClass().getResource("/images/hotel_images/arion1.png").toExternalForm(),
                     getClass().getResource("/images/hotel_images/arion2.png").toExternalForm(),
                     getClass().getResource("/images/hotel_images/arion3.png").toExternalForm(),
                     getClass().getResource("/images/hotel_images/arion4.png").toExternalForm()
        );
        daftarHotelContoh.add(new KamarHotel("Arion Hotel Suites", 4.5, "Jakarta", 
                                            "/images/Arion_Hotel.png", gambarArion, kamarArion));

                List<Room> kamarHarris = List.of(
            new Room("Harris Suite", 700000, "/images/hotel_images/harrisR1.png"),
            new Room("Harris King", 1000000, "/images/hotel_images/harrisR2.png"),
            new Room("Deluxe Twin", 850000, "/images/hotel_images/harrisR3.png")
        );
        List<String> gambarHarris = List.of(
                     getClass().getResource("/images/hotel_images/harris1.png").toExternalForm(),
                     getClass().getResource("/images/hotel_images/harris2.png").toExternalForm(),
                     getClass().getResource("/images/hotel_images/harris3.png").toExternalForm(),
                     getClass().getResource("/images/hotel_images/harris4.png").toExternalForm()
        );
        daftarHotelContoh.add(new KamarHotel("Harris Hotel Bandung", 4.0, "Bandung", 
                                            "/images/harris_hotel.png", gambarHarris, kamarHarris));


                List<Room> kamarHarri = List.of(
            new Room("Harris Suite", 700000, "/images/hotel_images/harrisR1.png"),
            new Room("Harris King", 1000000, "/images/hotel_images/harrisR2.png"),
            new Room("Deluxe Twin", 850000, "/images/hotel_images/harrisR3.png")
        );
        List<String> gambarHarri = List.of(
                     getClass().getResource("/images/hotel_images/harris1.png").toExternalForm(),
                     getClass().getResource("/images/hotel_images/harris2.png").toExternalForm(),
                     getClass().getResource("/images/hotel_images/harris3.png").toExternalForm(),
                     getClass().getResource("/images/hotel_images/harris4.png").toExternalForm()
        );
        daftarHotelContoh.add(new KamarHotel("Hotel Tentrem", 5.0, "Yogyakarta", 
                                            "/images/hotel_tentrem.png", gambarHarri, kamarHarri));


                List<Room> kamarHilton = List.of(
            new Room("Family Suite", 2340000, "/images/hotel_images/hiltonR1.png"),
            new Room("King Suite", 1800000, "/images/hotel_images/hiltonR2.png"),
            new Room("President Suite", 6000000, "/images/hotel_images/hiltonR3.png"),
            new Room("Deluxe Twin", 1500000, "/images/hotel_images/hiltonR4.png")
        );
        List<String> gambarHilton = List.of(
                     getClass().getResource("/images/hotel_images/hilton1.png").toExternalForm(),
                     getClass().getResource("/images/hotel_images/hilton2.png").toExternalForm(),
                     getClass().getResource("/images/hotel_images/hilton3.png").toExternalForm(),
                     getClass().getResource("/images/hotel_images/hilton4.png").toExternalForm()
        );
        daftarHotelContoh.add(new KamarHotel("Hilton Hotel Bandung", 5.0, "Bandung", 
                                            "/images/hilton.png", gambarHilton, kamarHilton));

        String hotelSql = "INSERT INTO hotel(nama_hotel, rating, lokasi, gambar_utama_url) VALUES(?,?,?,?)";
        String kamarSql = "INSERT INTO kamar(hotel_id, nama_kamar, harga, gambar_url) VALUES(?,?,?,?)";
        String gambarSql = "INSERT INTO gambar_hotel(hotel_id, image_url) VALUES(?,?)";

        try (Connection conn = DBFunctions.connect()) {
            conn.setAutoCommit(false); 

            try (PreparedStatement hotelPstmt = conn.prepareStatement(hotelSql, Statement.RETURN_GENERATED_KEYS);
                 PreparedStatement kamarPstmt = conn.prepareStatement(kamarSql);
                 PreparedStatement gambarPstmt = conn.prepareStatement(gambarSql)) {

                for (KamarHotel hotel : daftarHotelContoh) {
                    // Insert ke tabel 'hotel' dan dapatkan ID-nya
                    hotelPstmt.setString(1, hotel.getName());
                    hotelPstmt.setDouble(2, hotel.getRating());
                    hotelPstmt.setString(3, hotel.getLocation());
                    hotelPstmt.setString(4, hotel.getImageUrl());
                    hotelPstmt.executeUpdate();

                    long hotelId;
                    try (ResultSet generatedKeys = hotelPstmt.getGeneratedKeys()) {
                        if (generatedKeys.next()) {
                            hotelId = generatedKeys.getLong(1);
                        } else {
                            throw new SQLException("Gagal mendapatkan ID hotel.");
                        }
                    }

                    // Insert ke tabel 'kamar' menggunakan hotelId
                    for (Room kamar : hotel.getRooms()) {
                        kamarPstmt.setLong(1, hotelId);
                        kamarPstmt.setString(2, kamar.getName());
                        kamarPstmt.setInt(3, kamar.getPrice());
                        kamarPstmt.setString(4, kamar.getImageUrl());
                        kamarPstmt.addBatch();
                    }
                    kamarPstmt.executeBatch();

                    // Insert ke tabel 'gambar_hotel' menggunakan hotelId
                    for (String imageUrl : hotel.getImageUrls()) {
                        gambarPstmt.setLong(1, hotelId);
                        gambarPstmt.setString(2, imageUrl);
                        gambarPstmt.addBatch();
                    }
                    gambarPstmt.executeBatch();
                }
                
                conn.commit();
                System.out.println("Proses seeding data hotel berhasil.");

            } catch (SQLException e) {
                conn.rollback();
                System.err.println("Seeding gagal, transaksi dibatalkan: " + e.getMessage());
                e.printStackTrace();
            }
        } catch (SQLException e) {
            System.err.println("Error koneksi database saat seeding: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public List<KamarHotel> getAllKamarHotels() {
        Map<Long, KamarHotel> hotelMap = new LinkedHashMap<>();

        // 1. Ambil semua data dasar dari tabel 'hotel'
        String hotelSql = "SELECT id, nama_hotel, rating, lokasi, gambar_utama_url FROM hotel";
        try (Connection conn = DBFunctions.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(hotelSql)) {
            while (rs.next()) {
                long id = rs.getLong("id");
                // Panggil constructor 5-argumen
                KamarHotel hotel = new KamarHotel(id, rs.getString("nama_hotel"), rs.getDouble("rating"), rs.getString("lokasi"), rs.getString("gambar_utama_url"));
                hotelMap.put(id, hotel);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }

        if (hotelMap.isEmpty()) return new ArrayList<>();

        // 2. Ambil semua kamar dan masukkan ke hotel yang sesuai
        String kamarSql = "SELECT hotel_id, nama_kamar, harga, gambar_url FROM kamar";
        try (Connection conn = DBFunctions.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(kamarSql)) {
            while (rs.next()) {
                KamarHotel hotel = hotelMap.get(rs.getLong("hotel_id"));
                if (hotel != null) {
                    hotel.getRooms().add(new Room(rs.getString("nama_kamar"), rs.getInt("harga"), rs.getString("gambar_url")));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // 3. Ambil semua gambar dan masukkan ke hotel yang sesuai
        String gambarSql = "SELECT hotel_id, image_url FROM gambar_hotel";
        try (Connection conn = DBFunctions.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(gambarSql)) {
            while (rs.next()) {
                KamarHotel hotel = hotelMap.get(rs.getLong("hotel_id"));
                if (hotel != null) {
                    hotel.getImageUrls().add(rs.getString("image_url"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return new ArrayList<>(hotelMap.values());
    }

    public List<KamarHotel> searchHotelbyName(String search) {
        String sql = "SELECT id FROM hotel WHERE nama_hotel LIKE ?";
        List<Long> foundHotelIds = new ArrayList<>();

        // Langkah 1: Cari ID hotel yang cocok dengan nama
        try (Connection conn = DBFunctions.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, "%" + search + "%");
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    foundHotelIds.add(rs.getLong("id"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }

        if (foundHotelIds.isEmpty()) {
            return new ArrayList<>();
        }
        
        // Langkah 2: Ambil semua data hotel yang ID-nya ditemukan
        // Ini bisa dioptimalkan, tapi untuk kejelasan kita panggil saja getAllKamarHotels
        // lalu kita filter hasilnya.
        List<KamarHotel> semuaHotel = getAllKamarHotels();
        return semuaHotel.stream()
                         .filter(hotel -> foundHotelIds.contains(hotel.getId()))
                         .collect(Collectors.toList());
    }


    public List<KamarHotel> searchHotelByFilter(String location, int minRating, int minPrice, int maxPrice) {
        String sql = "SELECT id FROM hotel WHERE lokasi LIKE ? AND rating >= ?";
        List<Long> foundHotelIds = new ArrayList<>();

        // Langkah 1: Cari ID hotel yang cocok dengan lokasi dan rating
        try (Connection conn = DBFunctions.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, "%" + location + "%");
            pstmt.setDouble(2, minRating);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    foundHotelIds.add(rs.getLong("id"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }

        if (foundHotelIds.isEmpty()) {
            return new ArrayList<>();
        }

        // Langkah 2: Ambil semua data hotel yang ID-nya ditemukan
        List<KamarHotel> semuaHotel = getAllKamarHotels();
        return semuaHotel.stream()
                         .filter(hotel -> foundHotelIds.contains(hotel.getId()))
                         .filter(hotel -> hotel.getRooms().stream().anyMatch(room -> room.getPrice() >= minPrice && room.getPrice() <= maxPrice))
                         .collect(Collectors.toList());
    }

    // Tambahkan metode ini di dalam kelas KamarHotelDAO.java
    public List<KamarHotel> searchAndFilterHotels(String searchText, String kota, Integer rating, int minHarga, int maxHarga) {
        List<KamarHotel> hasilPencarian = searchHotelbyName(searchText);

        // Filter berdasarkan kota
        if (kota != null && !kota.isEmpty()) {
            hasilPencarian = hasilPencarian.stream()
                .filter(hotel -> hotel.getLocation().toLowerCase().contains(kota.toLowerCase()))
                .collect(Collectors.toList());
        }

        // Filter berdasarkan rating
        if (rating != null && rating > 0) {
            hasilPencarian = hasilPencarian.stream()
                .filter(hotel -> hotel.getRating() >= rating)
                .collect(Collectors.toList());
        }

        // Filter berdasarkan harga kamar
        if (minHarga > 0 || maxHarga < Integer.MAX_VALUE) {
            hasilPencarian = hasilPencarian.stream()
                .filter(hotel -> hotel.getRooms().stream()
                    .anyMatch(room -> room.getPrice() >= minHarga && room.getPrice() <= maxHarga))
                .collect(Collectors.toList());
        }

        return hasilPencarian;
    }
}