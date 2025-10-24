/*package vue;

import Controleur.ProgressionController;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ProgressionView {

    private ProgressionController controller;
    public void affiherProg(Stage stage){
        Label prog = new Label("Votre progression");
        prog.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-padding : 40");
        Button etape1 = new Button("Etape 1");
        Button etape2 = new Button("Etape 2");
        Button etape3 = new Button("Etape 3");

        Button[] boutons = {etape1, etape2, etape3};
        for (int i = 0; i < boutons.length; i++) {
            Button b = boutons[i];
            b.setMinWidth(200);
            b.setMinHeight(60);

            if(controller.valideEtape[i]){
                b.setStyle(
                        "-fx-background-color: " +  "green"  + "; " +
                                "-fx-text-fill: white; " +
                                "-fx-font-size: 18px;"
                );
            } else {
                b.setStyle(
                        "-fx-background-color: " +  "red"  + "; " +
                                "-fx-text-fill: white; " +
                                "-fx-font-size: 18px;"
                );
            }
        }

        VBox etapes = new VBox(10, prog, etape1, etape2, etape3);
        etapes.setAlignment(Pos.CENTER);

        BorderPane bp = new BorderPane();
        bp.setCenter(etapes);

        Scene scene = new Scene(bp,600,600);

        stage.setScene(scene);
        stage.setTitle("Progression");
        stage.setFullScreen(true);
        stage.setFullScreenExitHint("");
        stage.show();
    }
}
*/