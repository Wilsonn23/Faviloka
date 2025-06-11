package org.example.controller;

import java.util.List;

import org.example.model.KamarHotel;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.control.*;

public class CustomerController {

    @FXML
    private VBox rootVBox, mainPage, hotelPage, travelPage, hotelDetailPage, customerServicePage, historyPage;

    @FXML
    private HBox menuBox, cardBox, thumbnailContainer;
    

    @FXML
    private ImageView hotelImg, travelImg, hotelImageView, mainImageView;

    @FXML
    private Rectangle hotelLine, travelLine;

    @FXML
    private Button hotelButton, travelButton, prevImageBtn, nextImageBtn;

    @FXML 
    private TextField hotelSearch;

    @FXML 
    private GridPane hotelList, facilityBox;

    @FXML 
    private Label hotelNameLabel, hotelLocationLabel, hotelRatingLabel, startingPriceLabel;
    
    @FXML 
    private FlowPane roomListContainer, kamarContainer;

    @FXML
    private ScrollPane hotelDetailScroll;

    private List<String> imageUrls;
    private int currentImageIndex = 0;

    public void initialize() {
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
    }

    public void loadHotelData() {
        hotelList.getChildren().clear(); // Reset
        hotelList.getColumnConstraints().clear();
        hotelList.setHgap(20);
        hotelList.setVgap(20);

        List<KamarHotel> daftarKamar = getDummyKamarHotels();

        int col = 0;
        int row = 0;

        for (KamarHotel kamar : daftarKamar) {
            VBox card = new VBox(10);
            card.setAlignment(Pos.TOP_CENTER);
            card.setPadding(new Insets(15));
            card.setPrefWidth(350);
            card.getStyleClass().add("hotel-card");

            // Gambar hotel
            ImageView image = new ImageView(new Image(kamar.getImageUrl()));
            image.setFitWidth(250);
            image.setFitHeight(250);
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
            ImageView locationIcon = new ImageView(new Image(getClass().getResource("/images/location.png").toExternalForm()));
            locationIcon.setFitHeight(32);
            locationIcon.setFitWidth(28);

            Label locationLabel = new Label(kamar.getLocation());
            locationLabel.setStyle("-fx-font-size: 20px; -fx-font-family: Raleway Medium; -fx-text-fill: #005555;");

            // Ikon bintang
            ImageView starIcon = new ImageView(new Image(getClass().getResource("/images/rating.png").toExternalForm()));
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
            card.setStyle("-fx-background-color: white; -fx-padding: 10; -fx-border-radius: 12; -fx-background-radius: 12; -fx-border-color: teal;");
            card.setAlignment(Pos.CENTER);

            ImageView img = new ImageView(new Image(room.getImageUrl()));
            img.setFitWidth(240);
            img.setFitHeight(160);

            Label roomName = new Label(room.getName());
            Label price = new Label(String.format("Rp%,d", room.getPrice()));
            price.getStyleClass().add("-fx-text-fill: teal;");

            Button bookBtn = new Button("Book");
            bookBtn.getStyleClass().add("search-button");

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
        if (imageUrls == null || imageUrls.isEmpty()) return;

        currentImageIndex++;
        if (currentImageIndex >= imageUrls.size()) {
            currentImageIndex = 0;
        }
        updateMainImage();
    }

    private void updateMainImage() {
        if (imageUrls != null && !imageUrls.isEmpty()) {
            mainImageView.setImage(new Image(imageUrls.get(currentImageIndex)));
            mainImageView.setFitHeight(450);
            mainImageView.setFitWidth(600);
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


    private List<KamarHotel> getDummyKamarHotels() {
        return List.of(
            new KamarHotel(
                "Arion Hotel Suites", 5.0, "Jakarta",
                getClass().getResource("/images/logres.png").toExternalForm(),
                List.of(
                    getClass().getResource("/images/hotel_images/arion1.png").toExternalForm(),
                    getClass().getResource("/images/hotel_images/arion2.png").toExternalForm(),
                    getClass().getResource("/images/hotel_images/arion3.png").toExternalForm(),
                    getClass().getResource("/images/hotel_images/arion4.png").toExternalForm()
                ),
                List.of(
                    new KamarHotel.Room("Suites Room", 2500000, getClass().getResource("/images/hotel_images/arionR1.png").toExternalForm()),
                    new KamarHotel.Room("Standard Room", 1000000, getClass().getResource("/images/hotel_images/arionR3.png").toExternalForm()),
                    new KamarHotel.Room("Deluxe Room", 2000000, getClass().getResource("/images/hotel_images/arionR2.png").toExternalForm())
                )
            ),
            new KamarHotel(
                "Hotel Santika", 4.5, "Yogyakarta",
                getClass().getResource("/images/logres.png").toExternalForm(),
                List.of(
                    getClass().getResource("/images/hotel_images/arion1.png").toExternalForm(),
                    getClass().getResource("/images/hotel_images/arion2.png").toExternalForm()
                ),
                List.of(
                    new KamarHotel.Room("Superior Room", 800000, getClass().getResource("/images/hotel_images/arionR1.png").toExternalForm()),
                    new KamarHotel.Room("Executive Room", 1200000, getClass().getResource("/images/hotel_images/arionR2.png").toExternalForm())
                )
            ),
            new KamarHotel(
                "Hotel Bumi Asri", 4.7, "Bandung",
                getClass().getResource("/images/logres.png").toExternalForm(),
                List.of(
                    getClass().getResource("/images/hotel_images/arion3.png").toExternalForm(),
                    getClass().getResource("/images/hotel_images/arion4.png").toExternalForm()
                ),
                List.of(
                    new KamarHotel.Room("Standard Room", 950000, getClass().getResource("/images/hotel_images/arionR3.png").toExternalForm()),
                    new KamarHotel.Room("Family Room", 1800000, getClass().getResource("/images/hotel_images/arionR2.png").toExternalForm())
                )
            ),
            new KamarHotel(
                "Hotel Nirwana Indah", 4.6, "Surabaya",
                getClass().getResource("/images/logres.png").toExternalForm(),
                List.of(
                    getClass().getResource("/images/hotel_images/arion2.png").toExternalForm(),
                    getClass().getResource("/images/hotel_images/arion3.png").toExternalForm()
                ),
                List.of(
                    new KamarHotel.Room("Deluxe Twin", 1100000, getClass().getResource("/images/hotel_images/arionR2.png").toExternalForm()),
                    new KamarHotel.Room("Junior Suite", 1900000, getClass().getResource("/images/hotel_images/arionR1.png").toExternalForm())
                )
            ),
            new KamarHotel(
                "Hotel Grand Merdeka", 4.9, "Semarang",
                getClass().getResource("/images/logres.png").toExternalForm(),
                List.of(
                    getClass().getResource("/images/hotel_images/arion1.png").toExternalForm(),
                    getClass().getResource("/images/hotel_images/arion4.png").toExternalForm()
                ),
                List.of(
                    new KamarHotel.Room("Royal Suite", 3000000, getClass().getResource("/images/hotel_images/arionR1.png").toExternalForm()),
                    new KamarHotel.Room("Deluxe Room", 1700000, getClass().getResource("/images/hotel_images/arionR2.png").toExternalForm()),
                    new KamarHotel.Room("Standard Room", 950000, getClass().getResource("/images/hotel_images/arionR3.png").toExternalForm())
                )
            )
        );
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
        hotelDetailScroll.setVisible(false); 
        hotelDetailScroll.setManaged(false); 
        customerServicePage.setManaged(false);
        customerServicePage.setVisible(false);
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
        loadHotelData();
    }

    public void handleTravelPage() {
        mainPage.setManaged(false);
        mainPage.setVisible(false);
        travelPage.setManaged(true);
        travelPage.setVisible(true);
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

        historyPage.setManaged(true);
        historyPage.setVisible(true);
    }

    public void handleHotelSearch() {
        String searched = hotelSearch.getText();


        if (!searched.isEmpty() && !searched.isBlank()) {
            System.out.println("Searched hotel with criteria: " + searched);
        }
    }

    private void showHotelDetail(KamarHotel hotel) {
        loadHotelDescription(hotel);

        hotelPage.setVisible(false); hotelPage.setManaged(false);
        hotelDetailPage.setVisible(true); hotelDetailPage.setManaged(true);
        hotelDetailScroll.setVisible(true); hotelDetailScroll.setManaged(true); 
    }

    public void handleCustomerServicePage() {
            mainPage.setManaged(false);
            mainPage.setVisible(false);

            hotelPage.setManaged(false);
            hotelPage.setVisible(false);

            travelPage.setManaged(false);
            travelPage.setVisible(false);

            customerServicePage.setManaged(true);
            customerServicePage.setVisible(true);
        }
    }
