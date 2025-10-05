package com.example.morpion;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
// ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  NAME CONFIG CONTROLLER  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
// Ce controller permet la gestion des noms

// On peut modifier les noms des joueurs depuis cette page
// et ils seront ensuite appliqués au jeu
public class NameConfigController {
    // MorpionController est la page précédente et principale
    private MorpionController parentController;
    @FXML
    private TextField player1TextField; // TextField pour le nom du joueur 1
    @FXML
    private TextField player2TextField; // TextField pour le nom du joueur 2
    @FXML
    private Label player2Label; // Label "Nom du J2" (permet de le désactiver si le mode "Bot" est selectionné

    @FXML
    void initialize() throws IOException {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  INITIALIZE  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // On remplit les TextField avec les noms du joueur
        // déja fournis à la configuration

        FXMLLoader loader = new FXMLLoader(MorpionApplication.class.getResource("config-view.fxml"));
        VBox root = loader.load();
        ConfigController config = loader.getController();

        player1TextField.setFocusTraversable(false);
        player2TextField.setFocusTraversable(false);

        player2TextField.setDisable(GameManager.getIsPlayer2Bot());
        player2Label.setDisable(GameManager.getIsPlayer2Bot());

        if (GameManager.getIsPlayer2Bot()){ // Si le mode "Bot" est selectionné, on bloque la modification du nom
            player2TextField.setText("Bot");
        } else {
            player2TextField.setText(GameManager.getPlayer2Name());
        }
        player1TextField.setText(GameManager.getPlayer1Name());

    }
    public void setParentController(MorpionController parentController) {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  SETPARENTCONTROLLER  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // On associe MorpionController en tant que parent pour
        // recuperate les noms

        this.parentController = parentController;
    }

    @FXML
    void onConfirmButtonClicked(ActionEvent event) throws IOException {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  ONCONFIRMBUTTONCLICKED  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Ferme la page, et applique les noms aux labels du jeu
        FXMLLoader loader = new FXMLLoader(MorpionApplication.class.getResource("config-view.fxml"));
        VBox root = loader.load();
        ConfigController config = loader.getController();
        GameManager.setPlayer1Name(player1TextField.getText());
        GameManager.setPlayer2Name(player2TextField.getText());
        ((Stage)(((Button)event.getSource()).getScene().getWindow())).close();
        parentController.updateLabels(GameManager.getPlayer1Name(),GameManager.getPlayer2Name());
    }

    @FXML
    void onCancelButtonClicked(ActionEvent event) {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  ONCANCELBUTTONCLICKED  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Ferme la page, sans rien appliquer
        ((Stage)(((Button)event.getSource()).getScene().getWindow())).close();
    }


}
