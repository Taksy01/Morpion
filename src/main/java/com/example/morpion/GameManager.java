package com.example.morpion;

import javafx.scene.image.Image;
import javafx.scene.paint.Color;

// ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  GAME MANAGER  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
// Cette classe permet a toute l'application de récuperer
// et modifier des variables static accessibles depuis
// n'importe quelle page

// Chaque variable a un getter et un setter

public class GameManager {
    // ✧─╼╾─╼╾─╼╾─╼╾─╼╾─✦  DECLARATION DES VARIABLES  ✦─╼╾─╼╾─╼╾─╼╾─╼╾─✧
    // Noms des joueurs 1 et 2
    private static String player1Name;
    private static String player2Name;

    // Nom du 1er joueur
    private static String firstPlayer;

    // Permet de savoir si le mode de jeu "bot" est séléctionné
    private static Boolean isPlayer2Bot;

    // Niveau du bot
    private static int botLvl;

    // Nombre de points pour le joueur 1 et 2 durant une partie
    private static int player1pts;
    private static int player2pts;

    // Gestion des images/symboles/couleurs/typographie
    private static Image xImage;
    private static Image oImage;

    private static String xSymbol;
    private static String oSymbol;

    private static Color xColor;
    private static Color oColor;

    private static String xFont;
    private static String oFont;


    public static String getPlayer1Name(){return player1Name;}
    public static String getPlayer2Name(){return player2Name;}
    public static void setPlayer1Name(String name){player1Name = name;}
    public static void setPlayer2Name(String name){player2Name = name;}

    public static String getFirstPlayer(){return firstPlayer;}
    public static void setFirstPlayer(String player){firstPlayer = player;}

    public static boolean getIsPlayer2Bot(){return isPlayer2Bot;}
    public static void setIsPlayer2Bot(boolean bot){isPlayer2Bot = (Boolean) bot;}

    public static int getPlayer1pts(){return player1pts;}
    public static int getPlayer2pts(){return player2pts;}
    public static void setPlayer1pts(int pts){player1pts = pts;}
    public static void setPlayer2pts(int pts){player2pts = pts;}

    public static int getBotLvl(){return botLvl;}
    public static void setBotLvl(int lvl){botLvl = lvl;}

    public static Image getXImage(){return xImage;}
    public static void setXImage(Image image){xImage = image;}

    public static Image getOImage(){return oImage;}
    public static void setOImage(Image image){oImage = image;}

    public static String getXSymbol(){return xSymbol;}
    public static void setXSymbol(String symbol){xSymbol = symbol;}

    public static String getOSymbol(){return oSymbol;}
    public static void setOSymbol(String symbol){oSymbol = symbol;}

    public static Color getXColor(){return xColor;}
    public static void setXColor(Color color){xColor = color;}

    public static Color getOColor(){return oColor;}
    public static void setOColor(Color color){oColor = color;}

    public static String getXFont(){return xFont;}
    public static void setXFont(String font){xFont = font;}

    public static String getOFont(){return oFont;}
    public static void setOFont(String font){oFont = font;}
}
