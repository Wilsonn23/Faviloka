package org.example.database;

import java.io.BufferedReader;
import java.io.File; // Import File
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.stream.Collectors;

// Sebaiknya ganti nama kelas ini menjadi DatabaseManager
public class DBFunctions { 
    // FIX 2: Pindahkan lokasi DB ke root proyek agar lebih mudah dikelola
    private static final String DB_URL = "jdbc:sqlite:Faviloka.db"; 

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    public static void initializeDatabase() {
        String schemaPath = "/sql/schema.sql";
        try (Connection conn = connect(); 
             Statement stmt = conn.createStatement()) {

            try (InputStream inputStream = DBFunctions.class.getResourceAsStream(schemaPath)) {
                if (inputStream == null) {
                    System.err.println("KRITIS: File skema '" + schemaPath + "' tidak ditemukan.");
                    return;
                }
                
                String schemaSql = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))
                                        .lines().collect(Collectors.joining("\n"));

                // FIX 1: Jalankan setiap perintah satu per satu
                // Ini cara yang paling andal untuk memastikan semua tabel dibuat
                String[] individualStatements = schemaSql.split(";");
                for (String statement : individualStatements) {
                    if (statement != null && !statement.trim().isEmpty()) {
                        stmt.executeUpdate(statement);
                    }
                }
                
                System.out.println("Inisialisasi database berhasil.");
            }

        } catch (SQLException e) {
            System.err.println("Error SQL saat inisialisasi database: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Error umum saat inisialisasi database: " + e.getMessage());
            e.printStackTrace();
        }
    }
}