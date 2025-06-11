package org.example.controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import org.example.dao.KamarHotelDAO;
import org.example.model.KamarHotel;
import org.example.model.Travel;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class CustomerController {

    @FXML private TextField originField, destField;
    @FXML private VBox travelList;
    @FXML private Label travelInfoLabel;

    @FXML private Label labelTravelName;
    @FXML private Label labelOrigin;
    @FXML private Label labelDepartTime;
    @FXML private Label labelDestination;
    @FXML private Label labelArriveTime;
    @FXML private Label labelPrice;
    @FXML private Label labelRouteTitle;
    @FXML private Label labelDatetimeTitle;

    @FXML
    private VBox rootVBox, mainPage, hotelPage, travelPage, hotelDetailPage, customerServicePage, seatSelectionPage, historyPage;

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

    private List<Travel> allTravels = new ArrayList<>();

    private Travel selectedTravel; // <--- ini untuk menyimpan travel yang sedang dipilih


    @FXML
    private Label hotelNameLabel;

    @FXML
    private void toggleAnswer1() {
        boolean currentlyVisible = answerBox1.isVisible();
        answerBox1.setVisible(!currentlyVisible);
        answerBox1.setManaged(!currentlyVisible); // supaya layout otomatis ikut berubah
    }

    public void initialize() {
        kamarHotelDb = new KamarHotelDAO(); 
        loadHotelData(kamarHotelDb.getAllKamarHotels());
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
        seatSelectionPage.setManaged(false);
        seatSelectionPage.setVisible(false);
    }

    public void handleHistoryPage(){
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

        // Update informasi berdasarkan travel yang dipilih
        if (selectedTravel != null) {
            labelTravelName.setText(selectedTravel.getProvider());
            labelOrigin.setText("⬆ " + selectedTravel.getOrigin());
            labelDepartTime.setText(selectedTravel.getDepartTime().toString());
            labelDestination.setText("⬇ " + selectedTravel.getDestination());
            labelArriveTime.setText(selectedTravel.getArriveTime().toString());

            // Total harga = harga per kursi x jumlah kursi yang dipilih (0 di awal)
            labelPrice.setText(String.format("Total Harga: Rp. %,d", selectedTravel.getPrice()));

            // Judul bagian atas
            labelRouteTitle.setText(selectedTravel.getOrigin() + " → " + selectedTravel.getDestination());
            labelDatetimeTitle.setText(
                selectedTravel.getDate().format(DateTimeFormatter.ofPattern("EEEE, dd MMMM yyyy", new Locale("id")))
            );
        }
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
        if (selectedTravel == null) return;

        selectedTravel.toggleSeat(seatNumber); // dari Travel.java

        if (selectedTravel.getSelectedSeats().contains(seatNumber)) {
            seatButton.getStyleClass().add("seat-selected");
        } else {
            seatButton.getStyleClass().remove("seat-selected");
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

        System.out.println("Nama: " + nama);
        System.out.println("Telepon: " + telepon);
        System.out.println("Kursi dipilih: " + selectedSeats);

        // Simpan data booking di database atau file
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

        /* ————————————————————  KIRI  ———————————————————— */
        VBox routeBox = new VBox(8);
        routeBox.setAlignment(Pos.TOP_LEFT);

        /* baris kota + garis horizontal */
        HBox cityRow = new HBox(10);
        cityRow.setAlignment(Pos.CENTER_LEFT);

        // titik asal
        Label dotStart = new Label();  dotStart.getStyleClass().add("route-dot-start");
        VBox origin = new VBox(
            createLabel(t.getOrigin(), "route-label"),
            createLabel(t.getDepartTime().toString(), "datetime-label")
        );

        // garis horizontal fleksibel
        Region fullLine = new Region();
        fullLine.getStyleClass().add("route-line-full");
        HBox.setHgrow(fullLine, Priority.ALWAYS);

        // titik tujuan
        Label dotEnd = new Label();    dotEnd.getStyleClass().add("route-dot-end");
        VBox dest = new VBox(
            createLabel(t.getDestination(), "route-label"),
            createLabel(t.getArriveTime().toString(), "datetime-label")
        );

        cityRow.getChildren().addAll(dotStart, origin, fullLine, dotEnd, dest);

        /* tanggal – ditempatkan CENTER di bawah garis */
        HBox dateRow = new HBox();
        Region dateSpacer = new Region();
        HBox.setHgrow(dateSpacer, Priority.ALWAYS);
        Label dateLbl = createLabel(
            t.getDate().format(DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH)),
            "date-label"
        );
        dateRow.getChildren().addAll(dateSpacer, dateLbl);   // spacer kiri, tanggal kanan → kira-kira tengah

        routeBox.getChildren().addAll(cityRow, dateRow);

        /* ——————————  PEMISAH VERTIKAL  —————————— */
        Region divider = new Region();
        divider.getStyleClass().add("dotted2-divider");
        divider.setPrefWidth(2);
        divider.setPrefHeight(70);

        /* ————————————————————  KANAN  ———————————————————— */
        HBox rightArea = new HBox(20);
        HBox.setHgrow(rightArea, Priority.ALWAYS);           // → memanjang hingga ujung kartu
        rightArea.setAlignment(Pos.CENTER_LEFT);

        /* kotak info travel + harga */
        VBox priceBox = new VBox(
            createLabel("Travel: " + t.getProvider(), "route-label"),
            createLabel("Harga: Rp " + String.format("%,d", t.getPrice()), "price-value")
        );
        priceBox.getStyleClass().add("price-box");

        /* spacer fleksibel supaya kursi & Book nempel kanan */
        Region flex = new Region();
        HBox.setHgrow(flex, Priority.ALWAYS);

        /* kursi + tombol */
        VBox bookingBox = new VBox(6);
        bookingBox.setAlignment(Pos.CENTER_RIGHT);
        Label seatInfo = createLabel(t.getRemainingSeat() + " kursi", "seat-left");

        Button bookBtn = new Button("Book");
        bookBtn.getStyleClass().add("booking2-button");
        bookBtn.setOnAction(e -> { selectedTravel = t; handleSeatSelectionPage(); });

        bookingBox.getChildren().addAll(seatInfo, bookBtn);

        rightArea.getChildren().addAll(priceBox, flex, bookingBox);

        /* ————————————  GABUNGKAN  ———————————— */
        card.getChildren().addAll(routeBox, divider, rightArea);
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
        String ori  = originField.getText().toLowerCase().trim();
        String dest = destField.getText().toLowerCase().trim();

        List<Travel> filtered = allTravels.stream()
            .filter(t -> (ori.isBlank()  || t.getOrigin().toLowerCase().contains(ori)) &&
                        (dest.isBlank() || t.getDestination().toLowerCase().contains(dest)))
            .toList();
        loadTravelData(filtered);
    }

}