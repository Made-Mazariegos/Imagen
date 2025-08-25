package com.madesystems.imagen.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class ImagenController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}
