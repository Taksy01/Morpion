package com.example.morpion;

import javafx.animation.*;

import javafx.geometry.Bounds;
import javafx.geometry.Point2D;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.*;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;
import javafx.scene.control.Button;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.io.IOException;
import java.net.URL;
import java.util.*;

// ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  MORPION CONTROLLER  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
// Ce controller permet la gestion d'une partie de morpion,
// il récupère les variables à partir de GameManager pour
// lancer une partie selon la configuration demandée par
// l'utilisateur

// Ce controller contient beaucoup d'animation pour donner
// plus de fluidité à l'application
public class MorpionController {
    private int nbTour; // compte le "nombre de tours", ce qui permet de connaitre le joueur qui doit jouer
    private boolean canAnimate; // permet de savoir si une animation peut être lancée, sinon on attend
    private boolean matchNull; // savoir s'il y a match null
    private boolean isBotPlaying = false; // permet de bloquer le joueur si le bot joue
    private PauseTransition botPause; // pause quand le bot joue

    private String[][] plat = new String[3][3]; // plateau de jeu pour la gestion de victoire plus simple
    @FXML
    private Button button00, button01, button02, button10, button11, button12, button20, button21, button22; // 9 boutons du plateau
    @FXML
    private Button buttonQuitter; // retour au menu principal
    @FXML
    private Label tourLabel; // label qui indique le joueur qui doit jouer
    @FXML
    private Label tourLabel2; // label "au tour de:"
    @FXML
    private GridPane gameGrid; // grille qui contient les boutons de jeu
    @FXML
    private Button resetButton; // permet de reset le plateau de jeu
    @FXML
    private Button regleButton; // affiche les règles
    @FXML
    private Label player1NameLabel; // affiche le nom du joueur 1
    @FXML
    private Label player2NameLabel; // affiche le nom du joueur 2
    @FXML
    private HBox winnerPane; // Hbox qui se dévoile quand c'est la fin d'une partie
    @FXML
    private Label winnerName; // Affiche le nom du gagnant
    @FXML
    private Label winnerLabel; // Affiche "a gagné!" à côté du nom du gagnant
    @FXML
    private Button winLeaveButton; // pour revenir au menu après avoir gagné
    @FXML
    private Button winReplayButton; // pour rejouer après avoir gagné
    @FXML
    private Button buttonName; // pour ouvrir la page de modification de nom
    @FXML
    private Label player1PtsLabel; // indique les points du joueur 1
    @FXML
    private Label player2PtsLabel; // indique les points du joueur 2
    @FXML
    private Label XSymbolLabel; // affiche le symbole du joueur 1
    @FXML
    private Label OSymbolLabel; // affiche le symbole du joueur 2
    @FXML
    private Pane overlayPane; // permet de dessiner une ligne par-dessus la grille quand quelqu'un gagne
    URL startURL = getClass().getResource("/com/example/morpion/Sounds/Start.mp3");
    Media start = new Media(startURL.toString());

    URL PlacementURL = getClass().getResource("/com/example/morpion/Sounds/Placement.mp3");
    Media placement = new Media(PlacementURL.toString());

    URL ResetURL = getClass().getResource("/com/example/morpion/Sounds/Reset.mp3");
    Media reset = new Media(ResetURL.toString());

    URL MatchNullURL = getClass().getResource("/com/example/morpion/Sounds/MatchNull.mp3");
    Media matchNullSound = new Media(MatchNullURL.toString());

    URL VictoryURL = getClass().getResource("/com/example/morpion/Sounds/victory.mp3");
    Media victory = new Media(VictoryURL.toString());

    MediaPlayer mediaPlayer;

    @FXML
    void initialize() {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  INITIALIZE  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Méthode qui se lance à l'ouverture de la page et
        // met en place tous les éléments nécessaires pour la
        // partie

        mediaPlayer = new MediaPlayer(start);
        mediaPlayer.setVolume(0.12);
        mediaPlayer.play();

        canAnimate = true;
        matchNull = false;
        // Symboles par défaut s'il n'y a pas eu de paramètres
        if (GameManager.getXSymbol()==null){
            GameManager.setXSymbol("X");
        }
        if (GameManager.getOSymbol()==null){
            GameManager.setOSymbol("O");
        }
        if (GameManager.getXColor()==null){
            GameManager.setXColor(Color.web("#4287f5"));
        }
        if (GameManager.getOColor()==null){
            GameManager.setOColor(Color.web("#d10000"));
        }
        if (GameManager.getXFont()==null){
            GameManager.setXFont("Poppins");
        }
        if (GameManager.getOFont()==null){
            GameManager.setOFont("Poppins");
        }
        // Initialisation des points a 0
        GameManager.setPlayer1pts(0);
        GameManager.setPlayer2pts(0);
        player1PtsLabel.setText(GameManager.getPlayer1pts() + " pts");
        player2PtsLabel.setText(GameManager.getPlayer2pts() + " pts");
        player1NameLabel.setText(GameManager.getPlayer1Name());
        player2NameLabel.setText(GameManager.getPlayer2Name());

        // Placement des symboles selon les paramètres
        setXSymbol(XSymbolLabel,60, false);
        setOSymbol(OSymbolLabel,60, false);
        player1PtsLabel.setTextFill(GameManager.getXColor().deriveColor(0, 1, 1, 0.5));
        player2PtsLabel.setTextFill(GameManager.getOColor().deriveColor(0, 1, 1, 0.5));
        winnerName.setStyle(winnerName.getStyle() + "-fx-font-size: 30;");

        // On cache les informations qui n'apparaissent qu'à la fin
        winnerPane.setVisible(false);
        winLeaveButton.setVisible(false);
        winReplayButton.setVisible(false);

        // On lance le premier coup et on indique qui doit jouer
        getFirstMove();
    }

