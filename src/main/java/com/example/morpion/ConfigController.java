package com.example.morpion;

import javafx.animation.Animation;
import javafx.animation.FadeTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.io.IOException;
import java.util.Objects;

// ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  CONFIG CONTROLLER  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
// Voici le controller de la page de configuration liée au
// fichier FXML "settings-view.fxml".

// Cette page permet a l'utilisateur de parametrer la partie
// comme il le souhaite, via des Buttons et des TextFields

// Ce controlleur est composé de bouttons radio avec un
// systeme de desactivation des buttons s'il est séléctionné

// Il faut obligatoirement remplir tous les champs disponibles
// pour pouvoir lancer une partie

public class ConfigController {
    // Ces variables servent à savoir si certains boutons ont été
    // séléctionnés, puis leur valeur est ensuite envoyée au GameManager
    private boolean isPlayerNumberSelected; // Si le nombre de joueurs est selectionné
    private boolean arePlayerNamed; // Si les joueurs sont nommés
    private boolean isFirstPlayerSelected; // Si le premier joueur est selectionné
    private boolean isBotLvlSelected; // Si le niveau du bot est selectionné
    private FadeTransition currentBotFade = null;

    @FXML
    private Button buttonCancel; // Permet de revenir au menu
    @FXML
    private Button buttonStart; // Démarre la partie
    @FXML
    private Button onePlayerButton; // Pour choisir mode contre Bot
    @FXML
    private Button twoPlayerButton; // Pour choisir mode 1v1
    @FXML
    private Label player2Label; // Label "Nom du J2"
    @FXML
    private TextField player1TextField; // Permet de fournir un nom au joueur 1
    @FXML
    private TextField player2TextField; // Permet de fournir un nom au joueur 2
    @FXML
    private Button J1Button; // Pour choisir le joueur 1 en premier joueur
    @FXML
    private Button J2Button; // Pour choisir le joueur 2 en premier joueur
    @FXML
    private Button AleatoireButton; // Pour choisir le premier joueur aléatoirement
    @FXML
    private Label configWarning; // Petit label qui indique que des champs n'ont pas été remplis
    @FXML
    private HBox botLevelHBox; // Hbox de la selection du niveau de bot (pour le desactiver/rendre invisible)
    @FXML
    private HBox namePane; // HBox qui contient les TextField pour nommer les joueurs
    @FXML
    private HBox firstPlayerPane; // HBox qui contient la selection du 1er joueur
    @FXML
    private Button lvl1BotButton; // Permet de mettre le niveau du bot a 1
    @FXML
    private Button lvl2BotButton; // Permet de mettre le niveau du bot a 2

    @FXML
    void initialize() {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  INITIALIZE  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧

        // Cette partie permet d'executer des instructions a
        // l'ouverture de la page.

        // Les boutons sont cachés a l'entrée pour eviter la
        // surcharge d'information
        buttonStart.setDisable(true);
        configWarning.setVisible(true);
        botLevelHBox.setVisible(false);
        namePane.setVisible(false);
        firstPlayerPane.setVisible(false);

        // Un ecouteur est ajouté aux TextFields des noms, afin
        // de verifier, à chaque interaction, s'il y a du texte
        // On lance alors la méthode checkPlayerNames()
        player1TextField.textProperty().addListener((obs, oldVal, newVal) -> checkPlayerNames());
        player2TextField.textProperty().addListener((obs, oldVal, newVal) -> checkPlayerNames());
    }
    private void checkPlayerNames() {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  CHECKPLAYERNAMES  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧

        // Cette méthode verifie si les 2 joueurs son nommés, ou un
        // seul si le mode "Bot" est séléctionné, on lance la méthode
        // updateStartButtonState() qui met a jouer l'état du bouton
        // pour lancer la partie
        arePlayerNamed = !player1TextField.getText().isBlank() && (!player2TextField.getText().isBlank() || player2TextField.isDisable());
        updateStartButtonState();
    }

