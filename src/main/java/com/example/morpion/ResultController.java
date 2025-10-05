package com.example.morpion;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
// ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  RESULTCONTROLLER  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
// Ce controller affiche les résultats après plusieurs parties
// Il récupère les points et les symboles des joueurs et affiche
// leur score respectifs
public class ResultController {
    @FXML
    private Label player1Label; // phrase qui indique le score du J1
    @FXML
    private Label player2Label; // phrase qui indique le score du J2
    @FXML
    private Label OLabel; // Symbole du J1
    @FXML
    private Label XLabel; // Symbole du J2

    @FXML
    void initialize() {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  INITIALIZE  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Affiche toutes les informations en les recuperant
        // à partir de GameManager
        if (GameManager.getXImage() != null) { // si le symbole est une image
            ImageView imageView = new ImageView(GameManager.getXImage());
            imageView.setFitWidth(60);
            imageView.setFitHeight(60);
            imageView.setPreserveRatio(true);

            XLabel.setGraphic(imageView);
            XLabel.setText("");

        } else { // si le symbole n'est pas une image
            XLabel.setText(GameManager.getXSymbol());
            XLabel.setTextFill(GameManager.getXColor());
        }
        if (GameManager.getOImage() != null) { // si le symbole est une image
            ImageView imageView = new ImageView(GameManager.getOImage());
            imageView.setFitWidth(60);
            imageView.setFitHeight(60);
            imageView.setPreserveRatio(true);

            OLabel.setGraphic(imageView);
            OLabel.setText("");
        } else { // si le symbole n'est pas une image
            OLabel.setText(GameManager.getOSymbol());
            OLabel.setTextFill(GameManager.getOColor());

        }
        player1Label.setTextFill(GameManager.getXColor().deriveColor(0, 1, 1, 0.5));
        player2Label.setTextFill(GameManager.getOColor().deriveColor(0, 1, 1, 0.5));
        player1Label.setText(GameManager.getPlayer1Name() + " " + GameManager.getPlayer1pts() + " pts");
        player2Label.setText(GameManager.getPlayer2Name() + " " + GameManager.getPlayer2pts() + " pts");
    }
    @FXML
    void onContinueButtonClicked(ActionEvent event) {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  ONCONTINUEBUTTONCLICKED  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Ferme la page et laisse l'accès au menu
        ((Stage)(((Button)event.getSource()).getScene().getWindow())).close();
    }

}
