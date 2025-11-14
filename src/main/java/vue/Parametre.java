package vue;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import utils.ThemeManager;


public class Parametre {

    public void afficher(Stage stage) {

        // === Choix du background ===
        ComboBox<String> choixBackground = new ComboBox<>();
        choixBackground.getItems().addAll(
                "Fond bleu",
                "Fond rouge",
                "Fond vert",
                "Fond violet",
                "Fond noir",
                "Fond blanc",
                "Fond sunrise",
                "Fond gamer",
                "Fond nature",
                "Fond ambiance chaude",
                "Fond cyberpunk",
                "Fond glass"
        );
        choixBackground.setValue("Fond sunrise");
        choixBackground.getStyleClass().add("combo-theme");


        // === Boutons ===
        Button annuler = new Button("Annuler");
        annuler.getStyleClass().add("button-principal");

        // Partie du haut ou du centre (au choix)
        VBox centre = new VBox(20, choixBackground);
        centre.setAlignment(Pos.CENTER);

        HBox bas = new HBox(annuler);
        bas.setAlignment(Pos.BOTTOM_RIGHT);
        bas.setPadding(new Insets(20));

        // === Region servant de background ===
        Region region = new Region();
        region.setId(ThemeManager.getCurrentBackground());
        region.prefWidthProperty().bind(stage.widthProperty());
        region.prefHeightProperty().bind(stage.heightProperty());

        // === Changement de background au choix ===
        choixBackground.setOnAction(e -> {
            switch (choixBackground.getValue()) {
                case "Fond bleu":
                    region.setId("background-bleu");
                    ThemeManager.setCurrentBackground("background-bleu");
                    break;
                case "Fond rouge":
                    region.setId("background-rouge");
                    ThemeManager.setCurrentBackground("background-rouge");
                    break;
                case "Fond vert":
                    region.setId("background-vert");
                    ThemeManager.setCurrentBackground("background-vert");
                    break;
                case "Fond violet":
                    region.setId("background-violet");
                    ThemeManager.setCurrentBackground("background-violet");
                    break;
                case "Fond noir":
                    region.setId("background-noir");
                    ThemeManager.setCurrentBackground("background-noir");
                    break;
                case "Fond blanc":
                    region.setId("background-blanc");
                    ThemeManager.setCurrentBackground("background-blanc");
                    break;
                case "Fond sunrise":
                    region.setId("background-sunrise");
                    ThemeManager.setCurrentBackground("background-sunrise");
                    break;
                case "Fond gamer":
                    region.setId("background-gamer");
                    ThemeManager.setCurrentBackground("background-gamer");
                    break;
                case "Fond nature":
                    region.setId("background-nature");
                    ThemeManager.setCurrentBackground("background-nature");
                    break;
                case "Fond ambiance chaude":
                    region.setId("background-chaude");
                    ThemeManager.setCurrentBackground("background-chaude");
                    break;
                case "Fond cyberpunk":
                    region.setId("background-cyberpunk");
                    ThemeManager.setCurrentBackground("background-cyberpunk");
                    break;
                case "Fond glass":
                    region.setId("background-glass");
                    ThemeManager.setCurrentBackground("background-glass");
                    break;
            }
        });


        annuler.setOnAction(e -> new HomeView().start(stage));

        BorderPane bp = new BorderPane();
        bp.setCenter(centre);
        bp.setBottom(bas);

        StackPane sp = new StackPane(region, bp);

        Scene scene = new Scene(sp, 600, 400);
        scene.getStylesheets().add(
                getClass().getResource("/vueCss/style.css").toExternalForm()
        );

        stage.setScene(scene);
        stage.setTitle("Paramètres");
        stage.setFullScreen(true);
        stage.setFullScreenExitHint("");
        stage.show();
    }
}
