package vue;

import Controleur.ProgressionController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.stage.Stage;
import modele.joueur.Joueur;
import modele.labyrinthe.Difficulte;

public class DefiView {

    private ProgressionController progcontroller;
    private Joueur joueur;

    public DefiView(ProgressionController controller, Joueur joueur) {
        this.progcontroller = controller;
        this.joueur = joueur;
    }

    public void afficher(Stage stage, int numEtape) {

        Button retour = new Button("Retour");
        retour.setStyle(
                "-fx-background-color: #3498db;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 10;" +
                        "-fx-padding: 10 20 10 20;"
        );
        retour.setOnAction(e -> {
            new ProgressionView(progcontroller,joueur).affiherProg(stage);
        });

        VBox vb = new VBox(20);
        vb.setAlignment(Pos.CENTER);

        Label titre = new Label("Défis de l'étape " + numEtape);
        titre.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        vb.getChildren().add(titre);

        // Pour chaque difficulté, créer un bouton
        for (Difficulte diff : Difficulte.values()) {
            boolean termine = progcontroller.getValidationDefi(numEtape - 1, diff);
            Button btnDefi = new Button(diff.toString() + (termine ? " ✅" : ""));
            btnDefi.setStyle("-fx-font-size: 18px; -fx-min-width: 200px; -fx-min-height: 50px;");
            if (termine) btnDefi.setStyle(btnDefi.getStyle() + "-fx-background-color: green; -fx-text-fill: white;");
            else btnDefi.setStyle(btnDefi.getStyle() + "-fx-background-color: red; -fx-text-fill: white;");

            // Action sur clic : lancer labyrinthe avec paramètres de l'étape et difficulté
            btnDefi.setOnAction(e -> {
                System.out.println("Lancement du labyrinthe : étape " + numEtape + ", difficulté " + diff);
                new LabyrintheView(joueur, numEtape, diff,progcontroller).afficherLaby(stage);
            });

            vb.getChildren().add(btnDefi);
        }

        VBox vbRetour = new VBox(retour);
        vbRetour.setAlignment(Pos.CENTER);
        vbRetour.setPadding(new Insets(20));

        Region region = new Region();
        region.setBackground(new Background(new BackgroundFill(
                new LinearGradient(0, 0, 1, 1, true, CycleMethod.NO_CYCLE,
                        new Stop(0, Color.web("#3498db")),
                        new Stop(1, Color.web("#f57c00"))),
                CornerRadii.EMPTY, Insets.EMPTY
        )));
        region.prefWidthProperty().bind(stage.widthProperty());
        region.prefHeightProperty().bind(stage.heightProperty());


        // BorderPane principal
        BorderPane bp = new BorderPane();
        bp.setCenter(vb);
        bp.setBottom(vbRetour);
        bp.setBackground(Background.EMPTY);

        StackPane sp = new StackPane();
        sp.getChildren().addAll(region,bp);

        Scene scene = new Scene(sp, 600, 400);
        stage.setScene(scene);
        stage.setTitle("Défis de l'étape " + numEtape);
        stage.setFullScreen(true);
        stage.setFullScreenExitHint("");
        stage.show();
    }
}
