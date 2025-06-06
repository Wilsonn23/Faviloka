package org.example.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;
import java.io.InputStream;

public class UserController {
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private ImageView imageView, userIcon, passIcon;
    @FXML private Pane imageContainer;
    @FXML private Button registerButton;
    @FXML private Hyperlink loginLink;

    @FXML
    public void initialize() {
        try {
            // Load image
            InputStream is = getClass().getResourceAsStream("/images/logres.png");
            if (is == null) {
                System.err.println("ERROR: Image file not found!");
                return;
            }
            
            Image image = new Image(is);
            imageView.setImage(image);
            imageView.setPreserveRatio(false);
            imageView.setSmooth(true);
            
            // Manual binding jika expression binding tidak work
            imageView.fitWidthProperty().bind(imageContainer.widthProperty());
            imageView.fitHeightProperty().bind(imageContainer.heightProperty());
            userIcon.setImage(new Image(getClass().getResourceAsStream("/images/user_icon.png")));
            passIcon.setImage(new Image(getClass().getResourceAsStream("/images/lock_icon.png")));
        } catch (Exception e) {
            System.err.println("ERROR loading image: " + e.getMessage());
            e.printStackTrace();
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
        // Tambahkan logika penyimpanan ke database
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