package vue;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import modele.labyrinthe.Labyrinthe;

public class LabyrintheView extends Application {

    private static final int TAILLE_CASE = 40;

    @Override
    public void start(Stage stage) {

        // 1️⃣ Crée un labyrinthe
        Labyrinthe laby = new Labyrinthe(10, 10, null); // ici null ou ta difficulté
        laby.genererMurs(); // génère les murs aléatoires

        GridPane grid = new GridPane();

        // 2️⃣ Parcours la grille et crée les rectangles
        for (int x = 0; x < 10; x++) {
            for (int y = 0; y < 10; y++) {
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
