package org.example.controller;

import java.util.List;
import java.util.HashSet;
import java.util.Set;

import org.example.dao.KamarHotelDAO;
import org.example.model.KamarHotel;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class CustomerController {

    @FXML
    private VBox rootVBox, mainPage, hotelPage, travelPage, hotelDetailPage, customerServicePage, seatSelectionPage,
            historyPage, paymentPage, paymentSuccessPage;

    @FXML
    private Button cekStatusBtn; // Tombol trigger

    @FXML
    private StackPane rootStackPane;

    @FXML
    private HBox menuBox, cardBox;

    @FXML
    private ImageView hotelImg, travelImg;

    @FXML
    private Rectangle hotelLine, travelLine;

    @FXML
    private Button hotelButton, travelButton;

    @FXML
    private TextField hotelSearch, inputNama, inputTelepon;

    @FXML
    private GridPane hotelList, seatGrid;

    @FXML
    private HBox answerBox1;

    private KamarHotelDAO kamarHotelDb;

    private Set<Integer> selectedSeats = new HashSet<>();

    @FXML
    private Label hotelNameLabel;

    @FXML
    private Label orderSummaryLabel, orderDetailLabel, orderDateLabel, orderHourLabel, orderSeatLabel, orderNameLabel,
            orderPhoneLabel;

    @FXML
    private ComboBox<String> metodePembayaranComboBox;

    @FXML
    private StackPane cancelPopup;
    @FXML
    private Button btnCancelYes, btnCancelNo;

    @FXML
    private void toggleAnswer1() {
        boolean currentlyVisible = answerBox1.isVisible();
        answerBox1.setVisible(!currentlyVisible);
        answerBox1.setManaged(!currentlyVisible); // supaya layout otomatis ikut berubah
    }

    public void initialize() {
        kamarHotelDb = new KamarHotelDAO();
        loadHotelData(kamarHotelDb.getAllKamarHotels());
        rootVBox.widthProperty().addListener((obs, oldWidth, newWidth) -> {
            double width = newWidth.doubleValue();

            // Responsif untuk spacing header (opsional)
            if (width > 1000) {
                menuBox.setSpacing(25);
                cardBox.setPrefWidth(600);
                cardBox.setPrefHeight(500);
                hotelImg.setFitWidth(350);
                hotelImg.setFitHeight(350);
                travelImg.setFitWidth(350);
                travelImg.setFitHeight(350);
                hotelLine.setWidth(500);
                travelLine.setWidth(500);
                hotelButton.setPrefWidth(300);
                hotelButton.setPrefHeight(40);
                travelButton.setPrefWidth(300);
                travelButton.setPrefHeight(40);
            } else if (width > 700) {
                menuBox.setSpacing(15);
                cardBox.setPrefWidth(300);
                cardBox.setPrefHeight(200);
                hotelImg.setFitWidth(200);
                hotelImg.setFitHeight(200);
                travelImg.setFitWidth(200);
                travelImg.setFitHeight(200);
                hotelLine.setWidth(200);
                travelLine.setWidth(200);
                hotelButton.setPrefWidth(150);
                hotelButton.setPrefHeight(20);
                travelButton.setPrefWidth(150);
                travelButton.setPrefHeight(20);
            } else {
                menuBox.setSpacing(10);
            }
        });
        btnCancelYes.setOnAction(e -> {
            cancelPopup.setVisible(false);
            handleMainPage(); // navigasi ke halaman utama
        });

        btnCancelNo.setOnAction(e -> {
            cancelPopup.setVisible(false); // tutup pop-up
        });

        System.out.println("Mencoba memuat gambar tes...");
        try {
            Image testImage = new Image(getClass().getResource("/images/hotel_santika.png").toExternalForm());
            System.out.println("TES BERHASIL: hotel_santika.png ditemukan!");
        } catch (Exception e) {
            System.err.println("TES GAGAL: hotel_santika.png TIDAK ditemukan di path tersebut.");
            e.printStackTrace();
        }
    }

    public void loadHotelData(List<KamarHotel> daftarKamar) {
        hotelList.getChildren().clear(); // Reset
        hotelList.getColumnConstraints().clear();
        hotelList.setHgap(20);
        hotelList.setVgap(20);

        // daftarKamar = kamarHotelDb.getAllKamarHotels(); // Ambil data dari database

        int col = 0;
        int row = 0;

        for (KamarHotel kamar : daftarKamar) {
            VBox card = new VBox(10);
            card.setAlignment(Pos.TOP_CENTER);
            card.setPadding(new Insets(15));
            card.setPrefWidth(350);
            card.getStyleClass().add("hotel-card");

            // Gambar hotel
            ImageView image = new ImageView();
            image.setFitWidth(250);
            image.setFitHeight(250);
            String imagePath = kamar.getImageUrl();
            if (imagePath != null && !imagePath.trim().isEmpty()) {
                try {
                    image.setImage(new Image(getClass().getResource(imagePath).toExternalForm()));
                } catch (Exception e) {
                    System.err.println("Gagal memuat resource gambar: " + imagePath);
                }
            } else {
                System.out.println("Hotel '" + kamar.getName() + "' tidak memiliki path gambar.");
            }
            image.setPreserveRatio(false);
            image.setSmooth(true);
            image.setStyle("-fx-border-radius: 10; -fx-background-radius: 10;");
            Rectangle clip = new Rectangle(250, 250);
            clip.setArcWidth(50);
            clip.setArcHeight(50);
            image.setClip(clip);
            Rectangle border = new Rectangle(250, 250);
            border.setArcWidth(50);
            border.setArcHeight(50);
            border.setFill(Color.TRANSPARENT);
            border.setStroke(Color.CHARTREUSE);
            border.setStrokeWidth(4);
            StackPane stack = new StackPane(border, image);
            stack.setPadding(new Insets(5));

            // Nama hotel
            Label name = new Label(kamar.getName());
            name.setStyle("-fx-font-size: 24px; -fx-font-family: Raleway Medium ; -fx-text-fill: #005555;");

            // Baris lokasi dan rating
            HBox infoRow = new HBox(10);
            infoRow.setAlignment(Pos.CENTER);

            // Ikon lokasi
            ImageView locationIcon = new ImageView(
                    new Image(getClass().getResource("/images/location.png").toExternalForm()));
            locationIcon.setFitHeight(32);
            locationIcon.setFitWidth(28);

            Label locationLabel = new Label(kamar.getLocation());
            locationLabel.setStyle("-fx-font-size: 20px; -fx-font-family: Raleway Medium; -fx-text-fill: #005555;");

            // Ikon bintang
            ImageView starIcon = new ImageView(
                    new Image(getClass().getResource("/images/rating.png").toExternalForm()));
            starIcon.setFitHeight(36);
            starIcon.setFitWidth(36);

            Label ratingLabel = new Label(String.format("%.1f / 5", kamar.getRating()));
            ratingLabel.setStyle("-fx-font-size: 20px; -fx-font-family: Raleway Medium; -fx-text-fill: #005555;");

            infoRow.getChildren().addAll(locationIcon, locationLabel, starIcon, ratingLabel);

            // Tombol Telusuri
            Button telusuriBtn = new Button("Telusuri");
            telusuriBtn.getStyleClass().add("telusuri-button");
            telusuriBtn.setOnAction(e -> showHotelDetail(kamar));

            card.getChildren().addAll(image, name, infoRow, telusuriBtn);

            hotelList.add(card, col, row);

            col++;
            if (col == 3) {
                col = 0;
                row++;
            }
        }
        hotelList.setAlignment(Pos.TOP_CENTER);
        hotelList.setHgap(30);
        hotelList.setVgap(30);
        hotelList.setPadding(new Insets(20));
    }

    public void handleMainPage() {
        mainPage.setManaged(true);
        mainPage.setVisible(true);
        hotelPage.setManaged(false);
        hotelPage.setVisible(false);
        travelPage.setManaged(false);
        travelPage.setVisible(false);
        hotelDetailPage.setVisible(false);
        hotelDetailPage.setManaged(false);
        historyPage.setManaged(false);
        historyPage.setVisible(false);
        customerServicePage.setManaged(false);
        customerServicePage.setVisible(false);
        seatSelectionPage.setManaged(false);
        seatSelectionPage.setVisible(false);
        paymentPage.setManaged(false);
        paymentPage.setVisible(false);
        paymentSuccessPage.setManaged(false);
        paymentSuccessPage.setVisible(false);
    }

    public void handleHotelPage() {
        mainPage.setManaged(false);
        mainPage.setVisible(false);
        hotelPage.setManaged(true);
        hotelPage.setVisible(true);
        hotelDetailPage.setVisible(false);
        hotelDetailPage.setManaged(false);
        loadHotelData(kamarHotelDb.getAllKamarHotels());
    }

    public void handleTravelPage() {
        mainPage.setManaged(false);
        mainPage.setVisible(false);
        travelPage.setManaged(true);
        travelPage.setVisible(true);
    }

    public void handleHistoryPage() {
        hotelPage.setManaged(false);
        hotelPage.setVisible(false);
        travelPage.setManaged(false);
        travelPage.setVisible(false);
        hotelDetailPage.setVisible(false);
        hotelDetailPage.setManaged(false);

        mainPage.setManaged(false);
        mainPage.setVisible(false);

        customerServicePage.setManaged(false);
        customerServicePage.setVisible(false);

        historyPage.setManaged(true);
        historyPage.setVisible(true);

        seatSelectionPage.setManaged(false);
        seatSelectionPage.setVisible(false);
        paymentPage.setManaged(false);
        paymentPage.setVisible(false);
        paymentSuccessPage.setManaged(false);
        paymentSuccessPage.setVisible(false);
    }

    public void handleHotelSearch() {
        String searched = hotelSearch.getText();

        List<KamarHotel> filteredHotels = kamarHotelDb.searchHotelbyName(searched);
        loadHotelData(filteredHotels);

        if (!searched.isEmpty() && !searched.isBlank()) {
            System.out.println("Searched hotel with criteria: " + searched);
        }
    }

    private void showHotelDetail(KamarHotel hotel) {
        hotelNameLabel.setText(hotel.getName());

        // Tampilkan halaman detail
        hotelPage.setVisible(false);
        hotelPage.setManaged(false);
        hotelDetailPage.setVisible(true);
        hotelDetailPage.setManaged(true);
    }

    public void handleCustomerServicePage() {
        mainPage.setManaged(false);
        mainPage.setVisible(false);

        hotelPage.setManaged(false);
        hotelPage.setVisible(false);

        travelPage.setManaged(false);
        travelPage.setVisible(false);

        historyPage.setManaged(false);
        historyPage.setVisible(false);

        customerServicePage.setManaged(true);
        customerServicePage.setVisible(true);

        seatSelectionPage.setManaged(false);
        seatSelectionPage.setVisible(false);
        paymentPage.setManaged(false);
        paymentPage.setVisible(false);
        paymentSuccessPage.setManaged(false);
        paymentSuccessPage.setVisible(false);
    }

    public void handleSeatSelectionPage() {
        mainPage.setManaged(false);
        mainPage.setVisible(false);

        hotelPage.setManaged(false);
        hotelPage.setVisible(false);

        travelPage.setManaged(false);
        travelPage.setVisible(false);

        customerServicePage.setManaged(false);
        customerServicePage.setVisible(false);
        seatSelectionPage.setVisible(true);
        seatSelectionPage.setManaged(true);
        paymentSuccessPage.setManaged(false);
        paymentSuccessPage.setVisible(false);
        loadSeats();
    }

    private void loadSeats() {
        seatGrid.getChildren().clear();

        int seatNumber = 1;
        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 4; col++) {
                if (row == 0 && col == 3) {
                    Label driver = new Label("Sopir");
                    driver.getStyleClass().add("driver-seat");
                    seatGrid.add(driver, col, row);
                    continue;
                }
                if ((row == 0 && (col == 1 || col == 2)) || (row == 1 && col == 0)
                        || (col == 1 && (row == 2 || row == 3))) {
                    continue;
                }

                Button seatButton = new Button(String.format("%02d", seatNumber));
                seatButton.setMinSize(40, 40);
                seatButton.getStyleClass().add("seat-button");

                final int currentSeat = seatNumber;
                seatButton.setOnAction(e -> toggleSeat(seatButton, currentSeat));

                seatGrid.add(seatButton, col, row);
                seatNumber++;
            }
        }
    }

    private void toggleSeat(Button seatButton, int seatNumber) {
        if (selectedSeats.contains(seatNumber)) {
            selectedSeats.remove(seatNumber);
            seatButton.getStyleClass().remove("seat-selected");
        } else {
            selectedSeats.add(seatNumber);
            seatButton.getStyleClass().add("seat-selected");
        }
    }

    @FXML
    private void handleSubmitBooking() {
        String nama = inputNama.getText();
        String telepon = inputTelepon.getText();

        if (nama.isEmpty() || telepon.isEmpty() || selectedSeats.isEmpty()) {
            System.out.println("Lengkapi data dan pilih kursi!");
            return;
        }

        // Print ke konsol (opsional)
        System.out.println("Nama: " + nama);
        System.out.println("Telepon: " + telepon);
        System.out.println("Kursi dipilih: " + selectedSeats);

        // Sembunyikan halaman seat selection, tampilkan halaman pembayaran
        seatSelectionPage.setVisible(false);
        seatSelectionPage.setManaged(false);
        paymentPage.setVisible(true);
        paymentPage.setManaged(true);

        // Isi data ke halaman pembayaran
        orderSummaryLabel.setText("Order Billing Travel");
        orderDetailLabel.setText("Rute: Cibubur → Dipati Ukur");
        orderDateLabel.setText("Tanggal keberangkatan: 23 Mei 2025");
        orderHourLabel.setText("Jam Keberangkatan: 07.30");
        orderSeatLabel.setText("Kursi Dipilih: " + selectedSeats.toString());
        orderNameLabel.setText("Nama: " + nama);
        orderPhoneLabel.setText("Telepon: " + telepon);

        // Inisialisasi metode pembayaran (jika belum)
        if (metodePembayaranComboBox.getItems().isEmpty()) {
            metodePembayaranComboBox.getItems().addAll("Transfer Bank", "E-Wallet", "Kartu Kredit");
        }
        inputNama.clear();
        inputTelepon.clear();
        selectedSeats.clear();
        // Simpan ke database atau file bisa ditambahkan di sini

    }

    @FXML
    private void handleCancelBooking() {
        cancelPopup.setVisible(true);
    }

    @FXML
    private void handleCekStatusPembayaran() {
        // 1. Validasi: Pastikan pengguna sudah memilih metode pembayaran
        if (metodePembayaranComboBox.getValue() == null || metodePembayaranComboBox.getValue().isEmpty()) {
            // Tampilkan peringatan jika belum memilih
            // Untuk sekarang kita print ke konsol, nanti bisa diganti alert
            System.out.println("Peringatan: Harap pilih metode pembayaran terlebih dahulu!");

            // Opsional: Tampilkan Alert
            // Alert alert = new Alert(Alert.AlertType.WARNING);
            // alert.setTitle("Peringatan");
            // alert.setHeaderText(null);
            // alert.setContentText("Harap pilih metode pembayaran terlebih dahulu!");
            // alert.showAndWait();

            return; // Hentikan eksekusi jika validasi gagal
        }

        // 2. Jika validasi berhasil, lakukan transisi halaman
        System.out.println(
                "Metode pembayaran '" + metodePembayaranComboBox.getValue() + "' dipilih. Menampilkan halaman sukses.");

        // Sembunyikan halaman pembayaran
        paymentPage.setVisible(false);
        paymentPage.setManaged(false);

        // Tampilkan halaman sukses
        paymentSuccessPage.setVisible(true);
        paymentSuccessPage.setManaged(true);
    }

}