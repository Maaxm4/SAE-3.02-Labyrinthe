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
import javafx.stage.Stage;
import modele.joueur.Joueur;

public class ChargerProfil extends Application {

    @Override
    public void start(Stage stage) {

        Label chargeProfil = new Label("Charger votre profil");
        chargeProfil.getStyleClass().add("titre-section");

        Label labelNom = new Label("Nom du joueur");
        labelNom.getStyleClass().add("label-section");

        Label labelMdp = new Label("Mot de passe");
        labelMdp.getStyleClass().add("label-section");

        TextField champNom = new TextField();
        champNom.getStyleClass().add("text-field");
        champNom.setPromptText("Entrez votre nom");

        TextField champMdp = new TextField();
        champMdp.getStyleClass().add("text-field");
        champMdp.setPromptText("Entrez votre mot de passe");

        HBox ligneNom = new HBox(10, labelNom, champNom);
        ligneNom.setAlignment(Pos.CENTER);

        HBox ligneMdp = new HBox(10, labelMdp, champMdp);
        ligneMdp.setAlignment(Pos.CENTER);

        VBox contenu = new VBox(20, chargeProfil, ligneNom, ligneMdp);
        contenu.setAlignment(Pos.CENTER);

        // === Boutons ===
        Button annuler = new Button("Annuler");
        annuler.getStyleClass().add("button-principal");

        Button valider = new Button("Valider");
        valider.getStyleClass().add("button-principal");

        Button creerJoueur = new Button("Créer Profil");
        creerJoueur.getStyleClass().add("button-principal");

        creerJoueur.setOnAction(e -> new CreerJoueur().start(stage));

        valider.setOnAction(e -> {
            String nom = champNom.getText().trim();
            String mdp = champMdp.getText().trim();

            ChargerProfilController controller = new ChargerProfilController();
            Joueur joueur = controller.chargerProfil(nom, mdp);

            if (joueur != null) {
                ProgressionController progController = new ProgressionController(joueur.getProgression());
                new ProgressionView(progController, joueur).affiherProg(stage);
            } else {
                System.out.println("Nom ou mot de passe incorrect.");
            }
        });

        annuler.setOnAction(e -> new HomeView().start(stage));

        // === Placement bas-droite ===
        HBox boutons = new HBox(10, creerJoueur, valider, annuler);
        boutons.setAlignment(Pos.BOTTOM_RIGHT);
        boutons.setPadding(new Insets(20, 40, 40, 20));

        Region region = new Region();
        region.setId("background-gradient");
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
        stage.setTitle("Charger le profil");
        stage.setFullScreen(true);
        stage.setFullScreenExitHint("");
        stage.show();
    }
}
