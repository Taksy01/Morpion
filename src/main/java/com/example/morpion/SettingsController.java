package com.example.morpion;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
// ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  SETTINGS CONTROLLER  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
// Ce controller permet de modifier les paramètres de l'application

// On peut modifier les symboles (mettre une image/couleur/
// typographie/lettre)

// La page a une fonction de "Apply" ou "Cancel" qui permet d'annuler
// ou d'appliquer les modifications.
public class SettingsController {
    @FXML
    private Button applyButton; // pour appliquer et fermer la page
    @FXML
    private ImageView xImageView; // Preview de l'image symbole du J1
    @FXML
    private ImageView oImageView; // Preview de l'image symbole du J2
    @FXML
    private TextField xSymbolTextField; // TextField pour donner une lettre pour le symbole du J1 (1 caractère max)
    @FXML
    private TextField oSymbolTextField; // TextField pour donner une lettre pour le symbole du J2 (1 caractère max)
    @FXML
    private Label xSymbolLabel; // Preview du symbole du J1
    @FXML
    private Label oSymbolLabel; // Preview du symbole du J2
    @FXML
    private ColorPicker xColorPicker; // ColorPicker pour le symbole du J1
    @FXML
    private ColorPicker oColorPicker; // ColorPicker pour le symbole du J2
    @FXML
    private ComboBox<String> xFontComboBox; // ComboBox pour la selection de typographie pour le symbole du J1
    @FXML
    private ComboBox<String> oFontComboBox; // ComboBox pour la selection de typographie pour le symbole du J2

    // Variables temporaires qui gardent les modifications, et les appliquent uniquement si l'utilisateur applique
    private Image tempXImage;
    private Image tempOImage;
    private String tempXSymbol;
    private String tempOSymbol;
    private Color tempXColor;
    private Color tempOColor;
    private String tempXFont;
    private String tempOFont;

