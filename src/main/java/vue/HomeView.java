package vue;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.stage.Stage;

public class HomeView extends Application {

    @Override
    public void start(Stage stage) {
        // Titre du jeu
        Label nomJeu = new Label("LABYFÉLEMWANE");
        nomJeu.setStyle("-fx-font-size: 40px; -fx-font-weight: bold; -fx-padding: 40; -fx-text-fill: white;");

        // Boutons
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

        VBox boutons = new VBox(20, chargerProfil, partieLibre);
        boutons.setAlignment(Pos.CENTER);
        boutons.setPadding(new Insets(50));

        // Dégradé en fond
        Region gradientRegion = new Region();
        gradientRegion.setBackground(new Background(new BackgroundFill(
                new LinearGradient(0, 0, 1, 1, true, CycleMethod.NO_CYCLE,
                        new Stop(0, Color.web("#3498db")),
                        new Stop(1, Color.web("#f57c00"))),
                CornerRadii.EMPTY, Insets.EMPTY
        )));
        gradientRegion.prefWidthProperty().bind(stage.widthProperty());
        gradientRegion.prefHeightProperty().bind(stage.heightProperty());

        // Image devant le dégradé
        Image image = new Image(getClass().getResourceAsStream("/images/Labyfelemwane.png"));
        ImageView imageView = new ImageView(image);
        imageView.setPreserveRatio(true);
        imageView.fitWidthProperty().bind(stage.widthProperty());
        imageView.fitHeightProperty().bind(stage.heightProperty());

        // BorderPane avec titre et boutons
        BorderPane bp = new BorderPane();
        bp.setTop(nomJeu);
        BorderPane.setAlignment(nomJeu, Pos.CENTER);
        bp.setBottom(boutons);
        bp.setBackground(Background.EMPTY);

        // StackPane principal pour tout superposer
        StackPane sp = new StackPane();
        sp.getChildren().addAll(gradientRegion, imageView, bp);

        Scene scene = new Scene(sp, 800, 600);

        // Actions des boutons
        partieLibre.setOnAction(e -> new ChoixLibre().start(stage));
        chargerProfil.setOnAction(e -> new ChargerProfil().start(stage));

        stage.setScene(scene);
        stage.setTitle("Accueil");
        stage.setFullScreen(true);
        stage.setFullScreenExitHint("");
        stage.show();
    }
}
