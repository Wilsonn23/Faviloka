package org.example; // Pastikan package ini sesuai dengan lokasi file Anda

import org.example.database.DBFunctions; // Import kelas DBFunctions yang telah dibuat

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    @Override

    public void init() throws Exception {
        System.out.println("Menginisialisasi database...");
        DBFunctions dbFunctions = new DBFunctions();
        dbFunctions.initializeDatabase();
        System.out.println("Inisialisasi database selesai.");
    }

    public void start(Stage stage) throws Exception {
        DBFunctions dbFunctions = new DBFunctions();
        dbFunctions.connect(); // Memanggil fungsi connect untuk menghubungkan ke database
        Parent root = FXMLLoader.load(getClass().getResource("/view/RegisterView.fxml"));
        Scene scene = new Scene(root, 1000, 600);
        stage.setTitle("Register Page");
        stage.setScene(scene);
        stage.setMinWidth(800);
        stage.setMinHeight(600);
        stage.setTitle("Register Page");
        stage.setResizable(true);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);

    }
}
