package vue;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class FinLabyrinthe {

    public void afficherFin(Stage stage) {

        Label finJeu = new Label("Bravo !");
        finJeu.setStyle("-fx-font-size: 36px; -fx-text-fill: green;");
        finJeu.setAlignment(Pos.CENTER);

        Button passer = new Button("Passer");
        passer.setStyle(
                "-fx-background-color: #3498db;" + "-fx-text-fill: white;" + "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" + "-fx-background-radius: 10;" + "-fx-padding: 10 20 10 20;"
        );

        passer.setMinWidth(80);
        passer.setMinHeight(40);
        passer.setOnAction(e -> {
            stage.close();
        });

        VBox pass = new VBox(20,passer);
        pass.setAlignment(Pos.BOTTOM_RIGHT);
        pass.setStyle("-fx-padding: 5;");


        VBox fin = new VBox(20,finJeu);

        BorderPane bp = new BorderPane();
        bp.setCenter(fin);
        bp.setBottom(pass);

        Scene scene = new Scene(bp,500,300);


        stage.setScene(scene);
        stage.setTitle("");
        stage.show();
    }
}