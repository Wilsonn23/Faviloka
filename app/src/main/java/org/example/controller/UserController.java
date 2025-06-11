package org.example.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import org.example.database.DBFunctions;
import org.example.dao.UserDAO;

import java.io.IOException;
import java.io.InputStream;

public class UserController {
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private ImageView imageView, userIcon, userbioIcon, passIcon, phoneIcon, emailIcon;
    @FXML private Pane imageContainer;
    @FXML private Button registerButton, biodataButton, loginButton;
    @FXML private Hyperlink loginLink;
    @FXML private VBox biodataForm;
    @FXML private VBox registerForm, loginForm;
    @FXML private TextField namaField;
    @FXML private TextField teleponField;
    @FXML private TextField emailField;

    private UserDAO userDb;
    private String currentUsername;


    @FXML
    public void initialize() {
        loadImages();
        userDb = new UserDAO();
    }

    private void loadImages() {
        try {
            // Load image
            InputStream is = getClass().getResourceAsStream("/images/logres.png");
            Font.loadFont(getClass().getResourceAsStream("/fonts/Raleway-SemiBold.ttf"), 14);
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
            if (userbioIcon != null) {
                Image userImg = new Image(getClass().getResource("/images/user_icon.png").toExternalForm());
                userbioIcon.setImage(userImg);
            }
            if (phoneIcon != null) {
                Image phoneImg = new Image(getClass().getResource("/images/phone_icon.png").toExternalForm());
                phoneIcon.setImage(phoneImg);
            }
            if (emailIcon != null) {
                Image emailImg = new Image(getClass().getResource("/images/email_icon.png").toExternalForm());
                emailIcon.setImage(emailImg);
            }
        } catch (Exception e) {
            System.err.println("ERROR loading image: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    public void handleRegister() {
        String username = usernameField.getText();
        String password = passwordField.getText();
        if (username.isEmpty() || password.isEmpty()) {
            showAlert("Error", "Username dan password harus diisi");
            return;
        }
        
        System.out.println("Register success: " + username);
        String passwordToStore = password;
        boolean isSuccess = userDb.addUser(username, passwordToStore); // Simpan user ke database
        if (isSuccess) {
            this.currentUsername = username;
            registerForm.setVisible(false);
            registerForm.setManaged(false);

            biodataForm.setVisible(true);
            biodataForm.setManaged(true);
        } else {
            showAlert( "Registrasi Gagal", "Username '" + username + "' sudah digunakan. Silakan coba username lain.");
            usernameField.clear();
        }
    }

    @FXML
    public void handleSubmitBiodata() {
        String nama = namaField.getText();
        String telepon = teleponField.getText();
        String email = emailField.getText();

        if (nama.isEmpty() || telepon.isEmpty() || email.isEmpty()) {
            showAlert("Error", "Semua field biodata harus diisi");
            return;
        }

        userDb.updateUserBio(this.currentUsername, nama, telepon, email);
        this.currentUsername = null; // Update username jika diperlukan

        System.out.println("Biodata disimpan:");
        System.out.println("Nama: " + nama);
        System.out.println("Telepon: " + telepon);
        System.out.println("Email: " + email);

        showAlert("Sukses", "Data berhasil disimpan!");
        // Tambahkan logika simpan ke database adi sini bila diperlukan
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/loginView.fxml"));
            Parent loginRoot = loader.load();
            Scene loginScene = new Scene(loginRoot);
            
            Stage stage = (Stage) biodataButton.getScene().getWindow();
            stage.setScene(loginScene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void handleToLogin() throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/LoginView.fxml"));
        Stage stage = (Stage) loginLink.getScene().getWindow();
        stage.setScene(new Scene(root));
    }

    @FXML
    public void handleLogin() throws IOException {
        String username = usernameField.getText();
        String password = passwordField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            showAlert("Error", "Username dan password harus diisi");
            return;
        }

        Boolean isValid = userDb.validateUser(username, password);
        if (!isValid) {
            showAlert("Login Gagal", "Username atau password salah");
            return;
        }

        System.out.println("Login berhasil untuk user: " + username);

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/CustomerView.fxml"));
            Parent mainpageRoot = loader.load();
            Scene mainpageScene = new Scene(mainpageRoot);
            
            CustomerController controller = loader.getController();

            Stage stage = (Stage) loginButton.getScene().getWindow();
            stage.setScene(mainpageScene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}