package org.example; // Pastikan package ini sesuai dengan lokasi file Anda

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        // 1. Buat elemen UI (Label)
        Label helloLabel = new Label("Hello, JavaFX World!");

        // 2. Buat layout dan tambahkan label ke dalamnya
        // StackPane adalah layout sederhana yang menumpuk elemen di tengah
        StackPane root = new StackPane();
        root.getChildren().add(helloLabel);

        // 3. Buat Scene dengan layout sebagai root node
        // Ukuran window bisa disesuaikan (misalnya, 350x200 piksel)
        Scene scene = new Scene(root, 350, 200);

        // 4. Atur judul window (Stage)
        primaryStage.setTitle("JavaFX Hello World App");

        // 5. Atur Scene ke Stage
        primaryStage.setScene(scene);

        // 6. Tampilkan Stage (window)
        primaryStage.show();
    }

    public static void main(String[] args) {
        // Metode ini akan memanggil metode start() untuk meluncurkan aplikasi JavaFX
        launch(args);
    }
}