    public void setXSymbol(Labeled node, double size, boolean zoom) {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  SETXSYMBOL  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Place le symbole du joueur 1 dans un label ou une
        // image si l'utilisateur en a importé une
        if (GameManager.getXImage() != null) { // s'il y a une image
            ImageView imageView = new ImageView(GameManager.getXImage());
            imageView.setFitWidth(size * 0.9);
            imageView.setFitHeight(size * 0.9);
            imageView.setPreserveRatio(true);
            if (zoom){
                imageView.setScaleX(0);
                imageView.setScaleY(0);
                mediaPlayer = new MediaPlayer(placement);
                mediaPlayer.setVolume(0.2);
                mediaPlayer.play();
            }
            StackPane stackPane = new StackPane(imageView);

            node.setMinSize(size, size);
            node.setMaxSize(size, size);

            node.setGraphic(stackPane);
            node.setText("");

            // On lance une animation si c'est le symbole d'un bouton du plateau
            if (zoom){
                ScaleTransition scaleTransition = new ScaleTransition(Duration.millis(100), imageView);
                scaleTransition.setFromX(0);
                scaleTransition.setFromY(0);
                scaleTransition.setToX(0.9);
                scaleTransition.setToY(0.9);
                scaleTransition.setCycleCount(1);
                scaleTransition.setInterpolator(Interpolator.SPLINE(0.25, 0.1, 0.25, 1));
                scaleTransition.play();
            }
        } else { // s'il n'y a pas d'image
            Text text = new Text(GameManager.getXSymbol());
            text.setStyle(text.getStyle()+"-fx-fill: "+colorToHex(GameManager.getXColor())+";");
            text.setStyle(text.getStyle()+"-fx-font-family: '"+GameManager.getXFont()+"';");
            if (zoom){
                text.setScaleX(0);
                text.setScaleY(0);
                mediaPlayer = new MediaPlayer(placement);
                mediaPlayer.setVolume(0.2);
                mediaPlayer.play();
            }
            StackPane stackPane = new StackPane(text);
            stackPane.setMinSize(size, size);
            stackPane.setMaxSize(size, size);

            node.setGraphic(stackPane);
            node.setText("");
            node.setMinSize(size, size);
            node.setMaxSize(size, size);

            // On lance une animation si c'est le symbole d'un bouton du plateau
            if (zoom) {
                ScaleTransition scaleTransition = new ScaleTransition(Duration.millis(100), text);
                scaleTransition.setFromX(0);
                scaleTransition.setFromY(0);
                scaleTransition.setToX(1);
                scaleTransition.setToY(1);
                scaleTransition.setCycleCount(1);
                scaleTransition.setInterpolator(Interpolator.SPLINE(0.25, 0.1, 0.25, 1));
                scaleTransition.play();

            }
        }
    }
    public void setOSymbol(Labeled node, double size, boolean zoom) {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  SETOSYMBOL  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Place le symbole du joueur 2 dans un label ou une
        // image si l'utilisateur en a importé une
        if (GameManager.getOImage() != null) { // s'il y a une image
            ImageView imageView = new ImageView(GameManager.getOImage());
            imageView.setFitWidth(size * 0.9);
            imageView.setFitHeight(size * 0.9);
            imageView.setPreserveRatio(true);
            if (zoom){
                imageView.setScaleX(0);
                imageView.setScaleY(0);
                mediaPlayer = new MediaPlayer(placement);
                mediaPlayer.setVolume(0.2);
                mediaPlayer.play();
            }
            StackPane stackPane = new StackPane(imageView);

            node.setMinSize(size, size);
            node.setMaxSize(size, size);

            node.setGraphic(stackPane);
            node.setText("");

            // On lance une animation si c'est le symbole d'un bouton du plateau
            if (zoom){
                ScaleTransition scaleTransition = new ScaleTransition(Duration.millis(100), imageView);
                scaleTransition.setFromX(0);
                scaleTransition.setFromY(0);
                scaleTransition.setToX(0.9);
                scaleTransition.setToY(0.9);
                scaleTransition.setCycleCount(1);
                scaleTransition.setInterpolator(Interpolator.SPLINE(0.25, 0.1, 0.25, 1));
                scaleTransition.play();
            }
        } else { // s'il n'y a pas d'image
            Text text = new Text(GameManager.getOSymbol());
            text.setStyle(text.getStyle()+"-fx-fill: "+colorToHex(GameManager.getOColor())+";");
            text.setStyle(text.getStyle()+"-fx-font-family: '"+GameManager.getOFont()+"';");
            if (zoom){
                text.setScaleX(0);
                text.setScaleY(0);
                mediaPlayer = new MediaPlayer(placement);
                mediaPlayer.setVolume(0.2);
                mediaPlayer.play();
            }
            StackPane stackPane = new StackPane(text);
            stackPane.setMinSize(size, size);
            stackPane.setMaxSize(size, size);

            node.setGraphic(stackPane);
            node.setText("");
            node.setMinSize(size, size);
            node.setMaxSize(size, size);
            // On lance une animation si c'est le symbole d'un bouton du plateau

            if (zoom) {
                ScaleTransition scaleTransition = new ScaleTransition(Duration.millis(100), text);
                scaleTransition.setFromX(0);
                scaleTransition.setFromY(0);
                scaleTransition.setToX(1);
                scaleTransition.setToY(1);
                scaleTransition.setCycleCount(1);
                scaleTransition.setInterpolator(Interpolator.SPLINE(0.25, 0.1, 0.25, 1));
                scaleTransition.play();
            }
        }
    }

