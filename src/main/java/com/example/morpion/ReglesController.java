package com.example.morpion;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;
import java.util.Optional;
// ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  REGLESCONTROLLER  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
// Ce controller permet de fermer la page des règles

public class ReglesController {
    @FXML
    void onFermerButtonClicked(ActionEvent event) {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  ONFERMEBUTTONCLICKED  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Ferme la page
        ((Stage)(((Button)event.getSource()).getScene().getWindow())).close();
    }

}
