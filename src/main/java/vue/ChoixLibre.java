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

public class ChoixLibre extends Application {

    @Override
    public void start(Stage stage){
        Label labelPourcentageMurs = new Label("Pourcentage de Murs");
        Label labelLargeur = new Label("Largeur du labyrinthe");
        Label labelHauteur = new Label("Hauteur du labyrinthe");

        TextField champPourcentage = new TextField();
        TextField champLargeur = new TextField();
        TextField champHauteur = new TextField();

        Button valider = new Button("Valider");
        Button annuler = new Button("Annuler");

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

        BorderPane bp = new BorderPane();
        bp.setCenter(contenu);
        bp.setBottom(boutons);

        BorderPane.setAlignment(contenu,Pos.CENTER);

        Scene scene = new Scene(bp,400,400);

        stage.setScene(scene);
        stage.setTitle("Choix Libre");
        stage.setFullScreen(true);
        stage.setFullScreenExitHint("");
        stage.show();
    }
}
