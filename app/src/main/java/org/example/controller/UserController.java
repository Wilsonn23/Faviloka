package org.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class UserController {
    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private ImageView imageView;

    @FXML
    public void initialize() {
        Image image = new Image(getClass().getResourceAsStream("/images/logres.png"));
        imageView.setImage(image);
    }

    public void handleRegister() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        System.out.println("Register clicked: " + username + " / " + password);
        // Bisa tambahkan validasi atau simpan ke DB nanti
    }

    public void handleLogin() {
        System.out.println("Navigasi ke login page...");
        // Nanti bisa ganti ke halaman login
    }
}

