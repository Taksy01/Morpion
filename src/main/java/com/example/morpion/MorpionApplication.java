package com.example.morpion;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.Objects;

// ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  MORPION APPLICATION  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧

// Voici l'application principale qui charge la page d'accueil

public class MorpionApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MorpionApplication.class.getResource("menu-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.getIcons().add(new Image(Objects.requireNonNull(getClass().getResourceAsStream("Images/icon.ico"))));
        stage.setTitle("Menu principal");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();

    }

    public static void main(String[] args) {
        launch();
    }
}