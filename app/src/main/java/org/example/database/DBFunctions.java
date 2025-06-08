package org.example.database;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.stream.Collectors;

public class DBFunctions {
    public Connection connect() {
        Connection connection = null;

        try {
            String url = "jdbc:sqlite:src/main/java/org/example/database/User.db";

            // Membuat koneksi ke database
            connection = DriverManager.getConnection(url);
            System.out.println("Koneksi berhasil!");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Koneksi gagal: " + e.getMessage());
        }
        return connection;
    }

    public void initializeDatabase() {
        String schemaPath = "/sql/schema.sql"; // Diawali / karena dari root classpath (resources)

        try (Connection conn = connect(); // Dapatkan koneksi baru
            Statement stmt = conn.createStatement()) {

            InputStream inputStream = DBFunctions.class.getResourceAsStream(schemaPath);
            if (inputStream == null) {
                System.err.println("Tidak dapat menemukan skrip skema: " + schemaPath);
                return;
            }

            // Baca seluruh isi file SQL menjadi satu String
            String schemaSql = new BufferedReader(
                    new InputStreamReader(inputStream, StandardCharsets.UTF_8))
                    .lines()
                    .collect(Collectors.joining("\n"));


            String[] individualStatements = schemaSql.split(";");

            for (String statement : individualStatements) {
                String cleanedStatement = statement.trim();
                if (!cleanedStatement.isEmpty()) {
                    System.out.println("Menjalankan: " + cleanedStatement);
                    stmt.executeUpdate(cleanedStatement);
                }
            }
            System.out.println("Inisialisasi database berhasil (tabel dibuat jika belum ada).");

        } catch (SQLException e) {
            System.err.println("Error saat inisialisasi database: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) { // Tangkap exception umum lainnya jika ada masalah I/O
            System.err.println("Error saat membaca skrip skema: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public boolean addUser(String username, String password) {
        // Implementasi untuk menambahkan user ke database
        // Pastikan untuk menggunakan prepared statements untuk menghindari SQL injection
        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {

            String sql = "INSERT INTO users (username, password) VALUES ('" + username + "', '" + password + "')";
            stmt.executeUpdate(sql);
            System.out.println("User berhasil ditambahkan: " + username);
            return true;

        } catch (SQLException e) {
            System.err.println("Error saat menambahkan user: " + e.getMessage());
            return false;
        }
    }

    public boolean validateUser(String username, String password) {
        // Implementasi untuk memvalidasi user
        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {

            String sql = "SELECT * FROM users WHERE username = '" + username + "' AND password = '" + password + "'";
            var rs = stmt.executeQuery(sql);
            boolean isValid = rs.next(); // Jika ada hasil, berarti user valid
            rs.close();
            return isValid;

        } catch (SQLException e) {
            System.err.println("Error saat memvalidasi user: " + e.getMessage());
            return false;
        }
    }

    public void updateUserBio(String username, String nama, String telepon, String email) {
        // Implementasi untuk memperbarui biodata user
        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {

            String sql = "UPDATE users SET name = '" + nama + "', nomor_hp = '" + telepon + "', email = '" + email + "' WHERE username = '" + username + "'";
            stmt.executeUpdate(sql);
            System.out.println("Biodata user berhasil diperbarui: " + username);

        } catch (SQLException e) {
            System.err.println("Error saat memperbarui biodata user: " + e.getMessage());
        }
    }

}