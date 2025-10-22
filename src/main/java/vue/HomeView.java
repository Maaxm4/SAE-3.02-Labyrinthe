package vue;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import modele.joueur.Joueur;

public class HomeView extends Application {

    @Override
    public void start(Stage stage) {
        //Image image = new Image(getClass().getResourceAsStream("/image/Labyfelemwane.png"));
        //ImageView imageView = new ImageView(image);
        //imageView.setFitHeight(200);
        //imageView.setPreserveRatio(true);

        Label nomJeu = new Label("LABYFÉLEMWANE");

        Button chargerProfil = new Button("Charger un profil");
        Button partieLibre = new Button("Lancer une partie libre");

        VBox vb = new VBox(20);
        vb.getChildren().addAll(nomJeu, chargerProfil, partieLibre);
        vb.setStyle("-fx-alignment: center; -fx-padding: 50;");

        Scene scene = new Scene(vb, 400, 400);

        partieLibre.setOnAction(e -> {
//            ChoixLibre choixLibre = new ChoixLibre();
//            choixLibre.start(stage);
            new ChoixLibre().start(stage);
        });

        chargerProfil.setOnAction(e -> {
            ChargerProfil cp = new ChargerProfil();
            cp.start(stage);
        });

        stage.setScene(scene);
        stage.setTitle("Accueil");
        stage.show();
    }
}
