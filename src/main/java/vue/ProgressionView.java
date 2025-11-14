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

import utils.ThemeManager;

public class ProgressionView {

    private static ProgressionController controller;
    private static Joueur joueur;

    public ProgressionView(ProgressionController controller, Joueur joueur) {
        this.controller = controller;
        this.joueur = joueur;
    }
    public static void affiherProg(Stage stage){
        Label prog = new Label("Votre progression");
        prog.getStyleClass().add("label-section");

        Button etape1 = new Button("Etape 1");
        Button etape2 = new Button("Etape 2");
        Button etape3 = new Button("Etape 3");
        Button etape4 = new Button("Etape 4");
        Button etape5 = new Button("Etape 5");
        Button etape6 = new Button("Etape 6");

        Button[] boutons = {etape1, etape2, etape3, etape4, etape5, etape6};

        boolean[] etapesValidees = controller.getEtapesValidees();

        for (int i = 0; i < boutons.length; i++) {
            Button b = boutons[i];
            b.setMinWidth(200);
            b.setMinHeight(60);

            boolean validee = i < etapesValidees.length && etapesValidees[i];
            boolean dispo = joueur.getProgression().estEtapeDisponible(i + 1);

            if (validee) {
                b.getStyleClass().add("button-vert");
            } else if (!dispo) {
                b.getStyleClass().add("button-rouge");
                b.setDisable(true);
                b.setOpacity(0.5);
            } else {
                b.getStyleClass().add("button-rouge");
            }
        }

        
    // for (int i = 0; i < joueur.getProgression().getNombreEtapes(); i++) {
    //     boolean dispo = joueur.getProgression().estEtapeDisponible(i + 1);
    //     if (!dispo) {
    //         boutons[i].setDisable(true); // bouton grisé
    //         boutons[i].setOpacity(0.5);
    //     }
    // }


        for (int i = 0; i < boutons.length; i++) {
            int numEtape = i + 1;
            boutons[i].setOnAction(e -> new DefiView(controller, joueur).afficher(stage, numEtape));
        }

        Button accueil = new Button("Accueil");
        accueil.getStyleClass().add("button-principal");
        accueil.setOnAction(e -> new HomeView().start(stage));

        VBox etapes = new VBox(10, prog, etape1, etape2, etape3, etape4, etape5, etape6);
        etapes.setAlignment(Pos.CENTER);

        VBox vbAccueil = new VBox(accueil);
        vbAccueil.setAlignment(Pos.CENTER);
        vbAccueil.setPadding(new Insets(20));

        Region region = new Region();
        region.setId(ThemeManager.getCurrentBackground());
        region.prefWidthProperty().bind(stage.widthProperty());
        region.prefHeightProperty().bind(stage.heightProperty());

        BorderPane bp = new BorderPane();
        bp.setCenter(etapes);
        bp.setBottom(vbAccueil);
        bp.setBackground(Background.EMPTY);

        StackPane sp = new StackPane();
        sp.getChildren().addAll(region,bp);

        Scene scene = new Scene(sp,600,600);

        scene.getStylesheets().add(ProgressionView.class.getResource("/vueCss/style.css").toExternalForm());


        stage.setScene(scene);
        stage.setTitle("Progression");
        stage.setFullScreen(true);
        stage.setFullScreenExitHint("");
        stage.show();
    }
}