    private void getFirstMove() {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  GETFIRSTMOVE  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Joue le premier coup si le mode "bot" est sélectionné
        // et que le bot commence

        // Met à jour le label du tour pour indiquer quel joueur
        // doit jouer
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                resetButtonsAnimation(getButton(i, j));
                plat[i][j] = "";
            }
        }
        switch (GameManager.getFirstPlayer()) {
            case "J1":
                setXSymbol(tourLabel,60, false);
                break;
            case "J2":
                setOSymbol(tourLabel,60, false);
                nbTour++;
                if (GameManager.getIsPlayer2Bot()) {
                    botPlay();
                }
                break;
            case "Aleatoire":
                Random rdm = new Random();
                if (rdm.nextInt(2) == 1) {
                    setXSymbol(tourLabel,60, false);
                } else {
                    setOSymbol(tourLabel,60, false);
                    nbTour++;
                    if (GameManager.getIsPlayer2Bot()) {
                        botPlay();
                    }
                }
                break;
        }
    }

    @FXML
    void onRegleButtonClicked(ActionEvent event) throws IOException {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  ONREGLEBUTTONCLICKED  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Affiche la page des règles en fenêtre modale
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("regles-view.fxml"));
        VBox root = fxmlLoader.load();
        Stage stage = new Stage();
        stage.initOwner(regleButton.getScene().getWindow());
        stage.setTitle("Règles du jeu");
        stage.initModality(Modality.WINDOW_MODAL);
        stage.initStyle(StageStyle.DECORATED);
        stage.setResizable(false);
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    void onLeaveButtonClicked(ActionEvent event) throws IOException {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  ONLEAVEBUTTONCLICKED  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Affiche une fenetre modale de confirmation pour quitter,
        // avant de revenir au menu principal
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.initModality(Modality.WINDOW_MODAL);
        alert.initOwner(buttonQuitter.getScene().getWindow());
        alert.setTitle("Confirmation");
        alert.setHeaderText("Êtes-vous sûr de vouloir quitter ?");
        Optional<ButtonType> result = alert.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            FXMLLoader fxmlLoader = new FXMLLoader(MorpionApplication.class.getResource("menu-view.fxml"));
            VBox root = fxmlLoader.load();
            Scene scene = new Scene(root);
            Stage stage = (Stage) buttonQuitter.getScene().getWindow();
            stage.setTitle("Menu principal");
            stage.setScene(scene);
            stage.show();

            FXMLLoader fxmlLoaderRes = new FXMLLoader(getClass().getResource("result-view.fxml"));
            VBox res = fxmlLoaderRes.load();
            Scene resScene = new Scene(res);
            Stage resStage = new Stage();
            resStage.setTitle("Résultats");
            resStage.initModality(Modality.WINDOW_MODAL);
            resStage.initStyle(StageStyle.DECORATED);
            resStage.setResizable(false);
            resStage.setScene(resScene);
            resStage.initOwner(stage);
            resStage.show();
        } else {
            alert.close();
        }
    }

    @FXML
    void onButtonNameClicked(ActionEvent event) throws IOException {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  ONBUTTONNAMECLICKED  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Ouvre la page qui permet de modifier les noms des joueurs
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("name-config-view.fxml"));
        VBox root = fxmlLoader.load();
        NameConfigController nameConfigController = fxmlLoader.getController();
        nameConfigController.setParentController(this);
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.initOwner(buttonName.getScene().getWindow());
        stage.setTitle("Changer les noms");
        stage.initModality(Modality.WINDOW_MODAL);
        stage.initStyle(StageStyle.DECORATED);
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    void onResetButtonClicked(ActionEvent event) {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  ONRESETBUTTONCLICKED  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Reinitialise le plateau et les coups des joueurs et lance une
        // animation fluide pour indiquer un feedback

        // On arrête la pause du bot quand il joue pour éviter de
        // superposer des actions
        if (canAnimate) {
            if (botPause != null) {
                botPause.stop();
            }
            isBotPlaying = false;
            for (Node node : gameGrid.getChildren()) {
                if (node instanceof Button button) {
                    button.setGraphic(null);
                    button.setText("");
                }
            }
            resetAnimation();
            nbTour = 0;
            getFirstMove();
            mediaPlayer = new MediaPlayer(reset);
            mediaPlayer.setVolume(0.2);
            mediaPlayer.play();
        }
    }

    @FXML
    void onPlatButtonClicked(ActionEvent event) {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  ONPLATBUTTONCLICKED  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Méthode qui s'execute quand un bouton du plateau est cliqué,
        // elle permet au joueur de jouer leur coup ou au bot de jouer
        // son coup

        // La méthode met à jour "plat[][]" en parallele du jeu pour
        // assurer la gestion de victoire.

        if (isBotPlaying || checkVictory()) return; // on empêche de jouer si le bot joue ou s'il y a une victoire

        Button button = (Button) event.getSource();
        Integer row = GridPane.getRowIndex(button);
        Integer col = GridPane.getColumnIndex(button);
        if (row == null) row = 0;
        if (col == null) col = 0;

        if (plat[row][col].isEmpty()) { // a chaque coup, on met a jour le label qui indique le joueur qui doit jouer
            if (nbTour % 2 == 0) {
                setXSymbol(button,100, true);
                plat[row][col] = "X";
                if (!checkVictory()) {
                    tourLabel.setGraphic(null);
                    setOSymbol(tourLabel,60, false);
                }
            } else {
                setOSymbol(button,100, true);
                plat[row][col] = "O";
                if (!checkVictory()) {
                    setXSymbol(tourLabel,60, false);
                }
            }
            nbTour++; // incrémentation du nombre de tours
            displayGrid(); // debuggage pour voir la grille en console
            checkGameEnd(); // verification de fin de partie après chaque coup

            if (GameManager.getIsPlayer2Bot() && !checkVictory() && !matchNull) { // bot qui joue s'il peut
                botPlay();
            }
        }

    }

    private void displayGrid() {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  DISPLAYGRID  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // permet de debugger pour afficher la grille qui sert
        // aux calculs internes
        for (int y = 0; y < 3; y++) {
            for (int x = 0; x < 3; x++) {
                if (plat[y][x].isEmpty()) {
                    System.out.print(" ");
                } else {
                    System.out.print(plat[y][x]);
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    private void botPlay() {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  BOTPLAY  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Méthode qui permet au bot de jouer son coup selon
        // son niveau

        // Elle utilise l'algorithme de minimax qui teste
        // chaque coup et qui fini la partie en testant
        // toutes les combinaisons de fin possible, et renvoie
        // un score en fonction de la rentabilité du coup.

        isBotPlaying = true; // on empêche toute action du joueur
        botPause = new PauseTransition(Duration.seconds(0.8));
        botPause.setOnFinished(event -> {
            int lvl = GameManager.getBotLvl();
            int[] move;

            if (lvl == 1) { // niveau 1 coup aléatoires
                move = getRandomMove();
                makeBotMove(move[0], move[1]);
            } else if (lvl == 2) { // niveau 2 meilleur coup (minimax)
                move = getBestMove(plat);
                makeBotMove(move[0], move[1]);
            } else if (lvl == 3) { // niveau 3 deux aléatoires coups par tour
                move = getRandomMove();
                makeBotMove(move[0], move[1]);

                if (checkVictory()) { // on arrête si le bot gagne pendant un des deux coups
                    endBotTurn();
                    return;
                }

                setXSymbol(tourLabel,60, false);

                // Pause qui permet la fluidité
                PauseTransition secondPause = new PauseTransition(Duration.seconds(0.3));
                secondPause.setOnFinished(pauseEvent -> {
                    int[] secondMove = getRandomMove();;
                    makeBotMove(secondMove[0], secondMove[1]);
                    if (!checkVictory()) {
                        setXSymbol(tourLabel,60, false);
                    }
                    endBotTurn();
                });
                secondPause.play();
                return;
            } else if (lvl == 4) { // niveau 4 20 coups aléatoires
                move = getRandomMove();;
                makeBotMove(move[0], move[1]);

                if (checkVictory()) { // on arrête si le bot gagne au premier coup
                    endBotTurn();
                    return;
                }

                setXSymbol(tourLabel,60, false);

                final int totalMoves = 20; // mais on peut mettre plus (mais pourquoi faire?)
                final int[] currentMove = {1};

                PauseTransition loopPause = new PauseTransition(Duration.seconds(0.3));
                loopPause.setOnFinished(pauseEvent -> {
                    if (currentMove[0] >= totalMoves) {
                        endBotTurn();
                        return;
                    }

                    int[] nextMove = getRandomMove();
                    makeBotMove(nextMove[0], nextMove[1]);

                    if (checkVictory()) {  // on arrête si le bot gagne pendant un des 20 coups
                        endBotTurn();
                        return;
                    }

                    setXSymbol(tourLabel,60, false);

                    currentMove[0]++;
                    loopPause.playFromStart();
                });
                loopPause.play();
                return;
            }

            if (lvl == 1 || lvl == 2) {
                setXSymbol(tourLabel,60, false);
                endBotTurn();
            }
        });

        botPause.play();
    }

    private int[] getRandomMove() {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  GETRANDOMMOVE  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Permet au bot de jouer un coup aléatoire sur le plateau
        // si la case n'est pas deja remplie

        List<int[]> emptyButtons = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (plat[i][j].isEmpty()) {
                    emptyButtons.add(new int[]{i, j});
                }
            }
        }
        if (emptyButtons.isEmpty()) return new int[]{-1, -1};
        return emptyButtons.get(new Random().nextInt(emptyButtons.size()));
    }

    private void endBotTurn() {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  ENDBOTTURN  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // met fin au tour du bot et incrémente le nombre de
        // tours et vérifie si le bot a gagné
        nbTour++;
        displayGrid();
        checkGameEnd();
        isBotPlaying = false;
    }

    private void makeBotMove(int i, int j) {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  MAKEBOTMOVE  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Place le coup du joueur sur le plateau
        Button button = getButton(i, j);
        if (button != null) {
            setOSymbol(button,100, true);
            plat[i][j] = "O";
        }
    }

    private int[] getBestMove(String[][] board) {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  MAKEBOTMOVE  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Permet au bot de jouer le meilleur coup grace a
        // l'algorithme de minimax qui parcourt les issues
        // de la partie de manniere recursive
        int bestScore = Integer.MIN_VALUE; // on initialise a un score de coup super bas
        int[] move = {-1, -1};

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j].isEmpty()) {
                    board[i][j] = "O";
                    int score = minimax(board, false); // on lance le parcourt d'issue de la partie
                    board[i][j] = "";

                    if (score > bestScore) {
                        bestScore = score;
                        move = new int[]{i, j};  // on garde le coup qui a donné le meilleur score
                    }
                }
            }
        }
        return move;
    }

    private int minimax(String[][] board, boolean isBot) {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  MINIMAX  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Le bot analyse toutes les issues de chaque coup et
        // renvoie un score selon la rentabilité du coup de
        // manière recursive
        String winner = checkWinner(board);
        int bestScore = isBot ? Integer.MIN_VALUE : Integer.MAX_VALUE;

        if (winner != null) {
            switch (winner) {
                case "O":
                    return 1;
                case "X":
                    return -1;
                case "match null":
                    return 0;
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == null || board[i][j].isEmpty()) {
                    board[i][j] = isBot ? "O" : "X";
                    int score = minimax(board, !isBot); // on continue de regarder les issues du coup joué
                    board[i][j] = "";

                    if (isBot) {
                        if (score > bestScore) {
                            bestScore = score;
                        }
                    } else {
                        if (score < bestScore) {
                            bestScore = score;
                        }
                    }
                }
            }
        }
        return bestScore;
    }
    public boolean checkVictory() {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  CHECKVICTORY  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Méthode qui permet de detecter s'il y a une victoire

        // horizontal
        for (int i = 0; i < 3; i++) {
            if (!plat[i][0].isEmpty() && plat[i][0].equals(plat[i][1]) && plat[i][1].equals(plat[i][2])) {
                return true;
            }
        }
        // vertical
        for (int i = 0; i < 3; i++) {
            if (!plat[0][i].isEmpty() && plat[0][i].equals(plat[1][i]) && plat[1][i].equals(plat[2][i])) {
                return true;
            }
        }
        // diagonal
        if (!plat[0][0].isEmpty() && plat[0][0].equals(plat[1][1]) && plat[1][1].equals(plat[2][2]) || !plat[0][2].isEmpty() && plat[0][2].equals(plat[1][1]) && plat[1][1].equals(plat[2][0])) {
            return true;
        }
        return false;
    }

    private String checkWinner(String[][] board) {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  CHECKWINNER  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Méthode qui permet de savoir QUI a gagné
        boolean matchNull = true;
        for (int i = 0; i < 3; i++) {
            // horizontal
            if (!board[i][0].isEmpty() && board[i][0].equals(board[i][1]) && board[i][1].equals(board[i][2]))
                return board[i][0];
            // vertical
            if (!board[0][i].isEmpty() && board[0][i].equals(board[1][i]) && board[1][i].equals(board[2][i]))
                return board[0][i];
        }
        // diagonal
        if (!board[0][0].isEmpty() && board[0][0].equals(board[1][1]) && board[1][1].equals(board[2][2]))
            return board[0][0];

        if (!board[0][2].isEmpty() && board[0][2].equals(board[1][1]) && board[1][1].equals(board[2][0]))
            return board[0][2];


        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j].isEmpty()) {
                    matchNull = false;
                }
            }
        }

        if (matchNull) {
            return "match null";
        } else {
            return null;
        }
    }

    private void checkGameEnd() {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  CHECKGAMEEND  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Méthode qui permet de savoir s'il y a une victoire ou
        // un match null et qui affiche les informations et
        // animations de fin de partie

        if (checkVictory()) { // s'il y a une victoire
            colorLine(getVictoryLine());
            String winner = (nbTour % 2 == 0) ? "O" : "X"; // on dit qui a gagné selon le nombre de tour au moment de la victoire
            System.out.println(winner + " a gagné !");
            winnerLabel.setText("a gagné !");
            if (winner == "X") {
                winnerName.setText(player1NameLabel.getText());
                winnerName.setTextFill(GameManager.getXColor());
                GameManager.setPlayer1pts(GameManager.getPlayer1pts()+1);
                player1PtsLabel.setText(Integer.toString(GameManager.getPlayer1pts()) + " pts");
                mediaPlayer = new MediaPlayer(victory);
                mediaPlayer.setVolume(0.2);
                mediaPlayer.play();
            }
            if (winner == "O") {
                winnerName.setText(player2NameLabel.getText());
                winnerName.setTextFill(GameManager.getOColor());
                GameManager.setPlayer2pts(GameManager.getPlayer2pts()+1);
                player2PtsLabel.setText(Integer.toString(GameManager.getPlayer2pts()) + " pts");
                mediaPlayer = new MediaPlayer(victory);
                mediaPlayer.setVolume(0.2);
                mediaPlayer.play();
            }
            winnerName.setStyle(winnerName.getStyle() + "-fx-font-weight: 800;");
            winAnimation();
        }
        if (checkMatchNull() && !checkVictory()) { // s'il y a match null
            mediaPlayer = new MediaPlayer(matchNullSound);
            mediaPlayer.setVolume(0.2);
            mediaPlayer.play();
            winnerLabel.setText("Match null!");
            winnerName.setTextFill(Color.web("#ffc800"));
            winnerName.setStyle(winnerName.getStyle() + "-fx-font-weight: 800;");
            winnerName.setText("Oh !");
            winAnimation();
            matchNull = true;
            System.out.println("Match null");
        }
    }

    public boolean checkMatchNull() {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  CHECKMATCHNULL  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Méthode qui permet de savoir s'il y a match null
        // (si toutes les cases sont remplie mais qu'il n'y a pas de victoire)
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (plat[i][j].isEmpty()) {
                    return false;
                }
            }
        }
        return true;
    }

    public int[][] getVictoryLine() {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  GETVICTORYLINE  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Méthode qui permet de recuperer la ligne
        // victorieuse pour appliquer une animation dessus

        // horizontal
        for (int i = 0; i < 3; i++) {
            if (!plat[i][0].isEmpty() && plat[i][0].equals(plat[i][1]) && plat[i][1].equals(plat[i][2])) {
                return new int[][]{{i, 0}, {i, 1}, {i, 2}};
            }
        }
        // vertical
        for (int i = 0; i < 3; i++) {
            if (!plat[0][i].isEmpty() && plat[0][i].equals(plat[1][i]) && plat[1][i].equals(plat[2][i])) {
                return new int[][]{{0, i}, {1, i}, {2, i}};
            }
        }
        // diagonal
        if (!plat[0][0].isEmpty() && plat[0][0].equals(plat[1][1]) && plat[1][1].equals(plat[2][2])) {
            return new int[][]{{0, 0}, {1, 1}, {2, 2}};
        }
        if (!plat[0][2].isEmpty() && plat[0][2].equals(plat[1][1]) && plat[1][1].equals(plat[2][0])) {
            return new int[][]{{0, 2}, {1, 1}, {2, 0}};
        }

        return null;
    }
    private Button getButton(int row, int col) {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  GETBUTTON  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Permet de recuperer le nom d'un bouton grace a son
        // placement dans la grille
        String id = "button" + col + row;
        return switch (id) {
            case "button00" -> button00;
            case "button01" -> button01;
            case "button02" -> button02;
            case "button10" -> button10;
            case "button11" -> button11;
            case "button12" -> button12;
            case "button20" -> button20;
            case "button21" -> button21;
            case "button22" -> button22;
            default -> null;
        };
    }
    public void updateLabels(String player1Name, String player2Name) {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  UPDATELABELS  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // permet de mettre à jour dynamiquement le nom des
        // joueurs après les avoir modifiés
        player1NameLabel.setText(player1Name);
        player2NameLabel.setText(player2Name);
    }

    public static String colorToHex(Color color) {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  COLORTOHEX  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Convertie une Color color en code hexadecimal String
        int r = (int) (color.getRed() * 255);
        int g = (int) (color.getGreen() * 255);
        int b = (int) (color.getBlue() * 255);
        return String.format("#%02X%02X%02X", r, g, b);
    }

    // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  ANIMATIONS  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
    // Les méthodes qui suivent permettent d'animer les
    // éléments pour une meilleure fluidité

    // Elle utilise les classes de Transition, qui permet de
    // modification de couleur/placement/taille de manière
    // indépendante sans avoir d'impact sur la structure
    // de la vue.

    private void colorLine(int[][] positions) {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  COLORLINE  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Colorie la ligne victorieuse et trace la ligne
        for (int[] pos : positions) {
            lineAnimation(getButton(pos[0], pos[1]));
        }
        PauseTransition pause = new PauseTransition(Duration.seconds(0.9));
        pause.setOnFinished(e -> {

            drawWinningLine(
                    Objects.requireNonNull(getButton(positions[0][0], positions[0][1])),
                    Objects.requireNonNull(getButton(positions[2][0], positions[2][1]))
            );
        });
        pause.play();
    }

    private void drawWinningLine(Button startButton, Button endButton) {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  DRAWWINNINGLINE  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Dessine une ligne sur la ligne victorieuse par-dessus les symboles
        // Avec une animation fluide et un gradient de vert

        Bounds startBounds = startButton.localToScene(startButton.getBoundsInLocal());
        Bounds endBounds = endButton.localToScene(endButton.getBoundsInLocal());

        double startX = (startBounds.getMinX() + startBounds.getMaxX()) / 2;
        double startY = (startBounds.getMinY() + startBounds.getMaxY()) / 2;
        double endX = (endBounds.getMinX() + endBounds.getMaxX()) / 2;
        double endY = (endBounds.getMinY() + endBounds.getMaxY()) / 2;

        Point2D startPoint = overlayPane.sceneToLocal(startX, startY);
        Point2D endPoint = overlayPane.sceneToLocal(endX, endY);

        Path path = new Path(); // Path pour tracer la ligne au lieu de l'étendre avec l'objet "Line"
        path.getElements().add(new MoveTo(startPoint.getX(), startPoint.getY()));
        path.getElements().add(new LineTo(endPoint.getX(), endPoint.getY()));
        path.setStrokeWidth(6);
        path.setStrokeLineCap(StrokeLineCap.ROUND);

        path.setStroke(new LinearGradient(
                0, 0, 1, 1, true, CycleMethod.NO_CYCLE,
                new Stop(0, Color.web("#2bff2f",0.6)),
                new Stop(1, Color.web("#d8ff2b",0.6))
        ));

        DropShadow shadow = new DropShadow();
        shadow.setColor(Color.color(0, 0, 0, 0.3));
        shadow.setRadius(15);
        shadow.setOffsetX(0);
        shadow.setOffsetY(0);
        shadow.setSpread(0.5);
        path.setEffect(shadow);

        path.setMouseTransparent(true);
        overlayPane.getChildren().add(path);
        overlayPane.toFront();

        double dx = endPoint.getX() - startPoint.getX(); // recuperation des extremités de la ligne à tracer
        double dy = endPoint.getY() - startPoint.getY();
        double length = Math.sqrt(dx * dx + dy * dy);

        path.getStrokeDashArray().addAll(length, length);
        path.setStrokeDashOffset(length);

        Timeline drawAnim = new Timeline(
                new KeyFrame(Duration.ZERO,
                        new KeyValue(path.strokeDashOffsetProperty(), length)),
                new KeyFrame(Duration.millis(1500),
                        new KeyValue(path.strokeDashOffsetProperty(), 0, Interpolator.SPLINE(0.25, 0.1, 0.25, 1)))
        );
        drawAnim.play();

        FadeTransition pulse = new FadeTransition(Duration.seconds(1.2), path);
        pulse.setFromValue(1.0);
        pulse.setToValue(0.8);
        pulse.setCycleCount(Animation.INDEFINITE);
        pulse.setAutoReverse(true);
        pulse.play();
    }

    private void lineAnimation(Button button) {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  LINEANIMATION  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Colorie le fond des cases de la ligne victorieuse et
        // colorie le texte également
        FadeTransition fadeIn = new FadeTransition(Duration.seconds(0.4), button);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1.0);
        button.setStyle(button.getStyle() + "-fx-background-color: #e9ffbf;");

        Node graphic = button.getGraphic();
        if (graphic instanceof StackPane stackPane) {
            for (Node child : stackPane.getChildren()) {
                if (child instanceof Text text) {
                    text.setStyle(text.getStyle()+"-fx-fill: #4c8a00;");
                    break;
                }
            }
        }
        fadeIn.play();
    }

    private void resetButtonsAnimation(Button button) {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  RESETANIMATION  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Met les boutons colorés a blanc
        FadeTransition fadeIn = new FadeTransition(Duration.seconds(0.4), button);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1.0);
        button.setStyle(button.getStyle() + "-fx-background-color: #ffffff;");
        button.setStyle(button.getStyle() + "-fx-text-fill: #ffffff;");
        fadeIn.play();
    }

    private void winAnimation() {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  WINANIMATION  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Animation fluide qui fait dezoomer/bouger la grille de
        // jeu et fait disparaitre les element non necessaire à
        // l'écran de fin

        // Fait également apparaitre le Label qui indique le joueur
        // Gagnant

        ScaleTransition gridScaleTransition = new ScaleTransition(Duration.seconds(0.5), gameGrid);
        gridScaleTransition.setInterpolator(Interpolator.SPLINE(0.25, 0.1, 0.25, 1));
        gridScaleTransition.setFromX(1);
        gridScaleTransition.setFromY(1);
        gridScaleTransition.setToX(0.75);
        gridScaleTransition.setToY(0.75);

        ScaleTransition winnerScaleTransition = new ScaleTransition(Duration.seconds(0.5), winnerPane);
        winnerScaleTransition.setInterpolator(Interpolator.SPLINE(0.25, 0.1, 0.25, 1));
        winnerScaleTransition.setFromX(1);
        winnerScaleTransition.setFromY(1);
        winnerScaleTransition.setToX(1.6);
        winnerScaleTransition.setToY(1.6);

        TranslateTransition gridTranslateTransition = new TranslateTransition(Duration.seconds(1), gameGrid);
        gridTranslateTransition.setInterpolator(Interpolator.SPLINE(0.25, 0.1, 0.25, 1));
        gridTranslateTransition.setByY(30);

        TranslateTransition winnerPaneTranslateTransition = new TranslateTransition(Duration.seconds(1.5), winnerPane);
        winnerPaneTranslateTransition.setInterpolator(Interpolator.SPLINE(0.25, 0.1, 0.25, 1));
        winnerPaneTranslateTransition.setByY(30);

        FadeTransition tourLabelPaneTransition = new FadeTransition(Duration.seconds(0.3), tourLabel);
        tourLabelPaneTransition.setFromValue(1.0);
        tourLabelPaneTransition.setToValue(0.0);

        FadeTransition tourLabel2PaneTransition = new FadeTransition(Duration.seconds(0.3), tourLabel2);
        tourLabel2PaneTransition.setFromValue(1.0);
        tourLabel2PaneTransition.setToValue(0.0);

        FadeTransition winnerPaneFadeTransition = new FadeTransition(Duration.seconds(1), winnerPane);
        winnerPaneFadeTransition.setFromValue(0);
        winnerPaneFadeTransition.setToValue(1);

        winnerPane.setVisible(true);

        resetButton.setDisable(true);
        regleButton.setDisable(true);
        buttonName.setDisable(true);
        buttonQuitter.setDisable(true);

        canAnimate = false;
        winnerScaleTransition.play();
        winnerPaneFadeTransition.play();
        winnerPaneTranslateTransition.play();
        tourLabelPaneTransition.play();
        tourLabel2PaneTransition.play();
        gridScaleTransition.play();
        gridTranslateTransition.play();


        winnerPaneTranslateTransition.setOnFinished(event -> {
            canAnimate = true;
        });
        TranslateTransition winLeaveButtonTranslationTransition = new TranslateTransition(Duration.seconds(1.5), winLeaveButton);
        winLeaveButtonTranslationTransition.setInterpolator(Interpolator.SPLINE(0.25, 0.1, 0.25, 1));
        winLeaveButtonTranslationTransition.setByX(60);

        TranslateTransition winReplayButtonTranslationTransition = new TranslateTransition(Duration.seconds(1.5), winReplayButton);
        winReplayButtonTranslationTransition.setInterpolator(Interpolator.SPLINE(0.25, 0.1, 0.25, 1));
        winReplayButtonTranslationTransition.setByX(-60);

        FadeTransition winLeaveButtonFadeTransition = new FadeTransition(Duration.seconds(0.3), winLeaveButton);
        winLeaveButtonFadeTransition.setFromValue(0);
        winLeaveButtonFadeTransition.setToValue(1);

        FadeTransition winReplayButtonFadeTransition = new FadeTransition(Duration.seconds(0.3), winReplayButton);
        winReplayButtonFadeTransition.setFromValue(0);
        winReplayButtonFadeTransition.setToValue(1);

        winLeaveButton.setVisible(true);
        winReplayButton.setVisible(true);
        winLeaveButton.toFront();
        winReplayButton.toFront();

        winLeaveButtonFadeTransition.play();
        winReplayButtonFadeTransition.play();
        winReplayButtonTranslationTransition.play();
        winLeaveButtonTranslationTransition.play();
    }

    private void resetAnimation() {
        overlayPane.getChildren().clear();
        ScaleTransition gridScaleTransition = new ScaleTransition(Duration.seconds(0.5), gameGrid);
        gridScaleTransition.setInterpolator(Interpolator.SPLINE(0.25, 0.1, 0.25, 1));
        gridScaleTransition.setFromX(0.75);
        gridScaleTransition.setFromY(0.75);
        gridScaleTransition.setToX(1);
        gridScaleTransition.setToY(1);
        if (checkVictory() || matchNull) {
            matchNull = false;
            ScaleTransition winnerScaleTransition = new ScaleTransition(Duration.seconds(0.5), winnerPane);
            winnerScaleTransition.setInterpolator(Interpolator.SPLINE(0.25, 0.1, 0.25, 1));
            winnerScaleTransition.setFromX(1.6);
            winnerScaleTransition.setFromY(1.6);
            winnerScaleTransition.setToX(1);
            winnerScaleTransition.setToY(1);

            TranslateTransition gridTranslateTransition = new TranslateTransition(Duration.seconds(0.5), gameGrid);
            gridTranslateTransition.setInterpolator(Interpolator.SPLINE(0.25, 0.1, 0.25, 1));
            gridTranslateTransition.setByY(-30);

            TranslateTransition winnerPaneTranslateTransition = new TranslateTransition(Duration.seconds(1.5), winnerPane);
            winnerPaneTranslateTransition.setInterpolator(Interpolator.SPLINE(0.25, 0.1, 0.25, 1));
            winnerPaneTranslateTransition.setByY(-30);

            FadeTransition tourLabelPaneTransition = new FadeTransition(Duration.seconds(0.3), tourLabel);
            tourLabelPaneTransition.setFromValue(0);
            tourLabelPaneTransition.setToValue(1);

            FadeTransition tourLabel2PaneTransition = new FadeTransition(Duration.seconds(0.3), tourLabel2);
            tourLabel2PaneTransition.setFromValue(0);
            tourLabel2PaneTransition.setToValue(1);

            FadeTransition winnerPaneFadeTransition = new FadeTransition(Duration.seconds(1), winnerPane);
            winnerPaneFadeTransition.setFromValue(1);
            winnerPaneFadeTransition.setToValue(0);

            winnerPane.setVisible(false);

            winnerScaleTransition.play();
            winnerPaneFadeTransition.play();
            winnerPaneTranslateTransition.play();
            tourLabelPaneTransition.play();
            tourLabel2PaneTransition.play();
            gridTranslateTransition.play();

            TranslateTransition winLeaveButtonTranslationTransition = new TranslateTransition(Duration.seconds(1.5), winLeaveButton);
            winLeaveButtonTranslationTransition.setInterpolator(Interpolator.SPLINE(0.25, 0.1, 0.25, 1));
            winLeaveButtonTranslationTransition.setByX(-60);

            TranslateTransition winReplayButtonTranslationTransition = new TranslateTransition(Duration.seconds(1.5), winReplayButton);
            winReplayButtonTranslationTransition.setInterpolator(Interpolator.SPLINE(0.25, 0.1, 0.25, 1));
            winReplayButtonTranslationTransition.setByX(60);

            FadeTransition winLeaveButtonFadeTransition = new FadeTransition(Duration.seconds(0.3), winLeaveButton);
            winLeaveButtonFadeTransition.setFromValue(1);
            winLeaveButtonFadeTransition.setToValue(0);

            FadeTransition winReplayButtonFadeTransition = new FadeTransition(Duration.seconds(0.3), winReplayButton);
            winReplayButtonFadeTransition.setFromValue(1);
            winReplayButtonFadeTransition.setToValue(0);

            winLeaveButtonFadeTransition.play();
            winReplayButtonFadeTransition.play();
            winReplayButtonTranslationTransition.play();
            winLeaveButtonTranslationTransition.play();

            resetButton.setDisable(false);
            regleButton.setDisable(false);
            buttonName.setDisable(false);
            buttonQuitter.setDisable(false);

            winLeaveButton.setVisible(false);
            winReplayButton.setVisible(false);
        }
        gridScaleTransition.play();
    }
}