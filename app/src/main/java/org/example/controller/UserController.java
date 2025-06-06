package org.example.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import org.example.database.DBFunctions;

import java.io.IOException;

public class UserController {
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private ImageView imageView, userIcon, passIcon;
    @FXML private Button registerButton;
    @FXML private Hyperlink loginLink;

    private DBFunctions db;


    @FXML
    public void initialize() {
        loadImages();
        db = new DBFunctions();
    }

    private void loadImages() {
        try {
            Image bgImage = new Image(getClass().getResourceAsStream("/images/logres.png"));
            imageView.setImage(bgImage);
            
            userIcon.setImage(new Image(getClass().getResourceAsStream("/images/user_icon.png")));
            passIcon.setImage(new Image(getClass().getResourceAsStream("/images/lock_icon.png")));
        } catch (Exception e) {
            System.err.println("Error loading images: " + e.getMessage());
        }
    }

    @FXML
    public void handleRegister() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        
    
        // Validasi dan logika registrasi
        if (username.isEmpty() || password.isEmpty()) {
            showAlert("Error", "Username dan password harus diisi");
            return;
        }
        
        System.out.println("Register success: " + username);
        String passwordToStore = password;
        boolean isSuccess = db.addUser(username, passwordToStore); // Simpan user ke database
        if (isSuccess) {
            usernameField.clear();
            passwordField.clear();
        } else {
            showAlert( "Registrasi Gagal", "Username '" + username + "' sudah digunakan. Silakan coba username lain.");
            usernameField.clear();
    }
    }

    @FXML
    public void handleLogin() throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/LoginView.fxml"));
        Stage stage = (Stage) loginLink.getScene().getWindow();
        stage.setScene(new Scene(root));
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}