    private void updateStartButtonState() {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  UPDATESTARTBUTTONSTATE  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧

        // Cette méthode met a jour l'état du bouton pour lancer
        // la partie, il se désactive s'il y a un champ qui n'est
        // pas rempli.

        // De plus, un label rouge indique s'il y a encore un champ
        // à remplir
        buttonStart.setDisable(!(isPlayerNumberSelected && arePlayerNamed && isFirstPlayerSelected&& isBotLvlSelected));
        configWarning.setVisible(!(isPlayerNumberSelected && arePlayerNamed && isFirstPlayerSelected && isBotLvlSelected));
    }

    @FXML
    void onButtonCancelClicked(ActionEvent event) throws IOException {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  ONBUTTONCANCELCLICKED  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧

        // Charge la page d'accueil, c'est un bouton de retour au menu
        FXMLLoader fxmlLoader = new FXMLLoader(MorpionApplication.class.getResource("menu-view.fxml"));
        VBox root = fxmlLoader.load();
        Scene scene = new Scene(root);
        Stage stage = (Stage) buttonCancel.getScene().getWindow();
        stage.setTitle("Menu principal");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    void onbuttonStartClicked(ActionEvent event) throws IOException {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  ONBUTTONSRARTCLICKED  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧

        // Cette méthode envoie toutes les informations necessaires au
        // GameManager afin de lancer la partie
        GameManager.setPlayer1Name(player1TextField.getText());
        if (onePlayerButton.isDisable()) {
            GameManager.setPlayer2Name("Bot"); // Nommage automatique du joueur 2 s'il est un bot
            GameManager.setIsPlayer2Bot(true);
        } else {
            GameManager.setPlayer2Name(player2TextField.getText());
            GameManager.setIsPlayer2Bot(false);
        }
        if (Objects.equals(GameManager.getPlayer1Name(), "skillissue")){ // easter egg pour lvl 3 bot
            GameManager.setBotLvl(3);
            System.out.println(GameManager.getBotLvl());
        }
        if (Objects.equals(GameManager.getPlayer1Name(), "ratio")){ // easter egg pour lvl 4 bot
            GameManager.setBotLvl(4);
            System.out.println(GameManager.getBotLvl());
        }
        FXMLLoader fxmlLoader = new FXMLLoader(MorpionApplication.class.getResource("morpion-view.fxml"));
        BorderPane root = fxmlLoader.load();
        Scene scene = new Scene(root);
        Stage stage = (Stage) buttonCancel.getScene().getWindow();
        stage.setTitle("Partie de morpion");
        stage.setScene(scene);
        stage.show();

    }

    // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  GESTION DES BOUTONS RADIO  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧

    // Toute la suite est une gestion de boutons radio, un bouton se
    // désactive s'il est séléctionné et le bouton start est mis a jour
    // automatiquement.
    @FXML
    void onOnePlayerButtonClicked(ActionEvent event) {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  ONONEPLAYERBUTTONCLICKED  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Mode 1 joueur (contre bot)
        if (!onePlayerButton.isDisable() && !twoPlayerButton.isDisable()) {
            namePane.setVisible(true);
            firstPlayerPane.setVisible(true);

            // animation fluide qui fait apparaitre les autres boutons une fois le 1er séléctionnés
            FadeTransition firstPlayerPaneFade = new FadeTransition(Duration.seconds(0.3), firstPlayerPane);
            firstPlayerPaneFade.setFromValue(0);
            firstPlayerPaneFade.setToValue(1);

            FadeTransition namePaneFade = new FadeTransition(Duration.seconds(0.3), namePane);
            namePaneFade.setFromValue(0);
            namePaneFade.setToValue(1);

            namePaneFade.play();
            firstPlayerPaneFade.play();
        }
        onePlayerButton.setDisable(true);
        twoPlayerButton.setDisable(false);
        player2Label.setDisable(true);
        player2TextField.setDisable(true);
        player2TextField.getParent().requestFocus(); // Pour éviter de rediriger le curseur
        player2TextField.setText("Bot");
        isPlayerNumberSelected = true;
        isBotLvlSelected = false;
        botLevelHBox.setVisible(true);
        botLevelHBox.setDisable(false);

        checkPlayerNames();
        updateStartButtonState();

        if (currentBotFade != null && currentBotFade.getStatus() == Animation.Status.RUNNING) {
            currentBotFade.stop();
        }

        currentBotFade = new FadeTransition(Duration.seconds(0.3), botLevelHBox);
        currentBotFade.setFromValue(0);
        currentBotFade.setToValue(1);
        currentBotFade.play();
    }

    @FXML
    void onTwoPlayerButtonClicked(ActionEvent event) {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  ONTWOPLAYERBUTTONCLICKED  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Mode 2 joueurs
        if (!onePlayerButton.isDisable() && !twoPlayerButton.isDisable()) {
            namePane.setVisible(true);
            firstPlayerPane.setVisible(true);

            // animation fluide qui fait apparaitre les autres boutons une fois le 1er séléctionnés
            FadeTransition firstPlayerPaneFade = new FadeTransition(Duration.seconds(0.3), firstPlayerPane);
            firstPlayerPaneFade.setFromValue(0);
            firstPlayerPaneFade.setToValue(1);

            FadeTransition namePaneFade = new FadeTransition(Duration.seconds(0.3), namePane);
            namePaneFade.setFromValue(0);
            namePaneFade.setToValue(1);

            namePaneFade.play();
            firstPlayerPaneFade.play();
        }
        onePlayerButton.setDisable(false);
        twoPlayerButton.setDisable(true);
        player2Label.setDisable(false);
        player2TextField.setDisable(false);
        player2TextField.getParent().requestFocus();
        player2TextField.setText("");
        isPlayerNumberSelected = true;
        isBotLvlSelected = true;
        lvl2BotButton.setDisable(false);
        lvl1BotButton.setDisable(false);
        checkPlayerNames();
        updateStartButtonState();

        if (currentBotFade != null && currentBotFade.getStatus() == Animation.Status.RUNNING) {
            currentBotFade.stop();
        }
        currentBotFade = new FadeTransition(Duration.seconds(0.3), botLevelHBox);
        currentBotFade.setFromValue(1);
        currentBotFade.setToValue(0);
        currentBotFade.setOnFinished(eventAnim -> {
            botLevelHBox.setDisable(true);
            botLevelHBox.setVisible(false);
        });
        currentBotFade.play();
    }

    @FXML
    void onJ1ButtonClicked(ActionEvent event) {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  ONJ1BUTTONCLICKED  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Choix joueur 1 en premier joueur
        J1Button.setDisable(true);
        J2Button.setDisable(false);
        AleatoireButton.setDisable(false);
        buttonStart.setDisable(false);
        GameManager.setFirstPlayer("J1");
        isFirstPlayerSelected = true;

        checkPlayerNames();
        updateStartButtonState();
    }

    @FXML
    void onJ2ButtonClicked(ActionEvent event) {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  ONJ2BUTTONCLICKED  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Choix joueur 2 en premier joueur
        J1Button.setDisable(false);
        J2Button.setDisable(true);
        AleatoireButton.setDisable(false);
        GameManager.setFirstPlayer("J2");
        isFirstPlayerSelected = true;

        checkPlayerNames();
        updateStartButtonState();
    }

    @FXML
    void onAleatoireButtonClicked(ActionEvent event) {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  ONALEATOIREBUTTONCLICKED  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Choix mode aléatoire
        J1Button.setDisable(false);
        J2Button.setDisable(false);
        AleatoireButton.setDisable(true);
        GameManager.setFirstPlayer("Aleatoire");
        isFirstPlayerSelected = true;

        checkPlayerNames();
        updateStartButtonState();
    }

    @FXML
    void onLvl1botButtonClicked(ActionEvent event) {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  ONLVL1BOTBUTTONCLICKED  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Choix niveau bot 1
        lvl1BotButton.setDisable(true);
        lvl2BotButton.setDisable(false);
        player2TextField.getParent().requestFocus();
        isBotLvlSelected = true;
        GameManager.setBotLvl(1);
        updateStartButtonState();
    }

    @FXML
    void onLvl2botButtonClicked(ActionEvent event) {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  ONLVL2BOTBUTTONCLICKED  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Choix niveau bot 2
        lvl2BotButton.setDisable(true);
        lvl1BotButton.setDisable(false);
        player2TextField.getParent().requestFocus();
        isBotLvlSelected = true;
        GameManager.setBotLvl(2);
        updateStartButtonState();
    }


}
