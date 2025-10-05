package com.example.morpion;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;

import javafx.scene.Node;
import javafx.scene.Parent;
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
// ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  MENU CONTROLLER  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
// Ce controller permet d'aller sur la page de configuration
// de partie, de parametrer l'application, ou de quitter
public class MenuController {

    @FXML
    private Button buttonPlay; // pour lancer la configuration d'une partie
    @FXML
    private Button buttonLeave; //pour quitter le jeu
    @FXML

    void onButtonLeaveClicked(ActionEvent event) throws IOException {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  ONBUTTONLEAVECLICKED  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // affiche un pop up alert modal qui demande la confirmation
        // avant de quitter
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.initModality(Modality.WINDOW_MODAL);
        alert.initOwner(buttonLeave.getScene().getWindow());
        alert.setTitle("Confirmation");
        alert.setHeaderText("Êtes-vous sûr de vouloir quitter ?");
        Optional<ButtonType> result = alert.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            Platform.exit();
        } else {
            alert.close();
        }
    }
    @FXML
    void onButtonPlayClicked(ActionEvent event) throws IOException {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  ONBUTTONPLAYCLICKED  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Ouvre la page de configuration de partie
        FXMLLoader fxmlLoader = new FXMLLoader(MorpionApplication.class.getResource("config-view.fxml"));
        VBox root = fxmlLoader.load();
        Scene scene = new Scene(root);
        Stage stage = (Stage) buttonPlay.getScene().getWindow();
        stage.setTitle("Configurer la partie");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    void onButtonSettingsClicked(ActionEvent event) throws IOException {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  ONBUTTONSETTINGSCLICKED  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Ouvre la page des paramètres de l'application
        FXMLLoader fxmlLoader = new FXMLLoader(MorpionApplication.class.getResource("settings-view.fxml"));
        VBox root = fxmlLoader.load();
        Scene scene = new Scene(root);
        Stage stage = (Stage) buttonPlay.getScene().getWindow();
        stage.setTitle("Paramètres");
        stage.setScene(scene);
        stage.show();
    }
}
