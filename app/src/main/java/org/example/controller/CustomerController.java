package org.example.controller;

import javafx.fxml.FXML;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;
import javafx.scene.image.ImageView;
import javafx.scene.control.*;

public class CustomerController {

    @FXML
    private VBox rootVBox; 

    @FXML
    private HBox menuBox, cardBox;

    @FXML
    private ImageView hotelImg, travelImg;

    @FXML
    private Rectangle hotelLine, travelLine;

    @FXML
    private Button hotelButton, travelButton;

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
}
