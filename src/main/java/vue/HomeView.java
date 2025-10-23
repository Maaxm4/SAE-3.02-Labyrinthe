package vue;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class HomeView extends Application {

    @Override
    public void start(Stage stage) {
        Label nomJeu = new Label("LABYFÉLEMWANE");
        nomJeu.setStyle("-fx-font-size: 40px; -fx-font-weight: bold; -fx-padding : 40");


        Button chargerProfil = new Button("Charger un profil");
        chargerProfil.setStyle(
                "-fx-background-color: #3498db;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 10;" +
                        "-fx-padding: 10 20 10 20;"
        );
        Button partieLibre = new Button("Lancer une partie libre");
        partieLibre.setStyle(
                "-fx-background-color: #3498db;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 10;" +
                        "-fx-padding: 10 20 10 20;"
        );

        VBox boutons = new VBox(20);
        boutons.getChildren().addAll(chargerProfil, partieLibre);
        boutons.setStyle("-fx-alignment: center; -fx-padding: 50;");

        BorderPane bp = new BorderPane();
        bp.setTop(nomJeu);
        BorderPane.setAlignment(nomJeu, Pos.CENTER);
        bp.setBottom(boutons);
        
        Image image = new Image(getClass().getResourceAsStream("/images/Labyfelemwane.PNG"));
        BackgroundSize backgroundSize = new BackgroundSize(100, 100, true, true, true, false);
        BackgroundImage backgroundImage = new BackgroundImage(image,
                BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER, backgroundSize);
        bp.setBackground(new Background(backgroundImage));

        Scene scene = new Scene(bp,400,400);

        partieLibre.setOnAction(e -> {
            new ChoixLibre().start(stage);
        });

        chargerProfil.setOnAction(e -> {
             new ChargerProfil().start(stage);
        });

        stage.setScene(scene);
        stage.setTitle("Accueil");
        stage.setFullScreen(true);
        stage.setFullScreenExitHint("");
        stage.show();
    }
}
