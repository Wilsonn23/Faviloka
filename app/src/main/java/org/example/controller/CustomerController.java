package org.example.controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;


import org.example.dao.KamarHotelDAO;
import org.example.model.KamarHotel;
import org.example.model.Travel;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class CustomerController {
    @FXML
    private TextField originField, destField;
    @FXML
    private VBox travelList;
    @FXML
    private Label travelInfoLabel;

    @FXML
    private Label orderPriceLabel; // <-- Tambahkan orderPriceLabel

    @FXML
    private Label labelPricePerSeat;

    @FXML
    private Label labelTravelName;
    @FXML
    private Label labelOrigin;
    @FXML
    private Label labelDepartTime;
    @FXML
    private Label labelDestination;
    @FXML
    private Label labelArriveTime;
    @FXML
    private Label labelPrice;
    @FXML
    private Label labelRouteTitle;
    @FXML
    private Label labelDatetimeTitle;

    @FXML
    private HBox menuBox, cardBox, thumbnailContainer, answerBox1;

    @FXML
    private VBox rootVBox, mainPage, hotelPage, travelPage, hotelDetailPage, customerServicePage, seatSelectionPage,
            historyPage, paymentPage, paymentHotelPage, paymentSuccessPage;

    @FXML
    private StackPane rootStackPane, cancelPopup, hotelBookingDate, filterPopup, travelFilterPopup;

    @FXML
    private ImageView hotelImg, travelImg, hotelImageView, mainImageView;

    @FXML
    private Rectangle hotelLine, travelLine;

    @FXML
    private Button hotelButton, travelButton, prevImageBtn, nextImageBtn, cekStatusBtn, cekStatusHotelBtn, btnCancelYes,
            btnCancelNo, btnBookYes, btnBookNo;

    @FXML
    private TextField hotelSearch, inputNama, inputTelepon, travelNameFilterField;

    @FXML
    private GridPane hotelList, facilityBox, seatGrid;

    @FXML
    private Label hotelNameLabel, hotelLocationLabel, hotelRatingLabel, startingPriceLabel, orderSummaryLabel,
            orderDetailLabel, orderDateLabel, orderHourLabel, orderSeatLabel, orderNameLabel,
            orderPhoneLabel, hotelSummaryLabel, hotelPriceLabel, hotelBillingNameLabel, hotelAddressLabel,
            hotelRoomtypeLabel, hotelRoomnumberLabel;
    @FXML
    private FlowPane roomListContainer, kamarContainer;

    @FXML
    private ScrollPane hotelDetailScroll;

    @FXML
    private DatePicker checkInDatePicker, checkOutDatePicker;

    @FXML
    private ComboBox<String> kotaComboBox, minHargaComboBox, maxHargaComboBox, minHargaTravelComboBox,
            maxHargaTravelComboBox;
    @FXML
    private ComboBox<Integer> ratingComboBox;
    @FXML
    private Button showFilterBtn, simpanFilterBtn, showTravelFilterBtn, simpanTravelFilterBtn;

    private List<String> imageUrls;
    private int currentImageIndex = 0;
    private KamarHotelDAO kamarHotelDb;

    private KamarHotel selectedHotel;
    private KamarHotel.Room selectedRoom;


    // private Set<Integer> selectedSeats = new HashSet<>();

    private List<Travel> allTravels = new ArrayList<>();

    private Travel selectedTravel; // <--- ini untuk menyimpan travel yang sedang dipilih

    @FXML
    private ComboBox<String> metodePembayaranComboBox, metodePembayaranHotelComboBox;

    @FXML
    private void toggleAnswer1() {
        boolean currentlyVisible = answerBox1.isVisible();
        answerBox1.setVisible(!currentlyVisible);
        answerBox1.setManaged(!currentlyVisible); // supaya layout otomatis ikut berubah
    }

    public void initialize() {
        kamarHotelDb = new KamarHotelDAO();
        kamarHotelDb.seedData(); // Memastikan data hotel sudah ada
        loadHotelData(kamarHotelDb.getAllKamarHotels()); // Memuat data hotel ke tampilan
        seedTravelData();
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
        // Isi opsi untuk filter
        kotaComboBox.getItems().addAll("Jakarta", "Bandung", "Yogyakarta");
        ratingComboBox.getItems().addAll(1, 2, 3, 4, 5);

        String[] hargaOptions = { "0", "1.000.000", "2.000.000", "3.000.000", "4.000.000", "5.000.000", "6.000.000",
                "7.000.000",
                "8.000.000", "9.000.000", "10.000.000" };
        minHargaComboBox.getItems().addAll(hargaOptions);
        maxHargaComboBox.getItems().addAll(hargaOptions);

        String[] hargaTravelOptions = { "0", "50.000", "100.000", "125.000", "150.000", "175.000", "200.000", "250.000",
                "300.000", "350.000", "400.000", "450.000", "500.000" };
        minHargaTravelComboBox.getItems().addAll(hargaTravelOptions);
        maxHargaTravelComboBox.getItems().addAll(hargaTravelOptions);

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

    private void loadHotelDescription(KamarHotel hotel) {
        this.selectedHotel = hotel;
        hotelNameLabel.setText(hotel.getName());
        hotelLocationLabel.setText(hotel.getLocation());
        hotelRatingLabel.setText(String.format("%.1f / 5", hotel.getRating()));

        // Gambar utama (carousel)
        currentImageIndex = 0;
        imageUrls = hotel.getImageUrls(); // Simpan global kalau pakai ← →
        updateMainImage();

        // Thumbnail gambar hotel
        thumbnailContainer.getChildren().clear();
        for (String img : imageUrls) {
            ImageView iv = new ImageView(new Image(img));
            iv.setFitWidth(140);
            iv.setFitHeight(80);
            iv.setOnMouseClicked(e -> {
                currentImageIndex = imageUrls.indexOf(img);
                updateMainImage();
            });
            thumbnailContainer.getChildren().add(iv);
        }

        // Fasilitas (konstan untuk dummy)
        facilityBox.getChildren().clear();
        addFacility("Free Wifi", "wifi.png", 0);
        addFacility("Swimming Pool", "pool.png", 1);
        addFacility("Restaurant", "restaurant.png", 2);
        addFacility("24-Hour Front Desk", "frontdesk.png", 3);

        // Daftar kamar
        kamarContainer.getChildren().clear();
        int minPrice = Integer.MAX_VALUE;

        for (KamarHotel.Room room : hotel.getRooms()) {
            VBox card = new VBox(5);
            card.setStyle(
                    "-fx-background-color: white; -fx-padding: 10; -fx-border-radius: 12; -fx-background-radius: 12; -fx-border-color: teal;");
            card.setAlignment(Pos.CENTER);

            System.out.println("Mencoba memuat gambar untuk kamar '" + room.getName() + "' dari URL: " + room.getImageUrl());

            ImageView img = new ImageView(new Image(room.getImageUrl()));
            img.setFitWidth(240);
            img.setFitHeight(160);

            Label roomName = new Label(room.getName());
            Label price = new Label(String.format("Rp%,d", room.getPrice()));
            price.getStyleClass().add("-fx-text-fill: teal;");

            Button bookBtn = new Button("Book");
            bookBtn.getStyleClass().add("search-button");
            bookBtn.setOnAction(e -> {
                handleHotelDate();
                this.selectedRoom = room;
            });

            card.getChildren().addAll(img, roomName, price, bookBtn);
            kamarContainer.getChildren().add(card);

            if (room.getPrice() < minPrice) {
                minPrice = room.getPrice();
            }
        }
        kamarContainer.setAlignment(Pos.TOP_CENTER);
        // Harga termurah
        startingPriceLabel.setText("Price starts from Rp" + String.format("%,d", minPrice));
    }

    @FXML
    private void handlePrevImage() {
        if (imageUrls == null || imageUrls.isEmpty()) return;

        currentImageIndex--;
        if (currentImageIndex < 0) {
            currentImageIndex = imageUrls.size() - 1;
        }
        updateMainImage();
    }

    @FXML
    private void handleNextImage() {
        if (imageUrls == null || imageUrls.isEmpty())
            return;

        currentImageIndex++;
        if (currentImageIndex >= imageUrls.size()) {
            currentImageIndex = 0;
        }
        updateMainImage();
    }

    private void updateMainImage() {
        if (imageUrls != null && !imageUrls.isEmpty()) {
            try {
                String imagePath = imageUrls.get(currentImageIndex);
                Image image = new Image(imagePath); // LANGSUNG GUNAKAN URL YANG SUDAH JADI
                mainImageView.setImage(image);
                mainImageView.setFitHeight(450);
                mainImageView.setFitWidth(600);

            } catch (Exception e) {
                System.err.println("Gagal memuat gambar utama dari URL: " + imageUrls.get(currentImageIndex));
                e.printStackTrace(); // Tambahkan ini untuk melihat detail error saat debugging
                mainImageView.setImage(null); 
            }
        } else {
            mainImageView.setImage(null); 
            System.out.println("Tidak ada gambar yang tersedia untuk ditampilkan.");
        }
    }

    @FXML
    private void goLeft() {
        currentImageIndex = (currentImageIndex - 1 + imageUrls.size()) % imageUrls.size();
        updateMainImage();
    }

    @FXML
    private void goRight() {
        currentImageIndex = (currentImageIndex + 1) % imageUrls.size();
        updateMainImage();
    }

    private void addFacility(String name, String iconFile, int index) {
        VBox box = new VBox(5);
        box.setAlignment(Pos.CENTER_LEFT);
        ImageView icon = new ImageView(new Image(getClass().getResourceAsStream("/images/" + iconFile)));
        icon.setFitWidth(40);
        icon.setFitHeight(40);
        Label label = new Label(name);

        box.getChildren().addAll(icon, label);

        int row = index / 2;
        int col = index % 2;
        ((GridPane) facilityBox).add(box, col, row);
    }

    // private List<KamarHotel> getDummyKamarHotels() {
    //     return List.of(
    //         new KamarHotel(
    //             "Arion Hotel Suites", 5.0, "Jakarta",
    //             getClass().getResource("/images/logres.png").toExternalForm(),
    //             List.of(
    //                 getClass().getResource("/images/hotel_images/arion1.png").toExternalForm(),
    //                 getClass().getResource("/images/hotel_images/arion2.png").toExternalForm(),
    //                 getClass().getResource("/images/hotel_images/arion3.png").toExternalForm(),
    //                 getClass().getResource("/images/hotel_images/arion4.png").toExternalForm()
    //             ),
    //             List.of(
    //                 new KamarHotel.Room("Suites Room", 2500000, getClass().getResource("/images/hotel_images/arionR1.png").toExternalForm()),
    //                 new KamarHotel.Room("Standard Room", 1000000, getClass().getResource("/images/hotel_images/arionR3.png").toExternalForm()),
    //                 new KamarHotel.Room("Deluxe Room", 2000000, getClass().getResource("/images/hotel_images/arionR2.png").toExternalForm())
    //             )
    //         ),
    //         new KamarHotel(
    //             "Hotel Santika", 4.5, "Yogyakarta",
    //             getClass().getResource("/images/logres.png").toExternalForm(),
    //             List.of(
    //                 getClass().getResource("/images/hotel_images/arion1.png").toExternalForm(),
    //                 getClass().getResource("/images/hotel_images/arion2.png").toExternalForm()
    //             ),
    //             List.of(
    //                 new KamarHotel.Room("Superior Room", 800000, getClass().getResource("/images/hotel_images/arionR1.png").toExternalForm()),
    //                 new KamarHotel.Room("Executive Room", 1200000, getClass().getResource("/images/hotel_images/arionR2.png").toExternalForm())
    //             )
    //         ),
    //         new KamarHotel(
    //             "Hotel Bumi Asri", 4.7, "Bandung",
    //             getClass().getResource("/images/logres.png").toExternalForm(),
    //             List.of(
    //                 getClass().getResource("/images/hotel_images/arion3.png").toExternalForm(),
    //                 getClass().getResource("/images/hotel_images/arion4.png").toExternalForm()
    //             ),
    //             List.of(
    //                 new KamarHotel.Room("Standard Room", 950000, getClass().getResource("/images/hotel_images/arionR3.png").toExternalForm()),
    //                 new KamarHotel.Room("Family Room", 1800000, getClass().getResource("/images/hotel_images/arionR2.png").toExternalForm())
    //             )
    //         ),
    //         new KamarHotel(
    //             "Hotel Nirwana Indah", 4.6, "Surabaya",
    //             getClass().getResource("/images/logres.png").toExternalForm(),
    //             List.of(
    //                 getClass().getResource("/images/hotel_images/arion2.png").toExternalForm(),
    //                 getClass().getResource("/images/hotel_images/arion3.png").toExternalForm()
    //             ),
    //             List.of(
    //                 new KamarHotel.Room("Deluxe Twin", 1100000, getClass().getResource("/images/hotel_images/arionR2.png").toExternalForm()),
    //                 new KamarHotel.Room("Junior Suite", 1900000, getClass().getResource("/images/hotel_images/arionR1.png").toExternalForm())
    //             )
    //         ),
    //         new KamarHotel(
    //             "Hotel Grand Merdeka", 4.9, "Semarang",
    //             getClass().getResource("/images/logres.png").toExternalForm(),
    //             List.of(
    //                 getClass().getResource("/images/hotel_images/arion1.png").toExternalForm(),
    //                 getClass().getResource("/images/hotel_images/arion4.png").toExternalForm()
    //             ),
    //             List.of(
    //                 new KamarHotel.Room("Royal Suite", 3000000, getClass().getResource("/images/hotel_images/arionR1.png").toExternalForm()),
    //                 new KamarHotel.Room("Deluxe Room", 1700000, getClass().getResource("/images/hotel_images/arionR2.png").toExternalForm()),
    //                 new KamarHotel.Room("Standard Room", 950000, getClass().getResource("/images/hotel_images/arionR3.png").toExternalForm())
    //             )
    //         )
    //     );
    // }

    public void handleMainPage() {
        mainPage.setManaged(true);
        mainPage.setVisible(true);
        hotelPage.setManaged(false);
        hotelPage.setVisible(false);
        travelPage.setManaged(false);
        travelPage.setVisible(false);
        hotelDetailPage.setVisible(false);
        hotelDetailPage.setManaged(false);
        hotelDetailScroll.setVisible(false);
        hotelDetailScroll.setManaged(false);
        historyPage.setManaged(false);
        historyPage.setVisible(false);
        customerServicePage.setManaged(false);
        customerServicePage.setVisible(false);
        seatSelectionPage.setManaged(false);
        seatSelectionPage.setVisible(false);

        paymentPage.setManaged(false);
        paymentPage.setVisible(false);
        paymentHotelPage.setVisible(false);
        paymentHotelPage.setManaged(false);
        paymentSuccessPage.setManaged(false);
        paymentSuccessPage.setVisible(false);
        travelFilterPopup.setVisible(false);
    }

    public void handleHotelPage() {
        mainPage.setManaged(false);
        mainPage.setVisible(false);
        hotelPage.setManaged(true);
        hotelPage.setVisible(true);
        hotelDetailPage.setVisible(false);
        hotelDetailPage.setManaged(false);
        hotelDetailScroll.setVisible(false);
        hotelDetailScroll.setManaged(false);
        travelFilterPopup.setVisible(false); 
        loadHotelData(kamarHotelDb.getAllKamarHotels());

    }

    public void handleTravelPage() {
        loadTravelData(allTravels);
        originField.clear();
        destField.clear();

        mainPage.setManaged(false);
        mainPage.setVisible(false);
        travelPage.setManaged(true);
        travelPage.setVisible(true);
        seatSelectionPage.setManaged(false);
        seatSelectionPage.setVisible(false);
        travelFilterPopup.setVisible(false);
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

        seatSelectionPage.setManaged(false);
        seatSelectionPage.setVisible(false);

        historyPage.setManaged(true);
        historyPage.setVisible(true);
        seatSelectionPage.setManaged(false);
        seatSelectionPage.setVisible(false);
        paymentPage.setManaged(false);
        paymentPage.setVisible(false);
        paymentHotelPage.setVisible(false);
        paymentHotelPage.setManaged(false);
        paymentSuccessPage.setManaged(false);
        paymentSuccessPage.setVisible(false);
        travelFilterPopup.setVisible(false);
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
        loadHotelDescription(hotel);
        hotelPage.setVisible(false);
        hotelPage.setManaged(false);
        hotelDetailPage.setVisible(true);
        hotelDetailPage.setManaged(true);
        hotelDetailScroll.setVisible(true);
        hotelDetailScroll.setManaged(true);
        btnBookYes.setOnAction(e -> {
            LocalDate checkin = checkInDatePicker.getValue();
            LocalDate checkout = checkOutDatePicker.getValue();

            if (checkin == null || checkout == null) {
                System.out.println("Tanggal check-in dan check-out harus diisi.");
                return;
            }

            if (!checkout.isAfter(checkin)) {
                System.out.println("Tanggal check-out harus lebih besar dari tanggal check-in.");
                return;
            }

            hotelBookingDate.setVisible(false);

            long totalDays = ChronoUnit.DAYS.between(checkin, checkout);
            if (totalDays == 0)
                totalDays = 1;

            if (selectedRoom == null || selectedHotel == null) {
                System.out.println("Hotel atau kamar belum dipilih.");
                return;
            }

            int totalPrice = (int) (selectedRoom.getPrice() * totalDays);

            hotelSummaryLabel.setText("Order Billing Hotel");
            hotelPriceLabel.setText("Total Price: Rp. " + String.format("%,d", totalPrice));
            hotelBillingNameLabel.setText("Nama Hotel: " + selectedHotel.getName());
            hotelAddressLabel.setText("Alamat Hotel: " + selectedHotel.getLocation());
            hotelRoomtypeLabel.setText("Tipe Kamar: " + selectedRoom.getName());
            hotelRoomnumberLabel.setText("No. Kamar: " + (new Random().nextInt(100) + 1));

            checkInDatePicker.setValue(null);
            checkOutDatePicker.setValue(null);

            handleHotelBooking();
        });

        btnBookNo.setOnAction(e -> {
            hotelBookingDate.setVisible(false);
            checkInDatePicker.setValue(null);
            checkOutDatePicker.setValue(null);
        });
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
        paymentHotelPage.setVisible(false);
        paymentHotelPage.setManaged(false);
        paymentSuccessPage.setManaged(false);
        paymentSuccessPage.setVisible(false);
        travelFilterPopup.setVisible(false);
    }

    public void handleSeatSelectionPage() {
        if (selectedTravel != null) {
            selectedTravel.getSelectedSeats().clear();
        }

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

        // Update informasi berdasarkan travel yang dipilih
        if (selectedTravel != null) {
            labelTravelName.setText(selectedTravel.getProvider());
            labelOrigin.setText("⬆ " + selectedTravel.getOrigin());
            labelDepartTime.setText(selectedTravel.getDepartTime().toString());
            labelDestination.setText("⬇ " + selectedTravel.getDestination());
            labelArriveTime.setText(selectedTravel.getArriveTime().toString());
            int hargaSatuan = selectedTravel.getPrice();

            // Total harga = harga per kursi x jumlah kursi yang dipilih (0 di awal)
            labelPrice.setText(String.format("Total Harga: Rp. %,d", selectedTravel.getPrice()));
            labelPricePerSeat.setText(String.format("Harga per Kursi: Rp %,d", hargaSatuan));
            updateTotalPrice();
            // Judul bagian atas
            labelRouteTitle.setText(selectedTravel.getOrigin() + " → " + selectedTravel.getDestination());
            labelDatetimeTitle.setText(
                    selectedTravel.getDate()
                            .format(DateTimeFormatter.ofPattern("EEEE, dd MMMM yyyy", new Locale("id"))));
        }
        paymentSuccessPage.setManaged(false);
        paymentSuccessPage.setVisible(false);
        loadSeats();
    }

    private void loadSeats() {
        seatGrid.getChildren().clear();

        int seatNumber = 1;
        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 4; col++) {
                // ... (logika untuk sopir dan spasi kosong) ...
                if (row == 0 && col == 3) {
                    Label driverLabel = new Label("S");

                    // Beri style class agar bisa diatur di CSS
                    driverLabel.getStyleClass().add("driver-seat");

                    // Pastikan ukurannya konsisten dengan tombol kursi
                    driverLabel.setMinSize(40, 40);
                    driverLabel.setPrefSize(40, 40); // Ukuran preferensi
                    driverLabel.setMaxSize(40, 40); // Ukuran Maksimal

                    // Tambahkan label ini ke grid di posisi yang benar
                    seatGrid.add(driverLabel, col, row);

                    // Lanjutkan ke iterasi berikutnya, jangan buat tombol kursi biasa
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

                // --- MULAI PERUBAHAN ---
                // Periksa apakah kursi sudah di-booking
                if (selectedTravel != null && selectedTravel.getBookedSeats().contains(currentSeat)) {
                    seatButton.getStyleClass().add("seat-booked"); // Tambah style untuk warna abu-abu
                    seatButton.setDisable(true); // Nonaktifkan tombol
                } else {
                    // Jika tidak di-booking, tambahkan fungsi untuk memilih
                    seatButton.setOnAction(e -> toggleSeat(seatButton, currentSeat));

                    // Jika kursi ini sedang dalam proses seleksi oleh user saat ini
                    if (selectedTravel != null && selectedTravel.getSelectedSeats().contains(currentSeat)) {
                        seatButton.getStyleClass().add("seat-selected");
                    }
                }
                // --- AKHIR PERUBAHAN ---

                seatGrid.add(seatButton, col, row);
                seatNumber++;
            }
        }
    }

    private void toggleSeat(Button seatButton, int seatNumber) {
        if (selectedTravel == null)
            return;

        // Cek sekali lagi jika kursi sudah di-booking
        if (selectedTravel.getBookedSeats().contains(seatNumber)) {
            System.out.println("Kursi " + seatNumber + " sudah ditempati.");
            return;
        }

        selectedTravel.toggleSeat(seatNumber); //

        if (selectedTravel.getSelectedSeats().contains(seatNumber)) {
            seatButton.getStyleClass().add("seat-selected");
        } else {
            seatButton.getStyleClass().remove("seat-selected");
        }
        updateTotalPrice();
    }

    // CustomerController.java

    @FXML
    private void handleSubmitBooking() {
        String nama = inputNama.getText();
        String telepon = inputTelepon.getText();
        // Pastikan selectedTravel tidak null
        if (selectedTravel == null) {
            System.out.println("Error: Tidak ada travel yang dipilih.");
            return;
        }
        if (nama.isEmpty() || telepon.isEmpty() || selectedTravel.getSelectedSeats().isEmpty()) {
            System.out.println("Lengkapi data dan pilih kursi!");
            return;
        }

        // Print ke konsol (opsional)
        System.out.println("Nama: " + nama);
        System.out.println("Telepon: " + telepon);
        System.out.println("Kursi dipilih: " + selectedTravel.getSelectedSeats());

        // Sembunyikan halaman seat selection, tampilkan halaman pembayaran
        seatSelectionPage.setVisible(false);
        seatSelectionPage.setManaged(false);
        paymentPage.setVisible(true);
        paymentPage.setManaged(true);

        // --- MULAI PERUBAHAN DI SINI ---

        // Siapkan formatter untuk tanggal agar lebih mudah dibaca (misal: "Jumat, 20
        // Juni 2025")
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("EEEE, dd MMMM yyyy", new Locale("id"));

        // Hitung total harga
        int jumlahKursi = selectedTravel.getSelectedSeats().size();
        int hargaSatuan = selectedTravel.getPrice();
        int totalHarga = jumlahKursi * hargaSatuan;

        // Isi data ke halaman pembayaran secara dinamis dari objek 'selectedTravel'
        orderSummaryLabel.setText("Rincian Pemesanan Travel");
        orderDetailLabel.setText("Rute: " + selectedTravel.getOrigin() + " → " + selectedTravel.getDestination());
        orderDateLabel.setText("Tanggal: " + selectedTravel.getDate().format(dateFormatter));
        orderHourLabel.setText("Jam Berangkat: " + selectedTravel.getDepartTime().toString());
        orderSeatLabel
                .setText("Kursi Dipilih: " + selectedTravel.getSelectedSeats().toString().replaceAll("[\\[\\]]", ""));
        orderNameLabel.setText("Nama Pemesan: " + nama);
        orderPhoneLabel.setText("No. Telepon: " + telepon);
        orderPriceLabel.setText("Total Harga: " + String.format("Rp%,d", totalHarga));

        // Opsional: Tambahkan label total harga di VBox ringkasan Anda untuk
        // menampilkan ini
        // Misalnya, jika Anda menambahkan <Label fx:id="orderPriceLabel"/> di FXML
        // Anda:
        // orderPriceLabel.setText("Total Harga: " + String.format("Rp%,d",
        // totalHarga));

        // --- AKHIR PERUBAHAN ---

        // Inisialisasi metode pembayaran (jika belum)
        if (metodePembayaranComboBox.getItems().isEmpty()) {
            metodePembayaranComboBox.getItems().addAll("Transfer Bank", "E-Wallet", "Kartu Kredit");
        }

        // Sebaiknya jangan clear data sampai pembayaran berhasil atau dibatalkan
        // inputNama.clear();
        // inputTelepon.clear();
        // selectedTravel.getSelectedSeats().clear();
    }

    @FXML
    private void handleHotelBooking() {

        // Sembunyikan halaman seat selection, tampilkan halaman pembayaran
        hotelDetailPage.setVisible(false);
        hotelDetailPage.setManaged(false);
        hotelDetailScroll.setVisible(false);
        hotelDetailScroll.setManaged(false);
        paymentHotelPage.setVisible(true);
        paymentHotelPage.setManaged(true);

        // Inisialisasi metode pembayaran (jika belum)
        if (metodePembayaranHotelComboBox.getItems().isEmpty()) {
            metodePembayaranHotelComboBox.getItems().addAll("Transfer Bank", "E-Wallet", "Kartu Kredit");
        }
        // Simpan ke database atau file bisa ditambahkan di sini
    }

    @FXML
    private void handleCancelBooking() {
        cancelPopup.setVisible(true);
    }

    private void seedTravelData() {
        allTravels.add(new Travel("TR001", "Bandung", "Jakarta",
                LocalDate.of(2025, 6, 20),
                LocalTime.of(7, 30), LocalTime.of(10, 0),
                "Lintas Shuttle", 120000));

        allTravels.add(new Travel("TR002", "Bandung", "Depok",
                LocalDate.of(2025, 6, 20),
                LocalTime.of(9, 0), LocalTime.of(11, 30),
                "DayTrans", 130000));

        allTravels.add(new Travel("TR003", "Jakarta", "Bandung",
                LocalDate.of(2025, 6, 21),
                LocalTime.of(14, 0), LocalTime.of(17, 0),
                "Jackal Holidays", 150000));

        allTravels.add(new Travel("TR004", "Bandung", "Bogor",
                LocalDate.of(2025, 6, 22),
                LocalTime.of(10, 30), LocalTime.of(13, 30),
                "XTrans", 110000));

        allTravels.add(new Travel("TR005", "Zimbabwa", "Japan",
                LocalDate.of(2200, 6, 18),
                LocalTime.of(00, 00), LocalTime.of(23, 59),
                "XTrans", 110000));

        loadTravelData(allTravels);
    }

    private void loadTravelData(List<Travel> data) {
        travelList.getChildren().clear();

        for (Travel t : data) {
            HBox card = buildTravelCard(t);
            travelList.getChildren().add(card);
        }
    }

    private HBox buildTravelCard(Travel t) {
        /* === ROOT KARTU === */
        HBox card = new HBox(25);
        card.getStyleClass().add("travel-card");
        card.setAlignment(Pos.CENTER_LEFT);
        card.setPadding(new Insets(16));
        card.setMaxWidth(880);

        /* --- KIRI: Rute, Waktu, dan Tanggal --- */
        VBox leftSection = new VBox(5);
        leftSection.setAlignment(Pos.CENTER_LEFT);

        HBox routeLine = new HBox(10);
        routeLine.setAlignment(Pos.CENTER_LEFT);
        Label dotStart = new Label();
        dotStart.getStyleClass().add("route-dot-start");
        Label originLabel = createLabel(t.getOrigin(), "route-label");
        Region dottedLine = new Region();
        dottedLine.getStyleClass().add("route-dotted-line");
        HBox.setHgrow(dottedLine, Priority.ALWAYS);
        Label dotEnd = new Label();
        dotEnd.getStyleClass().add("route-dot-end");
        Label destinationLabel = createLabel(t.getDestination(), "route-label");
        routeLine.getChildren().addAll(dotStart, originLabel, dottedLine, dotEnd, destinationLabel);

        HBox dateRow = new HBox();
        dateRow.setAlignment(Pos.CENTER);
        Label dateLabel = createLabel(
                t.getDate().format(DateTimeFormatter.ofPattern("dd MMMM uuuu", new Locale("id"))),
                "date-label-prominent" // Menggunakan style baru dari CSS
        );
        dateRow.getChildren().add(dateLabel);

        HBox timeLine = new HBox(10);
        timeLine.setAlignment(Pos.CENTER_LEFT);
        Label departTimeLabel = createLabel(t.getDepartTime().toString(), "datetime-label");
        Region timeSpacer = new Region();
        HBox.setHgrow(timeSpacer, Priority.ALWAYS);
        Label arriveTimeLabel = createLabel(t.getArriveTime().toString(), "datetime-label");
        timeLine.getChildren().addAll(departTimeLabel, timeSpacer, arriveTimeLabel);

        leftSection.getChildren().addAll(routeLine, dateRow, timeLine);
        leftSection.setPrefWidth(350);

        /* --- PEMISAH VERTIKAL --- */
        Region divider = new Region();
        divider.getStyleClass().add("dotted2-divider");

        /* --- KANAN: Info Travel, Harga, dan Tombol Booking --- */
        HBox rightSection = new HBox(20);
        rightSection.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(rightSection, Priority.ALWAYS);

        VBox priceBox = new VBox(4);
        priceBox.getStyleClass().add("price-box");
        priceBox.getChildren().addAll(
                createLabel("Travel: " + t.getProvider(), "route-label"),
                createLabel("Harga: Rp " + String.format("%,d", t.getPrice()), "price-value"));

        Region flexSpacer = new Region();
        HBox.setHgrow(flexSpacer, Priority.ALWAYS);

        // --- KUNCI PERBAIKAN ALIGNMENT ADA DI SINI ---
        VBox bookingBox = new VBox(4);
        bookingBox.setAlignment(Pos.CENTER_RIGHT);

        // Tentukan lebar yang sama untuk tombol dan label
        final double bookingWidth = 110.0;

        Label seatInfo = createLabel(t.getRemainingSeat() + " kursi", "seat-left");
        seatInfo.setAlignment(Pos.CENTER_RIGHT); // Ratakan teks di dalam label ke kanan
        seatInfo.setPrefWidth(bookingWidth); // Atur lebar tetap untuk label

        Button bookBtn = new Button("Book");
        bookBtn.getStyleClass().add("booking2-button");
        bookBtn.setPrefWidth(bookingWidth); // Atur lebar tetap untuk tombol
        bookBtn.setOnAction(e -> {
            selectedTravel = t;
            handleSeatSelectionPage();
        });

        bookingBox.getChildren().addAll(seatInfo, bookBtn);
        // --- AKHIR DARI PERBAIKAN ---

        rightSection.getChildren().addAll(priceBox, flexSpacer, bookingBox);

        /* --- GABUNGKAN SEMUA --- */
        card.getChildren().addAll(leftSection, divider, rightSection);
        return card;
    }

    /* helper */
    private Label createLabel(String txt, String style) {
        Label l = new Label(txt);
        l.getStyleClass().add(style);
        return l;
    }

    @FXML
    private void handleSearchTravel() {
        // Mengambil input dari TextField, ubah ke huruf kecil, dan hapus spasi
        String ori = originField.getText().toLowerCase().trim();
        String dest = destField.getText().toLowerCase().trim();

        // Lakukan streaming dan filter dari 'allTravels'
        List<Travel> filtered = allTravels.stream()
                .filter(t ->
                // Jika kolom 'ori' kosong ATAU origin travel mengandung teks 'ori'
                (ori.isBlank() || t.getOrigin().toLowerCase().contains(ori)) &&
                // DAN
                // Jika kolom 'dest' kosong ATAU destination travel mengandung teks 'dest'
                        (dest.isBlank() || t.getDestination().toLowerCase().contains(dest)))
                .toList(); // Kumpulkan hasil filter ke dalam list baru

        // Muat ulang tampilan katalog hanya dengan data yang sudah difilter
        loadTravelData(filtered);
    }

    @FXML
    private void handleHotelDate() {
        hotelBookingDate.setVisible(true);
    }

    @FXML
    private void handleCekStatusPembayaran() {
        if (metodePembayaranComboBox.getValue() == null || metodePembayaranComboBox.getValue().isEmpty()) {
            System.out.println("Peringatan: Harap pilih metode pembayaran terlebih dahulu!");
            return;
        }

        // --- MULAI PERUBAHAN ---
        // Pastikan ada travel yang dipilih dan ada kursi yang akan dibooking
        if (selectedTravel != null && !selectedTravel.getSelectedSeats().isEmpty()) {
            // Pindahkan kursi dari 'selected' ke 'booked'
            selectedTravel.bookSelectedSeats(); //
            System.out.println("Booking berhasil untuk kursi: " + selectedTravel.getBookedSeats());
            loadTravelData(allTravels);
            // Kosongkan inputan setelah berhasil
            inputNama.clear();
            inputTelepon.clear();
        }
        // --- AKHIR PERUBAHAN ---

        System.out.println(
                "Metode pembayaran '" + metodePembayaranComboBox.getValue() + "' dipilih. Menampilkan halaman sukses.");
        paymentPage.setVisible(false);
        paymentPage.setManaged(false);
        paymentSuccessPage.setVisible(true);
        paymentSuccessPage.setManaged(true);
    }

    @FXML
    private void handleCekStatusPembayaranHotel() {
        if (metodePembayaranHotelComboBox.getValue() == null || metodePembayaranHotelComboBox.getValue().isEmpty()) {
            System.out.println("Peringatan: Harap pilih metode pembayaran terlebih dahulu!");
            return;
        }
        System.out.println(
                "Metode pembayaran '" + metodePembayaranHotelComboBox.getValue()
                        + "' dipilih. Menampilkan halaman sukses.");
        paymentHotelPage.setVisible(false);
        paymentHotelPage.setManaged(false);
        paymentSuccessPage.setVisible(true);
        paymentSuccessPage.setManaged(true);
    }

    @FXML
    private void handleShowFilterPopup() {
        filterPopup.setVisible(true);
    }

    @FXML
    private void handleApplyFilter() {
        // Mengambil nilai dari ComboBox
        String kota = kotaComboBox.getValue();
        Integer rating = ratingComboBox.getValue();

        // Mengubah format harga dari String "1.000.000" menjadi integer 1000000
        int minHarga = 0;
        if (minHargaComboBox.getValue() != null) {
            minHarga = Integer.parseInt(minHargaComboBox.getValue().replace(".", ""));
        }

        int maxHarga = Integer.MAX_VALUE; // Default jika tidak dipilih
        if (maxHargaComboBox.getValue() != null) {
            maxHarga = Integer.parseInt(maxHargaComboBox.getValue().replace(".", ""));
        }

        System.out.println("Filter Kota: " + kota);
        System.out.println("Filter Rating: " + rating);
        System.out.println("Filter Minimum Harga: " + minHarga);
        System.out.println("Filter Maximum Harga: " + maxHarga);

        // Memanggil DAO untuk mengambil data yang sudah difilter
        // List<KamarHotel> filteredHotels = kamarHotelDb.filterHotels(kota, rating,
        // minHarga, maxHarga);

        // Memuat ulang data hotel di UI
        // loadHotelData(filteredHotels);

        // Sembunyikan pop-up setelah filter diterapkan
        filterPopup.setVisible(false);
    }

    private void updateTotalPrice() {
        if (selectedTravel == null)
            return;

        int numSeats = selectedTravel.getSelectedSeats().size();
        int pricePerSeat = selectedTravel.getPrice();
        int totalPrice = numSeats * pricePerSeat;

        // Asumsi fx:id untuk label harga adalah 'labelPrice'
        labelPrice.setText(String.format("Total Harga: Rp. %,d", totalPrice));
    }

    @FXML
    private void handleShowTravelFilterPopup() {
        travelFilterPopup.setVisible(true);
    }

    @FXML
    private void handleApplyTravelFilter() {
        // 1. Ambil semua nilai dari form filter
        String providerName = travelNameFilterField.getText().toLowerCase().trim();

        int minHarga = 0;
        int maxHarga = Integer.MAX_VALUE; // Default ke nilai maksimum jika tidak ada yg dipilih

        // --- PERBAIKAN 1: Konversi harga dengan aman menggunakan try-catch ---
        try {
            if (minHargaTravelComboBox.getValue() != null && !minHargaTravelComboBox.getValue().isEmpty()) {
                minHarga = Integer.parseInt(minHargaTravelComboBox.getValue().replace(".", ""));
            }
            if (maxHargaTravelComboBox.getValue() != null && !maxHargaTravelComboBox.getValue().isEmpty()) {
                maxHarga = Integer.parseInt(maxHargaTravelComboBox.getValue().replace(".", ""));
            }
        } catch (NumberFormatException e) {
            System.err.println("Gagal mengkonversi harga, pastikan formatnya benar: " + e.getMessage());
            // Jika gagal, kembali ke nilai default agar tidak crash
            minHarga = 0;
            maxHarga = Integer.MAX_VALUE;
        }

        // --- PERBAIKAN 2: Logika untuk menangani min > max ---
        // Jika harga min yang dipilih lebih besar dari harga max, tukar nilainya
        if (minHarga > maxHarga) {
            int temp = minHarga;
            minHarga = maxHarga;
            maxHarga = temp;
            System.out.println("LOG: Harga min & max ditukar karena tidak valid.");
        }

        // 2. Lakukan filtering pada list 'allTravels' menggunakan Stream
        final int finalMinHarga = minHarga;
        final int finalMaxHarga = maxHarga;

        System.out.println("Filter Nama Travel: " + providerName);
        System.out.println("Filter Minimum Harga: " + finalMinHarga);
        System.out.println("Filter Maximum Harga: " + finalMaxHarga);

        // List<Travel> filteredTravels = allTravels.stream()
        // .filter(travel -> {
        // boolean namaMatch = providerName.isEmpty()
        // || travel.getProvider().toLowerCase().contains(providerName);
        // boolean hargaMatch = travel.getPrice() >= finalMinHarga && travel.getPrice()
        // <= finalMaxHarga;
        // return namaMatch && hargaMatch;
        // })
        // .toList();

        // 3. Muat ulang tampilan travel card dengan data yang sudah difilter
        // loadTravelData(filteredTravels);

        // 4. Sembunyikan pop-up filter
        travelFilterPopup.setVisible(false);
    }

}
