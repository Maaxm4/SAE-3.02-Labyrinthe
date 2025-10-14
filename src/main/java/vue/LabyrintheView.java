package vue;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class LabyrintheView extends Application {

    private static final int TAILLE_CASE = 40;

    @Override
    public void start(Stage stage) {
        GridPane grid = new GridPane();
        boolean[][] murs = {
                {false, true, false, false, false},
                {false, false, false, true, false},
                {false, true, false, true, false},
                {false, true, false, false, true},
                {false, false, true, false, false}
        };

        for (int y = 0; y < murs.length; y++) {
            for (int x = 0; x < murs[0].length; x++) {
                Rectangle rect = new Rectangle(40, 40);
                rect.setFill(murs[y][x] ? Color.BLACK : Color.WHITE);
                rect.setStroke(Color.GRAY);
                grid.add(rect, x, y);
            }
        }

        stage.setScene(new Scene(grid));
        stage.setTitle("Labyrinthe (Vue seule)");
        stage.show();

    }
    public static void main(String[] args) {
        launch(args);
    }
}
