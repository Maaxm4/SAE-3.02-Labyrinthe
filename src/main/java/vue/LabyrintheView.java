package vue;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import modele.joueur.Joueur;
import modele.labyrinthe.Case;
import modele.labyrinthe.Direction;
import modele.labyrinthe.GenererLabyrinthe;
import modele.labyrinthe.Labyrinthe;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.application.Platform;         
import modele.labyrinthe.Observable;          
import modele.labyrinthe.Observateur;

import java.awt.*;

import modele.joueur.Joueur;

public class LabyrintheView extends Application implements Observateur{

    private Labyrinthe laby;
    private GridPane grid;

    private static final int TAILLE_CASE = 10;

    private Joueur joueur;
    public LabyrintheView(Joueur joueur){
        this.joueur = joueur;
    }

    @Override
    public void start(Stage stage) {

        //Crée un labyrinthe
        int largeur = 20;
        int hauteur = 20;
        Labyrinthe laby = GenererLabyrinthe.generer(largeur,hauteur,0.45);

        int[] entree = laby.getCoordEntree();
        int ex = entree[0];
        int ey = entree[1];

        laby.setCoordJoueur(ex, ey);

        laby.ajouterObservateur(this);

        int[] posJoueur = laby.getCoordJoueur();
        int jx = posJoueur[0];
        int jy = posJoueur[1];



        GridPane grid = new GridPane();

        for (int x = 0; x < largeur; x++) {
            for (int y = 0; y < hauteur; y++) {
                Rectangle rect = new Rectangle(TAILLE_CASE, TAILLE_CASE);
                Case c = laby.getGrille()[x][y];
                
                
                
                if (x == jx && y == jy) {
                    rect.setFill(Color.GOLD);
                }
                if (c.estChemin()) {
                    rect.setFill(Color.LIGHTBLUE); // chemin en bleu clair
                } else if (x == laby.getCoordEntree()[0] && y == laby.getCoordEntree()[1]) {
                    rect.setFill(Color.GREEN); // entrée
                } else if (x == laby.getCoordSortie()[0] && y == laby.getCoordSortie()[1]) {
                    rect.setFill(Color.RED); // sortie
                } else {
                    rect.setFill(c.estMur() ? Color.BLACK : Color.WHITE);
                }

                rect.setStroke(Color.GRAY);
                grid.add(rect, x, y);
            }
        }


        //Boutons directions
        Button haut = new Button("\u2191");
        Button bas = new Button("\u2193");
        Button gauche = new Button("\u2190");
        Button droite = new Button("\u2192");

        haut.setMinSize(40, 40);
        bas.setMinSize(40, 40);
        gauche.setMinSize(40, 40);
        droite.setMinSize(40, 40);

        GridPane boutons = new GridPane();
        boutons.add(haut, 1, 0);
        boutons.add(gauche, 0, 1);
        boutons.add(droite, 2, 1);
        boutons.add(bas, 1, 2);
        boutons.setHgap(2);
        boutons.setVgap(2);
        boutons.setAlignment(Pos.CENTER);

        haut.setOnAction(e -> laby.deplacerJoueur(Direction.HAUT));
        bas.setOnAction(e -> laby.deplacerJoueur(Direction.BAS));
        gauche.setOnAction(e -> laby.deplacerJoueur(Direction.GAUCHE));
        droite.setOnAction(e -> laby.deplacerJoueur(Direction.DROITE));

        


        //infos joueur
        Label Nom = new Label("Joueur : " + joueur.getNom());
        Label Etape = new Label("Etape : " + joueur.getProgression().getIntEtapeActuelle());
        Label Defi = new Label("Defi : ");

        VBox infos = new VBox(5,Nom,Etape,Defi);
        infos.setPadding(new Insets(10));
        infos.setAlignment(Pos.TOP_CENTER);

        VBox panneauGauche = new VBox(10,infos,boutons);
        panneauGauche.setPadding(new Insets(10));
        panneauGauche.setAlignment(Pos.CENTER);


        BorderPane v = new BorderPane();
        v.setLeft(panneauGauche);
        v.setCenter(grid);


        Scene scene = new Scene(v);
        stage.setScene(scene);
        stage.setTitle("Labyrinthe aléatoire");
        stage.show();
    }

     private void construireGrille() {
        grid.getChildren().clear();
        int largeur = laby.getLARGEUR();
        int hauteur = laby.getHAUTEUR();

        for (int x = 0; x < largeur; x++) {
            for (int y = 0; y < hauteur; y++) {
                Rectangle rect = new Rectangle(TAILLE_CASE, TAILLE_CASE);
                Case c = laby.getGrille()[x][y];

                
                if (c.estChemin()) {
                    rect.setFill(Color.LIGHTBLUE);
                }
                
                if (x == laby.getCoordEntree()[0] && y == laby.getCoordEntree()[1]) {
                    rect.setFill(Color.GREEN);
                } else if (x == laby.getCoordSortie()[0] && y == laby.getCoordSortie()[1]) {
                    rect.setFill(Color.RED);
                } else {
                    rect.setFill(c.estMur() ? Color.BLACK : Color.WHITE);
                }

                rect.setStroke(Color.GRAY);
                grid.add(rect, x, y);
            }
        }
    }

    @Override
    public void mettreAJour(Observable o) {
        if (o instanceof Labyrinthe) {
            Platform.runLater(() -> construireGrille());
        }
    }
    
}