    @FXML
    void initialize() {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  INITIALIZE  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Cette methode s'execute a l'ouverture de la page et
        // permet d'afficher les paramètres actuels

        // S'il n'y a jamais eu de modification, alors les
        // paramètres seront à défaut :
        // X de font Poppins de couleur bleue
        // O de font Poppins de couleur bleue
        // Sans image.

        // Si des paramètres ont déja été donnés, alors la
        // page affichera ces paramètres dans GameManager
        // et non ceux par défaut

        // À chaque modification, les variables temporaires
        // se mettent à jour

        xImageView.setFitWidth(45);
        xImageView.setFitHeight(45);
        oImageView.setFitWidth(45);
        oImageView.setFitHeight(45);
        xImageView.setPreserveRatio(true);
        oImageView.setPreserveRatio(true);

        // On met l'image du J1 et J2 en preview s'il y en a une
        xImageView.setImage(GameManager.getXImage());
        oImageView.setImage(GameManager.getOImage());

        // On met le symbole pour les labels preview
        xSymbolTextField.setText(GameManager.getXSymbol());
        xSymbolLabel.setText(GameManager.getXSymbol());
        oSymbolTextField.setText(GameManager.getOSymbol());
        oSymbolLabel.setText(GameManager.getOSymbol());

        // On met la couleur des symboles pour les labels preview
        xSymbolLabel.setTextFill(GameManager.getXColor());
        oSymbolLabel.setTextFill(GameManager.getOColor());
        xColorPicker.setValue(GameManager.getXColor());
        oColorPicker.setValue(GameManager.getOColor());

        // On met la typographie des symboles pour les labels preview
        xSymbolLabel.setStyle(xSymbolLabel.getStyle() + "-fx-font-family: '" + GameManager.getXFont() + "';");
        oSymbolLabel.setStyle(oSymbolLabel.getStyle() + "-fx-font-family: '" + GameManager.getOFont() + "';");

        // On met le nom de la typographie dans le Label du ComboBox
        xFontComboBox.setValue(GameManager.getXFont());
        oFontComboBox.setValue(GameManager.getOFont());

        // On associe les paramètres aux variables temporaires s'il y en a
        if (GameManager.getXImage() != null) {
            tempXImage = GameManager.getXImage();
        }
        if (GameManager.getOImage() != null) {
            tempOImage = GameManager.getOImage();
        }

        if (GameManager.getXSymbol() != null) {
            tempXSymbol = GameManager.getXSymbol();
        }
        if (GameManager.getOSymbol() != null) {
            tempOSymbol = GameManager.getOSymbol();
        }

        if (GameManager.getXColor() != null) {
            tempXColor = GameManager.getXColor();
        }
        if (GameManager.getOColor() != null) {
            tempOColor = GameManager.getOColor();
        }

        if (GameManager.getXFont() != null) {
            tempXFont = GameManager.getXFont();
        }
        if (GameManager.getOFont() != null) {
            tempOFont = GameManager.getOFont();
        }

        // On donne les paramètres par défaut (premier ouverture de la page)
        if (GameManager.getXSymbol() == null) {
            GameManager.setXSymbol("X");
            tempXSymbol = "X";
            xSymbolTextField.setText("X");
            xSymbolLabel.setText("X");
        }
        if (GameManager.getOSymbol() == null) {
            GameManager.setOSymbol("O");
            tempOSymbol = "O";
            oSymbolTextField.setText("O");
            oSymbolLabel.setText("O");
        }
        if (GameManager.getXColor() == null) {
            GameManager.setXColor(Color.web("#4287f5"));
            xSymbolLabel.setTextFill(GameManager.getXColor());
            xColorPicker.setValue(GameManager.getXColor());
        }
        if (GameManager.getOColor() == null) {
            GameManager.setOColor(Color.web("#d10000"));
            oSymbolLabel.setTextFill(GameManager.getOColor());
            oColorPicker.setValue(GameManager.getOColor());
        }
        if (GameManager.getXFont() == null) {
            GameManager.setXFont("Poppins");
            xSymbolLabel.setStyle(xSymbolLabel.getStyle() + "-fx-font-family: '" + GameManager.getXFont() + "';");
            xFontComboBox.setValue("Poppins");
        }
        if (GameManager.getOFont() == null) {
            GameManager.setOFont("Poppins");
            oSymbolLabel.setStyle(oSymbolLabel.getStyle() + "-fx-font-family: '" + GameManager.getOFont() + "';");
            oFontComboBox.setValue("Poppins");
        }

        // Coloration des Labels des boutons des ComboBox en blanc
        xFontComboBox.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(String fontName, boolean empty) {
                super.updateItem(fontName, empty);
                if (empty || fontName == null) {
                    setTextFill(Color.WHITE);
                } else {
                    setText(fontName);
                    setTextFill(Color.WHITE);
                }
            }
        });
        oFontComboBox.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(String fontName, boolean empty) {
                super.updateItem(fontName, empty);
                if (empty || fontName == null) {
                    setTextFill(Color.WHITE);
                } else {
                    setText(fontName);
                    setTextFill(Color.WHITE);
                }
            }
        });
        // Blocage à 1 caractère maximum dans les TextField (car c'est un symbole)
        TextFormatter<String> xformatter = new TextFormatter<>(change -> {
            if (change.getControlNewText().length() <= 1) {
                return change;
            }
            return null;
        });
        TextFormatter<String> oformatter = new TextFormatter<>(change -> {
            if (change.getControlNewText().length() <= 1) {
                return change;
            }
            return null;
        });
        xSymbolTextField.setTextFormatter(xformatter);
        oSymbolTextField.setTextFormatter(oformatter);

        // Ajout d'écouteur aux éléments pour metre à jour les preview dynamiquement
        xSymbolTextField.textProperty().addListener((observable, oldValue, newValue) -> {
            xSymbolLabel.setText(newValue);
            tempXSymbol = newValue;
        });
        oSymbolTextField.textProperty().addListener((observable, oldValue, newValue) -> {
            oSymbolLabel.setText(newValue);
            tempOSymbol = newValue;
        });

        xColorPicker.valueProperty().addListener((observable, oldValue, newValue) -> {
            xSymbolLabel.setTextFill(newValue);
            tempXColor = newValue;
        });
        oColorPicker.valueProperty().addListener((observable, oldValue, newValue) -> {
            oSymbolLabel.setTextFill(newValue);
            tempOColor = newValue;
        });
        xFontComboBox.valueProperty().addListener((observable, oldValue, newValue) -> {
            tempXFont = newValue;
            xSymbolLabel.setStyle(xSymbolLabel.getStyle() + "-fx-font-family: '" + tempXFont + "';");
        });
        oFontComboBox.valueProperty().addListener((observable, oldValue, newValue) -> {
            tempOFont = newValue;
            oSymbolLabel.setStyle(oSymbolLabel.getStyle() + "-fx-font-family: '" + tempOFont + "';");
        });

        // On remplit les cellules des ComboBox avec toutes les polices
        xFontComboBox.getItems().addAll(Font.getFamilies());
        oFontComboBox.getItems().addAll(Font.getFamilies());

        // Mise à jour du Label du ComboBox en fonction de la typographie selectionnée
        xFontComboBox.setCellFactory(listView -> new ListCell<>() {
            @Override
            protected void updateItem(String fontName, boolean empty) {
                super.updateItem(fontName, empty);
                if (empty || fontName == null) {
                    setText(null);
                    setFont(Font.getDefault());
                } else {
                    setText(fontName);
                    setFont(Font.font(fontName, 17));
                }
            }
        });

        xFontComboBox.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(String fontName, boolean empty) {
                super.updateItem(fontName, empty);
                if (empty || fontName == null) {
                    setText(null);
                    setFont(Font.getDefault());
                } else {
                    setText(fontName);
                    setFont(Font.font(fontName, 17));
                    setTextFill(Color.WHITE);
                }
            }
        });

        oFontComboBox.setCellFactory(listView -> new ListCell<>() {
            @Override
            protected void updateItem(String fontName, boolean empty) {
                super.updateItem(fontName, empty);
                if (empty || fontName == null) {
                    setText(null);
                    setFont(Font.getDefault());
                } else {
                    setText(fontName);
                    setFont(Font.font(fontName, 17));
                }
            }
        });

        oFontComboBox.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(String fontName, boolean empty) {
                super.updateItem(fontName, empty);
                if (empty || fontName == null) {
                    setText(null);
                    setFont(Font.getDefault());
                } else {
                    setText(fontName);
                    setFont(Font.font(fontName, 17));
                    setTextFill(Color.WHITE);
                }
            }
        });
    }

    @FXML
    void onButtonApplyClicked(ActionEvent event) throws IOException {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  ONBUTTONAPPLYCLICKED  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // On applique les modifications s'il y en a et retour
        // au menu principal
        FXMLLoader fxmlLoader = new FXMLLoader(MorpionApplication.class.getResource("menu-view.fxml"));
        VBox root = fxmlLoader.load();
        Scene scene = new Scene(root);
        Stage stage = (Stage) applyButton.getScene().getWindow();
        stage.setTitle("Menu principal");
        stage.setScene(scene);
        stage.show();
        if (tempXImage != null) {
            GameManager.setXImage(tempXImage);
        } else {
            GameManager.setXImage(null);
        }
        if (tempOImage != null) {
            GameManager.setOImage(tempOImage);
        } else {
            GameManager.setOImage(null);
        }
        if (tempXSymbol != null) {
            GameManager.setXSymbol(tempXSymbol);
        } else {
            GameManager.setXSymbol("X");
        }
        if (tempOSymbol != null) {
            GameManager.setOSymbol(tempOSymbol);
        } else {
            GameManager.setOSymbol("O");
        }
        if (tempXColor != null) {
            GameManager.setXColor(tempXColor);
        } else {
            GameManager.setXColor(Color.web("#4287f5"));
        }
        if (tempOColor != null) {
            GameManager.setOColor(tempOColor);
        } else {
            GameManager.setOColor(Color.web("#d10000"));
        }
        if (tempXFont != null) {
            GameManager.setXFont(tempXFont);
        } else {
            GameManager.setXFont("Poppins");
        }
        if (tempOFont != null) {
            GameManager.setOFont(tempOFont);
        } else {
            GameManager.setOFont("Poppins");
        }
    }

    @FXML
    void onButtonCancelClicked(ActionEvent event) throws IOException {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  ONBUTTONCANCELCLICKED  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Annule toute les modification (garde les ancienne)
        // et retourne au menu principal
        FXMLLoader fxmlLoader = new FXMLLoader(MorpionApplication.class.getResource("menu-view.fxml"));
        VBox root = fxmlLoader.load();
        Scene scene = new Scene(root);
        Stage stage = (Stage) applyButton.getScene().getWindow();
        stage.setTitle("Menu principal");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    void onXImportButtonClicked(ActionEvent event) {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  ONXIMPORTBUTTONCLICKED  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Permet a l'utilisateur d'importer une image PNG pour
        // son symbole de J1
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Importer une image pour X");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Fichiers PNG", "*.png")
        );
        File selectedFile = fileChooser.showOpenDialog(null);
        if (selectedFile != null) {
            Image image = new Image(selectedFile.toURI().toString());
            tempXImage = new Image(selectedFile.toURI().toString());
            xImageView.setImage(tempXImage);
        }
    }

    @FXML
    void onOImportButtonClicked(ActionEvent event) {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  ONOIMPORTBUTTONCLICKED  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Permet a l'utilisateur d'importer une image PNG pour
        // son symbole de J2
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Importer une image pour O");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Fichiers PNG", "*.png")
        );
        File selectedFile = fileChooser.showOpenDialog(null);
        if (selectedFile != null) {
            tempOImage = new Image(selectedFile.toURI().toString());
            oImageView.setImage(tempOImage);
        }
    }

    @FXML
    void onXDeleteButtonClicked(ActionEvent event) {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  ONXDELETEBUTTONCLICKED  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Supprime l'image de J1 et celle dans la variable temporaire
        tempXImage = null;
        xImageView.setImage(null);
    }

    @FXML
    void onODeleteButtonClicked(ActionEvent event) {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  ONXDELETEBUTTONCLICKED  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Supprime l'image de J2 et celle dans la variable temporaire
        tempOImage = null;
        oImageView.setImage(null);
    }

    @FXML
    void onDefaultButtonClicked(ActionEvent event) {
        // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  ONDEFAULTBUTTONCLICKED  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
        // Permet a l'utilisateur de reinitialiser tous les paramètres
        // à ceux de base (il faut tout de même appliquer pour que cela
        // modifie l'application)
        tempXSymbol = "X";
        xSymbolTextField.setText("X");
        xSymbolLabel.setText("X");

        tempOSymbol = "O";
        oSymbolTextField.setText("O");
        oSymbolLabel.setText("O");

        xSymbolLabel.setTextFill(Color.web("#4287f5"));
        xColorPicker.setValue(Color.web("#4287f5"));
        tempXColor = Color.web("#4287f5");

        oSymbolLabel.setTextFill(Color.web("#d10000"));
        oColorPicker.setValue(Color.web("#d10000"));
        tempOColor = Color.web("#d10000");

        xSymbolLabel.setStyle(xSymbolLabel.getStyle() + "-fx-font-family: 'Poppins';");
        xFontComboBox.setValue("Poppins");
        tempXFont = "Poppins";

        oSymbolLabel.setStyle(oSymbolLabel.getStyle() + "-fx-font-family: 'Poppins';");
        oFontComboBox.setValue("Poppins");
        tempOFont = "Poppins";

        oImageView.setImage(null);
        xImageView.setImage(null);
        tempOImage = null;
        tempXImage = null;
    }
}
