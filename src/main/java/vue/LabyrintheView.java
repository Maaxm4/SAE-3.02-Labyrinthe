package vue;

import Controleur.LabyrintheController;
import Controleur.ProgressionController;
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
import modele.joueur.*;
import modele.joueur.Progression;
import modele.labyrinthe.*;
import modele.partie.Partie;
import modele.partie.PartieProgression;

import java.util.List;

public class LabyrintheView implements Observateur{
    private Labyrinthe laby;
    private LabyrintheController controller;
    private int ancienX, ancienY;
    private Rectangle[][] cell;
    private Joueur joueur;
    private int cpt = 0;
    GridPane miniGrid;
    private Label compteur;
    private PartieProgression partie;
    private final int VISION = 8;
    private Rectangle[][] miniCell = new Rectangle[VISION][VISION];
    private int numEtape;
    private Difficulte diff;
    private int cptMur=0;
    private Label labelCptMur;

    private Controleur.ProgressionController progController;

    public LabyrintheView(Joueur joueur, int numEtape, Difficulte diff, ProgressionController progController){
        this.joueur = joueur;
        this.numEtape = numEtape;
        this.diff = diff;
        this.progController = progController;
    }
    public void afficherLaby(Stage stage) {
        //Crée un labyrinthe
        if(numEtape==1){
            this.laby = GenererLabyrinthe.generer(30,30,diff.getPourcentage());
            this.controller = new LabyrintheController(laby);
        } else if(numEtape == 2) {
            if (diff.getPourcentage() == 0.3) {
                this.laby = GenererLabyrinthe.generer(40, 40, diff.getPourcentage());
                this.controller = new LabyrintheController(laby);
            } else if (diff.getPourcentage() == 0.4) {
                this.laby = GenererLabyrinthe.generer(50, 50, diff.getPourcentage());
                this.controller = new LabyrintheController(laby);
            } else {
                this.laby = GenererLabyrinthe.generer(55, 55, diff.getPourcentage());
                this.controller = new LabyrintheController(laby);
            }
        }
        else {
            if (diff.getPourcentage() == 0.3) {
                this.laby = GenererLabyrinthe.generer(40, 40, diff.getPourcentage());
                this.controller = new LabyrintheController(laby);
            } else if (diff.getPourcentage() == 0.4) {
                this.laby = GenererLabyrinthe.generer(50, 50, diff.getPourcentage());
                this.controller = new LabyrintheController(laby);
            } else {
                this.laby = GenererLabyrinthe.generer(55, 55, diff.getPourcentage());
                this.controller = new LabyrintheController(laby);
            }
        }

        if(numEtape == 3){
            this.miniGrid = controller.creerMiniGrille(miniCell,VISION);
        }

        int largeur = laby.getLARGEUR();
        int hauteur = laby.getHAUTEUR();
        this.cell = new Rectangle[largeur][hauteur];
        this.partie = new PartieProgression(laby,joueur);
        this.laby.ajouterObservateur(this);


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
        List<Case> courtChemin = parcours.plusCourtChemin() ;

        for (int x = 0; x < largeur; x++) {
            for (int y = 0; y < hauteur; y++) {
                double screenWidth = javafx.stage.Screen.getPrimary().getBounds().getWidth();
                double screenHeight = javafx.stage.Screen.getPrimary().getBounds().getHeight();
                double maxGridWidth = screenWidth * 0.7;
                double maxGridHeight = screenHeight * 0.8;
                final int TAILLE_CASE = (int) Math.min(maxGridWidth / largeur, maxGridHeight / hauteur);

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
        haut.setStyle(
                "-fx-background-color: #6050dc;" + "-fx-text-fill: white;" + "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" + "-fx-background-radius: 10;" + "-fx-padding: 10 10 10 10;"
        );
        Button bas = new Button("\u2193");
        bas.setStyle(
                "-fx-background-color: #6050dc;" + "-fx-text-fill: white;" + "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" + "-fx-background-radius: 10;" + "-fx-padding: 10 10 10 10;"
        );
        Button gauche = new Button("\u2190");
        gauche.setStyle(
                "-fx-background-color: #6050dc;" + "-fx-text-fill: white;" + "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" + "-fx-background-radius: 10;" + "-fx-padding: 10 10 10 10;"
        );
        Button droite = new Button("\u2192");
        droite.setStyle(
                "-fx-background-color: #6050dc;" + "-fx-text-fill: white;" + "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" + "-fx-background-radius: 10;" + "-fx-padding: 10 10 10 10;"
        );

        haut.setFocusTraversable(false);
        bas.setFocusTraversable(false);
        gauche.setFocusTraversable(false);
        droite.setFocusTraversable(false);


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
        grid.setAlignment(Pos.CENTER);
        miniGrid.setAlignment(Pos.CENTER);

        int nbChemin = courtChemin.size() -2;
        Label CheminMin = new Label("Labyrinthe possible en " + nbChemin + " mouvement.");
        compteur = new Label("Nombre de coups par " + joueur.getNom() + " : " + this.cpt);
        labelCptMur = new Label(".");

        VBox mouvement = new VBox(5,CheminMin,compteur,labelCptMur);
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
        bp.setCenter(grid);
        if(miniGrid != null){
            bp.setRight(miniGrid);
        }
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
            int[] pos = laby.getCoordJoueur();
            int x = pos[0];
            int y = pos[1];
            if(numEtape == 1 || numEtape == 2) {
                Platform.runLater(() -> {

                    Case ancienneCase = laby.getGrille()[this.ancienX][this.ancienY];
                    cell[this.ancienX][this.ancienY].setFill(Color.LIGHTPINK);

                    // update la place du joueur
                    cell[x][y].setFill(Color.GOLD);

                    // mémorise la nouvelle position
                    this.ancienX = x;
                    this.ancienY = y;
                    if (partie.terminerPartie(laby, joueur.getProgression(), diff)) {
                        laby.bloquerMouvement();
                        joueur.getProgression().validerDefi(numEtape - 1, diff);

                        // Tu peux sauvegarder la progression si nécessaire
                        // Sauvegarde.majJoueurSer(joueur);

                        compteur.setText("Défi terminé !");
                        new FinLabyrinthe().afficherFin(new Stage());
                    }

                });
            }else{
                majMiniCarte();
            }

            boolean aFrappeMur = (x == this.ancienX && y == this.ancienY);
            if (aFrappeMur) {
                cptMur++;
            } else {
                // mettre à jour la case précédente seulement si le joueur a bougé
                if(numEtape ==1 || numEtape == 2){cell[this.ancienX][this.ancienY].setFill(Color.LIGHTPINK);}
                this.cpt++;
            }

            compteur.setText("Nombre de coups : " + this.cpt);
            if(cptMur >= 1005){
                labelCptMur.setText("T'es un détraqué toi, t'es quand même resté un total de 33,60 secondes à foncer sans un mur");
            }else if(cptMur >=100){
                labelCptMur.setText("Bon tu sais quoi? J'abandonne, débrouilles-toi");
            } else if(cptMur >= 60){
                labelCptMur.setText("J'suis pas sûr, mais je crois c'est toujours un mur que tu tapes");
            } else if (cptMur>=40) {
                labelCptMur.setText("Après tout... pourquoi pas hein?");
            } else if(cptMur >=20){
                labelCptMur.setText("Noir = Mur, Blanc: Cheminx, Vert: Entrée, Rouge: Sortie, Gold : toi, joueur");
            } else if (cptMur >=10){
                labelCptMur.setText("Hum, les cases noires sont des murs au cas où");
            } else if(cptMur >= 2){
                labelCptMur.setText("Aïe!");
            } else {
                labelCptMur.setText("");
            }
            System.out.println(cptMur);
        }

        Difficulte diff = this.diff;

        if (partie.terminerPartie(laby, joueur.getProgression(), diff)) {
            // Valider le défi dans la progression du joueur
            laby.bloquerMouvement();
            joueur.getProgression().validerDefi(numEtape - 1, diff);

            // Tu peux sauvegarder la progression si nécessaire
            Sauvegarde.majJoueurSer(joueur);

            compteur.setText("Défi terminé !");
            new FinLabyrinthe().afficherFin(new Stage());
        }

    }
}