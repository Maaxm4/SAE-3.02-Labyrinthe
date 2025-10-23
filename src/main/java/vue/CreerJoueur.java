package vue;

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
import modele.joueur.Joueur;

public class CreerJoueur extends Application {
    public void start(Stage stage) {

        Label chargeProfil = new Label("Creer votre profil");
        Label labelNom = new Label("Nom du joueur");
        TextField champNom = new TextField();
        champNom.setPromptText("Entrez votre nom");

        HBox ligneNom = new HBox(10, labelNom,champNom);
        ligneNom.setAlignment(Pos.CENTER);
        ligneNom.setStyle("-fx-padding: 10;");

        VBox contenu = new VBox(20,chargeProfil,ligneNom);
        contenu.setAlignment(Pos.CENTER);
        contenu.setStyle("-fx-padding: 20;");

        Button annuler = new Button("Annuler");
        Button valider = new Button("Valider");
        Button chargerProfil = new Button("Charger Profil");

        chargerProfil.setOnAction(e -> {
            new ChargerProfil().start(stage);
        });

        valider.setOnAction(e -> {
            String nom = champNom.getText();
            String mdp = "a";
            Joueur joueur = new Joueur(nom,mdp);
        });

        annuler.setOnAction(e ->{
            new HomeView().start(stage);
        });

        HBox boutons = new HBox(10,chargerProfil, valider, annuler);
        boutons.setAlignment(Pos.BOTTOM_RIGHT);
        boutons.setStyle("-fx-padding: 20;");

        BorderPane bp = new BorderPane();
        bp.setCenter(contenu);
        bp.setBottom(boutons);

        Scene scene = new Scene(bp, 400, 300);

        stage.setScene(scene);
        stage.setTitle("Creer Joueur");
        stage.setFullScreen(true);
        stage.setFullScreenExitHint("");
        stage.show();
    }
}
