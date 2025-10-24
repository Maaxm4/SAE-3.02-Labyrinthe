package vue;

import Controleur.ChargerProfilController;
import Controleur.ProgressionController;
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
import modele.joueur.Joueur;

public class ChargerProfil extends Application {
    public void start(Stage stage) {

        Label chargeProfil = new Label("Charger votre profil");
        Label labelNom = new Label("Nom du joueur");
        Label labelMdp = new Label("Mot de passe ");
        TextField champNom = new TextField();
        TextField chamMdp = new TextField();
        champNom.setPromptText("Entrez votre nom");
        chamMdp.setPromptText("Entrez votre mot de passe");
        chargeProfil.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-padding : 40");

        HBox ligneNom = new HBox(10, labelNom,champNom);
        ligneNom.setAlignment(Pos.CENTER);
        ligneNom.setStyle("-fx-padding: 10;");

        HBox ligneMdp = new HBox(10,labelMdp,chamMdp);
        ligneMdp.setAlignment(Pos.CENTER);
        ligneMdp.setStyle("-fx-padding: 10;");

        VBox contenu = new VBox(20,chargeProfil,ligneNom,ligneMdp);
        contenu.setAlignment(Pos.CENTER);
        contenu.setStyle("-fx-padding: 20;");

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
        Button creerJoueur = new Button("Creer Profil");
        creerJoueur.setStyle(
                "-fx-background-color: #3498db;" + "-fx-text-fill: white;" + "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" + "-fx-background-radius: 10;" + "-fx-padding: 10 20 10 20;"
        );

        creerJoueur.setOnAction(e->{
            new CreerJoueur().start(stage);
        });


        valider.setOnAction(e -> {
            String nom = champNom.getText().trim();
            String mdp = chamMdp.getText().trim();

            ChargerProfilController controller = new ChargerProfilController();
            Joueur joueur = controller.chargerProfil(nom, mdp);

            if (joueur != null) {
                // La progression est déjà correcte, les booléens sont exacts
                ProgressionController progController = new ProgressionController(joueur.getProgression());
                new ProgressionView(progController,joueur).affiherProg(stage);
            } else {
                System.out.println("Nom ou mot de passe incorrect.");
            }
        });

        annuler.setOnAction(e ->{
            new HomeView().start(stage);
        });

        HBox boutons = new HBox(10,creerJoueur, valider, annuler);
        boutons.setAlignment(Pos.BOTTOM_RIGHT);
        boutons.setStyle("-fx-padding: 20;");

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

        Scene scene = new Scene(sp, 400, 300);

        stage.setScene(scene);
        stage.setTitle("Charger le profil");
        stage.setFullScreen(true);
        stage.setFullScreenExitHint("");
        stage.show();
    }
}
