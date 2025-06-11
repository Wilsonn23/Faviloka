package org.example.dao; // Buat package baru bernama 'dao' agar lebih rapi

import org.example.database.DBFunctions;
import java.sql.*;

public class UserDAO {
    
    public boolean addUser(String username, String password) {
        String sql = "INSERT INTO users(username, password) VALUES(?, ?)";
        try (Connection conn = DBFunctions.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error di addUser: " + e.getMessage());
            return false;
        }
    }

    public boolean validateUser(String username, String password) {
        try (Connection conn = DBFunctions.connect();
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
        try (Connection conn = DBFunctions.connect();
             Statement stmt = conn.createStatement()) {

            String sql = "UPDATE users SET name = '" + nama + "', nomor_hp = '" + telepon + "', email = '" + email + "' WHERE username = '" + username + "'";
            stmt.executeUpdate(sql);
            System.out.println("Biodata user berhasil diperbarui: " + username);

        } catch (SQLException e) {
            System.err.println("Error saat memperbarui biodata user: " + e.getMessage());
        }
    }
}