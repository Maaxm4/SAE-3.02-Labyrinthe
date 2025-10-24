package vue;

import Controleur.LabyrintheController;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import modele.joueur.Joueur;
import modele.labyrinthe.*;
import modele.partie.PartieProgression;

import java.util.List;

public class LabyrintheView implements Observateur{
    private Labyrinthe laby;
    private LabyrintheController controller;
    private int ancienX, ancienY;
    private static final int TAILLE_CASE = 10;
    private Rectangle[][] cell;
    private Joueur joueur;
    private int cpt = 0;
    GridPane miniGrid;
    private Label Compteur;
    private PartieProgression partie;
    private final int VISION = 8;
    private Rectangle[][] miniCell = new Rectangle[VISION][VISION];
    private int numEtape;
    private Difficulte diff;

    private Controleur.ProgressionController progController;

    public LabyrintheView(Joueur joueur, int numEtape, Difficulte diff){
        this.joueur = joueur;
        this.numEtape = numEtape;
        this.diff = diff;
    }
    public void afficherLaby(Stage stage) {
        //Crée un labyrinthe
        int largeur = 30;
        int hauteur = 30;
        this.laby = GenererLabyrinthe.generer(largeur,hauteur,0.45);

        if(numEtape==1){
            this.laby = GenererLabyrinthe.generer(largeur,hauteur,diff.getPourcentage());
        } else if(numEtape == 2) {
            if (diff.getPourcentage() == 0.3) {
                this.laby = GenererLabyrinthe.generer(40, 40, diff.getPourcentage());
            } else if (diff.getPourcentage() == 0.4) {
                this.laby = GenererLabyrinthe.generer(50, 50, diff.getPourcentage());
            } else {
                this.laby = GenererLabyrinthe.generer(60, 60, diff.getPourcentage());
            }
        }
            else {
                this.laby = GenererLabyrinthe.generer(10,10,diff.getPourcentage());
                miniGrid = new GridPane();
                for (int i = 0; i < VISION; i++) {
                    for (int j = 0; j < VISION; j++) {
                        Rectangle r = new Rectangle(20, 20);
                        r.setStroke(Color.GRAY);
                        r.setFill(Color.DARKGRAY);
                        miniGrid.add(r, i, j);
                        miniCell[i][j] = r;
                    }
                }
            }

        this.laby.ajouterObservateur(this);
        this.controller = new LabyrintheController(laby);
        this.cell = new Rectangle[largeur][hauteur];
        this.partie = new PartieProgression(laby,joueur);


        int[] entree = laby.getCoordEntree();
        int ex = entree[0];
        int ey = entree[1];

        laby.setCoordJoueur(ex, ey + 1);

        int[] posJoueur = laby.getCoordJoueur();
        int jx = posJoueur[0];
        int jy = posJoueur[1];

        this.ancienX = jx;
        this.ancienY = jy;

        GridPane grid = new GridPane();


        Parcours parcours = new Parcours(this.laby);
        List<Case> courtChemin = parcours.plusCourtChemin();

        for (int x = 0; x < largeur; x++) {
            for (int y = 0; y < hauteur; y++) {
                Rectangle rect = new Rectangle(TAILLE_CASE, TAILLE_CASE);
                Case c = laby.getGrille()[x][y];
                boolean marqJoueur = x == jx && y == jy;
                boolean marqEntree = x == laby.getCoordEntree()[0] && y == laby.getCoordEntree()[1];
                boolean marqSortie = x == laby.getCoordSortie()[0] && y == laby.getCoordSortie()[1];
                boolean marqChemin = courtChemin.contains(c);

                if (marqJoueur) {
                    rect.setFill(Color.GOLD); //Joueur en GOLD
                } else if (marqEntree) {
                    rect.setFill(Color.GREEN); // entrée
                } else if (marqSortie) {
                    rect.setFill(Color.RED); // sortie
                }else if(marqChemin){
                    rect.setFill(Color.LIGHTBLUE);
                } else {
                    rect.setFill(c.estMur() ? Color.BLACK : Color.WHITE);
                }

                rect.setStroke(Color.GRAY);
                grid.add(rect, x, y);
                cell[x][y] = rect;
            }
        }

        // Bouton Retour
        Button retour = new Button("Retour");
        retour.setStyle(
                "-fx-background-color: #3498db;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 10;" +
                        "-fx-padding: 10 20 10 20;"
        );
        retour.setOnAction(e -> {
            new DefiView(progController,joueur).afficher(stage, numEtape);
        });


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

        haut.setOnAction(e -> controller.deplacerHaut());
        bas.setOnAction(e -> controller.deplacerBas());
        gauche.setOnAction(e -> controller.deplacerGauche());
        droite.setOnAction(e -> controller.deplacerDroite());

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

        if (miniGrid == null) {
            miniGrid = new GridPane(); // grille vide
        }


        HBox affichage = new HBox(30, grid, miniGrid);
        affichage.setAlignment(Pos.CENTER);

        Label CheminMin = new Label("Labyrinthe possible en " + courtChemin.size() + " mouvement.");
        Compteur = new Label("Nombre de coups par " + joueur.getNom() + " : " + this.cpt);

        VBox mouvement = new VBox(5,CheminMin,Compteur);
        mouvement.setPadding(new Insets(10));
        mouvement.setAlignment(Pos.BOTTOM_CENTER);

        Region region = new Region();
        region.setBackground(new Background(new BackgroundFill(
                new LinearGradient(0, 0, 1, 1, true, CycleMethod.NO_CYCLE,
                        new Stop(0, Color.web("#3498db")),
                        new Stop(1, Color.web("#f57c00"))),
                CornerRadii.EMPTY, Insets.EMPTY
        )));
        region.prefWidthProperty().bind(stage.widthProperty());
        region.prefHeightProperty().bind(stage.heightProperty());

        BorderPane bp = new BorderPane();
        bp.setLeft(panneauGauche);
        bp.setCenter(affichage);
        bp.setBottom(mouvement);
        bp.setTop(retour);
        BorderPane.setAlignment(retour, Pos.CENTER);
        BorderPane.setMargin(retour, new Insets(10));

        bp.setBackground(Background.EMPTY);

        StackPane sp = new StackPane();
        sp.getChildren().addAll(region,bp);

        Scene scene = new Scene(sp);
        stage.setScene(scene);
        stage.setTitle("Labyrinthe Progression");
        stage.setFullScreen(true);
        stage.setFullScreenExitHint("");
        stage.show();
        stage.centerOnScreen();
        bp.requestFocus();

        bp.setOnKeyPressed(event -> {
            switch (event.getCode()) {
                case UP -> controller.deplacerHaut();
                case DOWN -> controller.deplacerBas();
                case LEFT -> controller.deplacerGauche();
                case RIGHT -> controller.deplacerDroite();
                default -> {}
            }
        });
    }

