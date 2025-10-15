package vue;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import modele.labyrinthe.GenererLabyrinthe;
import modele.labyrinthe.Labyrinthe;

public class LabyrintheView extends Application {

    private static final int TAILLE_CASE = 10;

    @Override
    public void start(Stage stage) {

        //Crée un labyrinthe
        int largeur = 20;
        int hauteur = 20;
        Labyrinthe laby = GenererLabyrinthe.generer(largeur,hauteur,0.3);

        GridPane grid = new GridPane();

        for (int x = 0; x < largeur; x++) {
            for (int y = 0; y < hauteur; y++) {
                Rectangle rect = new Rectangle(TAILLE_CASE, TAILLE_CASE);
                // estMur() renvoie true ou false selon la génération
                rect.setFill(laby.getGrille()[x][y].estMur() ? Color.BLACK : Color.WHITE);
                rect.setStroke(Color.GRAY);
                grid.add(rect, x, y);
            }
        }
        Scene scene = new Scene(grid);
        stage.setScene(scene);
        stage.setTitle("Labyrinthe aléatoire");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
