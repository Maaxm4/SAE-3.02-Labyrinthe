package vue;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.stage.Stage;

public class ChoixLibre extends Application {

    @Override
    public void start(Stage stage){
        Label labelPourcentageMurs = new Label("Pourcentage de Murs");
        Label labelLargeur = new Label("Largeur du labyrinthe");
        Label labelHauteur = new Label("Hauteur du labyrinthe");

        TextField champPourcentage = new TextField();
        TextField champLargeur = new TextField();
        TextField champHauteur = new TextField();

        Button annuler = new Button("Annuler");
        annuler.setStyle(
                "-fx-background-color: #3498db;" + "-fx-text-fill: white;" + "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" + "-fx-background-radius: 10;" + "-fx-padding: 10 20 10 20;"
        );
        Button valider = new Button("Valider");
        valider.setStyle(
                "-fx-background-color: #3498db;" + "-fx-text-fill: white;" + "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" + "-fx-background-radius: 10;" + "-fx-padding: 10 20 10 20;"
        );

        HBox lignePourcentage = new HBox(10,labelPourcentageMurs,champPourcentage);
        lignePourcentage.setAlignment(Pos.CENTER);
        lignePourcentage.setStyle("-fx-padding: 10;");

        HBox ligneLargeur = new HBox(10,labelLargeur,champLargeur);
        ligneLargeur.setAlignment(Pos.CENTER);
        ligneLargeur.setStyle("-fx-padding: 10;");

        HBox ligneHauteur = new HBox(10,labelHauteur,champHauteur);
        ligneHauteur.setAlignment(Pos.CENTER);
        ligneHauteur.setStyle("-fx-padding: 10;");

        VBox contenu = new VBox(ligneHauteur,ligneLargeur,lignePourcentage);
        contenu.setAlignment(Pos.CENTER);
        contenu.setStyle("-fx-padding: 20;");

        VBox boutons = new VBox(10,valider,annuler);
        boutons.setAlignment(Pos.BOTTOM_RIGHT);
        boutons.setStyle("-fx-padding: 20;");

        valider.setOnAction(e->{
            int largeur = Integer.parseInt(champLargeur.getText());
            int hauteur = Integer.parseInt(champHauteur.getText());
            double pourcentage = (Integer.parseInt(champPourcentage.getText()))*0.01;
            LabyrintheLibreView lbl = new LabyrintheLibreView(largeur,hauteur,pourcentage);
//            lbl.start(stage);
            lbl.afficher(stage);
        });

        annuler.setOnAction(e ->{
            new HomeView().start(stage);
        });

        Region region = new Region();
        region.setBackground(new Background(new BackgroundFill(
                new LinearGradient(0, 0, 1, 1, true, CycleMethod.NO_CYCLE,
                        new Stop(0, Color.web("#3498db")),
                        new Stop(1, Color.web("#f57c00"))),
                CornerRadii.EMPTY, Insets.EMPTY
        )));
        region.prefWidthProperty().bind(stage.widthProperty());
        region.prefHeightProperty().bind(stage.heightProperty());

        BorderPane bp = new BorderPane();
        bp.setCenter(contenu);
        bp.setBottom(boutons);
        bp.setBackground(Background.EMPTY);

        StackPane sp = new StackPane();
        sp.getChildren().addAll(region,bp);

        BorderPane.setAlignment(contenu,Pos.CENTER);

        Scene scene = new Scene(sp,400,400);

        stage.setScene(scene);
        stage.setTitle("Choix Libre");
        stage.setFullScreen(true);
        stage.setFullScreenExitHint("");
        stage.show();
    }
}
