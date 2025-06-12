package org.example.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Time;
import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalTime;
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

    public void seedTravelData(){
        if(isTravelSeeded()){
            System.out.println("Data travel sudah ada, proses seeding dilewati.");
            return;
        }
        System.out.println("Memasukkan data awal travel...");

        String sql = "INSERT INTO travel(nama_travel , origin, destination, tanggal_berangkat, waktu_berangkat, waktu_tiba, harga) VALUES (?,?,?,?,?,?,?)";

  
        try (Connection conn = DBFunctions.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

                List<Travel> allTravels = List.of(
                new Travel("TR001", "Bandung", "Jakarta",
                LocalDate.of(2025, 6, 20),
                LocalTime.of(7, 30), LocalTime.of(10, 0),
                "Lintas Shuttle", 120000),

                new Travel("TR002", "Bandung", "Depok",
                LocalDate.of(2025, 6, 20),
                LocalTime.of(9, 0), LocalTime.of(11, 30),
                "DayTrans", 130000),

                new Travel("TR003", "Jakarta", "Bandung",
                LocalDate.of(2025, 6, 21),
                LocalTime.of(14, 0), LocalTime.of(17, 0),
                "Jackal Holidays", 150000),

                new Travel("TR004", "Bandung", "Bogor",
                LocalDate.of(2025, 6, 22),
                LocalTime.of(10, 30), LocalTime.of(13, 30),
                "XTrans", 110000),

                new Travel("TR005", "Zimbabwa", "Japan",
                LocalDate.of(2200, 6, 18),
                LocalTime.of(00, 00), LocalTime.of(23, 59),
                "XTrans", 110000)

                );

                for (Travel travel : allTravels){
                    pstmt.setString(1, travel.getProvider());
                    pstmt.setString(2, travel.getOrigin());
                    pstmt.setString(3, travel.getDestination());
                    pstmt.setDate(4, Date.valueOf(travel.getDate()));
                    pstmt.setTime(5, Time.valueOf(travel.getDepartTime()));
                    pstmt.setTime(6, Time.valueOf(travel.getArriveTime()));
                    pstmt.setInt(7, travel.getPrice());
                    pstmt.executeUpdate();
                }
            } catch(SQLException e){
                System.err.println("Error saat seeding data Travel: " + e.getMessage());
            }
    }

    public List<Travel> getAllTravel(){
        String sql = "SELECT id, nama_travel, origin, destination, tanggal_berangkat, waktu_berangkat, waktu_tiba, harga FROM travel";
        List<Travel> daftarTravel = new ArrayList<>();

        try(Connection conn = DBFunctions.connect();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql)){

            while (rs.next()) {
                String id = "TR-" + rs.getString("id");
                String nama = rs.getString("nama_travel");
                String origin = rs.getString("origin");
                String destination = rs.getString("destination");
                LocalDate date = rs.getDate("tanggal_berangkat").toLocalDate();
                LocalTime berangkat = rs.getTime("waktu_berangkat").toLocalTime();
                LocalTime datang = rs.getTime("waktu_tiba").toLocalTime();
                int harga = rs.getInt("harga");
                Travel travel = new Travel(id, origin, destination, date, berangkat, datang, nama, harga);
                daftarTravel.add(travel);
            }
            }catch (SQLException e){
            System.err.println("Error saat mengambil data travel: " + e.getMessage());
        }
        return daftarTravel;
    }
    
    public List<Travel> getAllTravelbyHarga(String asal, String destinasi){
    String sql = "SELECT id, nama_travel, origin, destination, tanggal_berangkat, waktu_berangkat, waktu_tiba, harga FROM travel WHERE origin LIKE '%" + asal + "%' AND destination LIKE '%" + destinasi + "%'";
    List<Travel> daftarTravel = new ArrayList<>();

    try(Connection conn = DBFunctions.connect();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql)){

        while (rs.next()) {
            String id = "TR-" + rs.getString("id");
            String nama = rs.getString("nama_travel");
            String origin = rs.getString("origin");
            String destination = rs.getString("destination");
            LocalDate date = rs.getDate("tanggal_berangkat").toLocalDate();
            LocalTime berangkat = rs.getTime("waktu_berangkat").toLocalTime();
            LocalTime datang = rs.getTime("waktu_tiba").toLocalTime();
            int harga = rs.getInt("harga");

            Travel travel = new Travel(id, origin, destination, date, berangkat, datang, nama, harga);
            daftarTravel.add(travel);
        }
        }catch (SQLException e){
            System.err.println("Error saat mengambil data travel: " + e.getMessage());
        }
        return daftarTravel;
    }

    public List<Travel> getFilteredTravel(String name, int min, int max){
    String sql = "SELECT id, nama_travel, origin, destination, tanggal_berangkat, waktu_berangkat, waktu_tiba, harga FROM travel WHERE nama_travel LIKE '%" + name + "%' AND harga >= " + min + " AND harga <= " + max;
    List<Travel> daftarTravel = new ArrayList<>();

    try(Connection conn = DBFunctions.connect();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql)){

        while (rs.next()) {
            String id = "TR-" + rs.getString("id");
            String nama = rs.getString("nama_travel");
            String origin = rs.getString("origin");
            String destination = rs.getString("destination");
            LocalDate date = rs.getDate("tanggal_berangkat").toLocalDate();
            LocalTime berangkat = rs.getTime("waktu_berangkat").toLocalTime();
            LocalTime datang = rs.getTime("waktu_tiba").toLocalTime();
            int harga = rs.getInt("harga");

            Travel travel = new Travel(id, origin, destination, date, berangkat, datang, nama, harga);
            daftarTravel.add(travel);
        }
        }catch (SQLException e){
            System.err.println("Error saat mengambil data travel: " + e.getMessage());
        }
        return daftarTravel;
    }
    
}