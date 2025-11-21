package vue;

import javafx.application.Application;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import vue.utils.ThemeManager;

public class ChoixLibre extends Application {
    LabyrintheLibreView lbl;
    LabyrintheParfaitLibreView lpv;
    @Override
    public void start(Stage stage){


        Label labelType = new Label("Type de labyrinthe");
        labelType.getStyleClass().add("label-section");

        RadioButton parfait = new RadioButton("Parfait");
        RadioButton aleatoire = new RadioButton("Aléatoire");
        parfait.getStyleClass().add("label-section");
        aleatoire.getStyleClass().add("label-section");

        ToggleGroup toggleGroup = new ToggleGroup();
        parfait.setToggleGroup(toggleGroup);
        aleatoire.setToggleGroup(toggleGroup);
        parfait.setSelected(false);

        HBox choixType = new HBox(20, parfait, aleatoire);
        choixType.setAlignment(Pos.CENTER);

        Label labelPourcentageMurs = new Label("Pourcentage de Murs (Laby Aléatoire)");
        labelPourcentageMurs.getStyleClass().add("label-section");

        Label labelLargeur = new Label("Largeur du labyrinthe (10-70)");
        labelLargeur.getStyleClass().add("label-section");

        Label labelHauteur = new Label("Hauteur du labyrinthe(10-70)");
        labelHauteur.getStyleClass().add("label-section");

        Label labelMinimum = new Label("Chemin minimum (Laby Parfait)");
        labelMinimum.getStyleClass().add("label-section");

        Label labelTaille = new Label("");

        TextField champLargeur = new TextField();
        champLargeur.getStyleClass().add("text-field");

        TextField champHauteur = new TextField();
        champHauteur.getStyleClass().add("text-field");

        TextField champPourcentage = new TextField();
        champPourcentage.getStyleClass().add("text-field");

        TextField champMinimum = new TextField();
        champMinimum.getStyleClass().add("text-field");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setAlignment(Pos.CENTER);

        grid.add(labelLargeur, 0, 0);
        grid.add(champLargeur, 1, 0);

        grid.add(labelHauteur, 0, 1);
        grid.add(champHauteur, 1, 1);

        grid.add(labelPourcentageMurs, 0, 2);
        grid.add(champPourcentage, 1, 2);

        grid.add(labelMinimum, 0, 3);
        grid.add(champMinimum, 1, 3);

        grid.add(labelTaille, 1, 4);


        VBox contenu = new VBox(20, choixType, grid);
        contenu.setAlignment(Pos.CENTER);

        Button valider = new Button("Valider");
        valider.getStyleClass().add("button-principal");

        Button annuler = new Button("Annuler");
        annuler.getStyleClass().add("button-principal");

        HBox boutons = new HBox(10, valider, annuler);
        boutons.setAlignment(Pos.CENTER_RIGHT);
        boutons.setPadding(new Insets(20, 40, 40, 20));

        valider.setOnAction(e -> {
            boolean labyParfait = parfait.isSelected();
            int largeur = Integer.parseInt(champLargeur.getText());
            while(largeur > 70 || largeur < 10){
                labelTaille.setText("Mais t'as cru c'était open bar la taille du labyrinthe? Y'as des limites chef");
                return;
            }
            
            int hauteur = Integer.parseInt(champHauteur.getText());
            while(hauteur > 70 || hauteur < 10){
                labelTaille.setText("Mais t'as cru c'était open bar la taille du labyrinthe? Y'as des limites chef");
                return;
            }
            double distance , porcentage;
            if(labyParfait) {
                distance = Integer.parseInt(champMinimum.getText());
                lpv = new LabyrintheParfaitLibreView(largeur, hauteur,distance);
                lpv.afficher(stage);
            }else{
                porcentage = Integer.parseInt(champPourcentage.getText()) * 0.01;
                lbl = new LabyrintheLibreView(largeur, hauteur, porcentage);
                lbl.afficher(stage);
            }
        });

        annuler.setOnAction(e -> new HomeView().start(stage));

        Region region = new Region();
        region.setId(ThemeManager.getCurrentBackground());
        region.prefWidthProperty().bind(stage.widthProperty());
        region.prefHeightProperty().bind(stage.heightProperty());

        BorderPane bp = new BorderPane();
        bp.setCenter(contenu);
        bp.setBottom(boutons);
        BorderPane.setAlignment(boutons, Pos.BOTTOM_RIGHT);
        bp.setBackground(Background.EMPTY);

        StackPane sp = new StackPane();
        sp.getChildren().addAll(region, bp);

        Scene scene = new Scene(sp, 600, 400);

        scene.getStylesheets().add(getClass().getResource("/vueCss/style.css").toExternalForm());

        stage.setScene(scene);
        stage.setTitle("Choix Libre");
        stage.setFullScreen(true);
        stage.setFullScreenExitHint("");
        stage.show();
    }
}
