package org.example.controller;

import java.util.List;

import org.example.model.KamarHotel;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.control.*;

public class CustomerController {

    @FXML
    private VBox rootVBox, mainPage, hotelPage, travelPage, hotelList; 

    @FXML
    private HBox menuBox, cardBox;
    

    @FXML
    private ImageView hotelImg, travelImg;

    @FXML
    private Rectangle hotelLine, travelLine;

    @FXML
    private Button hotelButton, travelButton;

    @FXML 
    private TextField hotelSearch;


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
        hotelList.getChildren().clear(); // Reset list

        List<KamarHotel> daftarKamar = getDummyKamarHotels(); // bisa diganti ke data dari database/API

        for (KamarHotel kamar : daftarKamar) {
            VBox card = new VBox(8); // spacing antar elemen
            card.getStyleClass().add("hotel-card");
            card.setPadding(new Insets(10));
            card.setStyle("-fx-background-color: #ffffff; -fx-border-color: #cccccc; -fx-border-radius: 8px; -fx-background-radius: 8px;");

            ImageView image = new ImageView(new Image(kamar.getImageUrl()));
            image.setFitHeight(120);
            image.setFitWidth(180);
            image.setPreserveRatio(true);

            Label name = new Label(kamar.getName());
            name.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

            Label rating = new Label("⭐ " + kamar.getRating());
            rating.setStyle("-fx-text-fill: #f39c12; -fx-font-size: 14px;");

            Label location = new Label(kamar.getLocation());
            location.setStyle("-fx-text-fill: #555555; -fx-font-size: 14px;");

            card.getChildren().addAll(image, name, rating, location);
            hotelList.getChildren().add(card);
            VBox.setMargin(card, new Insets(10));
        }
    }

    private List<KamarHotel> getDummyKamarHotels() {
        return List.of(
            new KamarHotel("Hotel Santika", 4.5, "Yogyakarta", getClass().getResource("/images/logres.png").toExternalForm()),
            new KamarHotel("Hotel Mewah", 4.8, "Jakarta", getClass().getResource("/images/logres.png").toExternalForm())
        );
    }

    public void handleMainPage() {
        mainPage.setManaged(true);
        mainPage.setVisible(true);
        hotelPage.setManaged(false);
        hotelPage.setVisible(false);
        travelPage.setManaged(false);
        travelPage.setVisible(false);
    }

    public void handleHotelPage() {
        mainPage.setManaged(false);
        mainPage.setVisible(false);
        hotelPage.setManaged(true);
        hotelPage.setVisible(true);

        loadHotelData();
    }

    public void handleTravelPage() {
        mainPage.setManaged(false);
        mainPage.setVisible(false);
        travelPage.setManaged(true);
        travelPage.setVisible(true);
    }

    public void handleHotelSearch() {
        String searched = hotelSearch.getText();

        if (!searched.isEmpty() && !searched.isBlank()) {
            System.out.println("Searched hotel with criteria: " + searched);
        }
    }
}
