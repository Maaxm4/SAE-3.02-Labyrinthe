package vue;

import Controleur.ChargerProfilController;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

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
        Button valider = new Button("Valider");
        Button creerJoueur = new Button("Créer Joueur");

        creerJoueur.setOnAction(e->{
            new CreerJoueur().start(stage);
        });

        ChargerProfilController controller = new ChargerProfilController();

        valider.setOnAction(e -> {
            String nom = champNom.getText();
            String mdp = chamMdp.getText();
            Object[] resultat = controller.chargerProfil(nom, mdp);
            if (resultat != null) {
                System.out.println("Profil chargé avec succès !");
            } else {
                System.out.println("Échec : nom ou mot de passe incorrect.");
            }
        });

        annuler.setOnAction(e ->{
            new HomeView().start(stage);
        });

        HBox boutons = new HBox(10,creerJoueur, valider, annuler);
        boutons.setAlignment(Pos.BOTTOM_RIGHT);
        boutons.setStyle("-fx-padding: 20;");

        BorderPane bp = new BorderPane();
        bp.setCenter(contenu);
        bp.setBottom(boutons);

        Scene scene = new Scene(bp, 400, 300);

        stage.setScene(scene);
        stage.setTitle("Charger le profil");
        stage.setFullScreen(true);
        stage.setFullScreenExitHint("");
        stage.show();
    }
}