    private void majMiniCarte() {
        Color[][] vision = controller.visionZoom();
        for (int i = 0; i < VISION; i++) {
            for (int j = 0; j < VISION; j++) {
                miniCell[i][j].setFill(vision[i][j]);
            }
        }
    }

    @Override
    public void mettreAJour(Observable o) {
        if (o instanceof Labyrinthe) {
            Platform.runLater(() -> {
                int[] pos = laby.getCoordJoueur();
                int x = pos[0];
                int y = pos[1];

                Case ancienneCase = laby.getGrille()[this.ancienX][this.ancienY];
                cell[this.ancienX][this.ancienY].setFill(Color.LIGHTPINK);

                // update la place du joueur
                cell[x][y].setFill(Color.GOLD);

                // mémorise la nouvelle position
                this.ancienX = x;
                this.ancienY = y;
            });
            this.cpt++;
            Compteur.setText("Nombre de coups par " + joueur.getNom() + " : " + this.cpt);
            majMiniCarte();
            if(partie.terminerPartie(laby)){
                Compteur.setText("TEst");
            }
        }

        if (partie.terminerPartie(laby)) {
            // Valider le défi dans la progression du joueur
            joueur.getProgression().validerDefi(numEtape - 1, diff);

            // Tu peux sauvegarder la progression si nécessaire
            // Sauvegarde.majJoueurSer(joueur);

            Compteur.setText("Défi terminé !");
        }

    }
}