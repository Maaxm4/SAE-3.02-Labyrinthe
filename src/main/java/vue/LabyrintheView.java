package vue;

import Controleur.LabyrintheController;
import Controleur.ProgressionController;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import modele.joueur.Joueur;
import modele.joueur.Sauvegarde;
import modele.labyrinthe.*;
import modele.partie.PartieProgression;
import vue.utils.ThemeManager;

import java.util.List;

public class LabyrintheView implements Observateur{
    private Labyrinthe laby;
    private LabyrintheController controller;
    private int ancienX, ancienY;
    private boolean[][] decouvert;
    private Rectangle[][] cell;
    private Joueur joueur;
    private int cpt = 0;
    GridPane miniGrid;
    private Label compteur;
    private PartieProgression partie;
    private final int VISION = 8;
    private int vision5;
    private Rectangle[][] miniCell = new Rectangle[VISION][VISION];
    private int numEtape;
    private Difficulte diff;
    private int cptMur=0;
    private Label labelCptMur;
    private Controleur.ProgressionController progController;
    private Stage stage;
    private Image imgJoueur;
    private Image imgMur;
    private Image imgChemin;
    private ImageView joueurView;
    private StackPane[][] casesPane;
    private int taille_case = 0;

    public LabyrintheView(Joueur joueur, int numEtape, Difficulte diff, ProgressionController progController){
        this.joueur = joueur;
        this.numEtape = numEtape;
        this.diff = diff;
        this.progController = progController;
    }
    public void afficherLaby(Stage stage) {
        this.stage = stage;

        // Chargement des images
        imgJoueur = new Image(getClass().getResourceAsStream("/images/joueur.jpg"));
        imgMur = new Image(getClass().getResourceAsStream("/images/mur.jpg"));
        imgChemin = new Image(getClass().getResourceAsStream("/images/chemin.png"));

        //Crée un labyrinthe
        if(numEtape==1){
            this.laby = GenererLabyrinthe.genererAlea(30,30,diff.getPourcentage());
            this.controller = new LabyrintheController(laby);
        } else if(numEtape == 4){
            this.laby = GenererLabyrinthe.genererAlea(8, 6, VISION);
            this.controller = new LabyrintheController(laby);
        }else if(numEtape == 5){
            this.laby = GenererLabyrinthe.genererAlea(25, 25, VISION);
            this.controller = new LabyrintheController(laby);
        }else if(numEtape == 6){
            this.laby = GenererLabyrinthe.genererAlea(25, 25, VISION);
            this.controller = new LabyrintheController(laby);
        }
        else{
            if (diff.getPourcentage() == 0.3) {
                this.laby = GenererLabyrinthe.genererAlea(40, 40, diff.getPourcentage());
                this.controller = new LabyrintheController(laby);
            } else if (diff.getPourcentage() == 0.4) {
                this.laby = GenererLabyrinthe.genererAlea(50, 50, diff.getPourcentage());
                this.controller = new LabyrintheController(laby);
            } else {
                this.laby = GenererLabyrinthe.genererAlea(55, 55, diff.getPourcentage());
                this.controller = new LabyrintheController(laby);
            }
        }

        this.decouvert = new boolean[laby.getLARGEUR()][laby.getHAUTEUR()];

        if(numEtape == 3 || numEtape == 6){
            this.miniGrid = controller.creerMiniGrille(miniCell,VISION);
        }

        int largeur = laby.getLARGEUR();
        int hauteur = laby.getHAUTEUR();
        this.cell = new Rectangle[largeur][hauteur];
        this.casesPane = new StackPane[largeur][hauteur];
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

        // Taille des cases calculée une seule fois
        double screenWidth = javafx.stage.Screen.getPrimary().getBounds().getWidth();
        double screenHeight = javafx.stage.Screen.getPrimary().getBounds().getHeight();
        taille_case = (int) Math.min(screenWidth * 0.6 / largeur, screenHeight * 0.7 / hauteur);

        GridPane grid = new GridPane();
        Parcours parcours = new Parcours(laby);
        List<Case> courtChemin = parcours.plusCourtChemin();

        // Création des cases
        for (int x = 0; x < largeur; x++) {
            for (int y = 0; y < hauteur; y++) {
                Case c = laby.getGrille()[x][y];
                Rectangle rect = new Rectangle(taille_case, taille_case);
                StackPane spCase = new StackPane();

                if (c.estMur()) {
                    ImageView murView = new ImageView(imgMur);
                    murView.setFitWidth(taille_case);
                    murView.setFitHeight(taille_case);
                    spCase.getChildren().add(murView);
                } else {
                    ImageView cheminView = new ImageView(imgChemin);
                    cheminView.setOpacity(0.5);
                    cheminView.setFitWidth(taille_case);
                    cheminView.setFitHeight(taille_case);
                    spCase.getChildren().add(cheminView);

                    rect.setStroke(Color.GRAY);
                    rect.setFill(Color.TRANSPARENT);
                    spCase.getChildren().add(rect);
                    cell[x][y] = rect;
                }

                if (x == laby.getCoordEntree()[0] && y == laby.getCoordEntree()[1]) {
                    rect.setFill(Color.GREEN);
                    cell[x][y] = rect;
                }
                if (x == laby.getCoordSortie()[0] && y == laby.getCoordSortie()[1]) {
                    rect.setFill(Color.RED);
                    cell[x][y] = rect;
                }

                casesPane[x][y] = spCase;
                grid.add(spCase, x, y);
            }
        }

        // Ajout du joueur
        joueurView = new ImageView(imgJoueur);
        joueurView.setFitWidth(taille_case);
        joueurView.setFitHeight(taille_case);
        casesPane[ancienX][ancienY].getChildren().add(joueurView);

        if( numEtape == 5 ){
            vueRestrainte();
        }
        if (numEtape == 6) {
            for (int i = 0; i < VISION; i++) {
                for (int j = 0; j < VISION; j++) {
                    miniCell[i][j].setFill(Color.DARKGRAY);
                }
            }
        }


        // Bouton Retour
        Button retour = new Button("Retour");
        retour.getStyleClass().add("button-principal");
        retour.setOnAction(e ->new DefiView(progController,joueur).afficher(stage, numEtape));

        Button haut = new Button("\u2191");
        Button bas = new Button("\u2193");
        Button gauche = new Button("\u2190");
        Button droite = new Button("\u2192");
        for (Button b : new Button[]{haut, bas, gauche, droite}) {
            b.setFocusTraversable(false);
            b.setMinSize(40, 40);
            b.getStyleClass().add("button-direction");
        }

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

        int nbDeplacements = courtChemin.size()-2;
        Label CheminMin = new Label("Labyrinthe possible en " + nbDeplacements + " mouvement.");
        compteur = new Label("Nombre de coups par " + joueur.getNom() + " : " + this.cpt);
        labelCptMur = new Label(".");

        VBox mouvement = new VBox(5,CheminMin,compteur,labelCptMur);
        mouvement.setPadding(new Insets(10));
        mouvement.setAlignment(Pos.BOTTOM_CENTER);

        Region region = new Region();
        region.setId(ThemeManager.getCurrentBackground());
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

        scene.getStylesheets().add(getClass().getResource("/vueCss/style.css").toExternalForm());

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

    public void vueRestrainte(){
        int[] pos = laby.getCoordJoueur();
        int jx = pos[0];
        int jy = pos[1];

        switch (diff) {
        case FACILE -> this.vision5 = 8;
        case NORMAL -> this.vision5 = 6;
        case DIFFICILE -> this.vision5 = 3;
        default -> this.vision5 = 5;
        }
        int rayon = vision5 / 2;

        for (int x = 0; x < cell.length; x++) {
            for (int y = 0; y < cell[0].length; y++) {
                StackPane pane = casesPane[x][y];
                boolean dansVision = Math.abs(x - jx) <= rayon && Math.abs(y - jy) <= rayon;
                if (dansVision) {
                    pane.setOpacity(1.0);
                } else {
                    pane.setOpacity(0.15);  // beaucoup plus visible
                }

            }
        }
    }

    private void majVueGlobal() {
        int[] pos = laby.getCoordJoueur();
        int jx = pos[0];
        int jy = pos[1];

        int rayon;
        switch (diff) {
            case FACILE -> rayon = 7;
            case NORMAL -> rayon = 4;
            case DIFFICILE -> rayon = 3;
            default -> rayon = 5;
        }

        // Marquer la zone visible autour du joueur
        for (int x = Math.max(0, jx - rayon); x <= Math.min(laby.getLARGEUR() - 1, jx + rayon); x++) {
            for (int y = Math.max(0, jy - rayon); y <= Math.min(laby.getHAUTEUR() - 1, jy + rayon); y++) {
                decouvert[x][y] = true;
            }
        }

        // Mettre à jour l'affichage sur la grande grille
        for (int x = 0; x < laby.getLARGEUR(); x++) {
            for (int y = 0; y < laby.getHAUTEUR(); y++) {
                StackPane pane = casesPane[x][y];
                if (pane == null) continue; // murs ou images ignorées
                if (!decouvert[x][y]) {
                    pane.setOpacity(0.03);                  // presque invisible
                } else {
                    pane.setOpacity(1.0);                   // visible
                    // Réaffiche sortie correctement
                    if (x == laby.getCoordSortie()[0] && y == laby.getCoordSortie()[1]) {
                    }
                    // Réaffiche entrée
                    if (x == laby.getCoordEntree()[0] && y == laby.getCoordEntree()[1]) {
                    }
                }
            }
        }
    }


    @Override
    public void mettreAJour(Observable o) {
        if (!(o instanceof Labyrinthe)) return;

        int[] pos = laby.getCoordJoueur();
        int x = pos[0];
        int y = pos[1];

        Platform.runLater(() -> {
            // --- Étape 5 : vue restreinte ---
            if (numEtape == 5) {
                vueRestrainte();
                casesPane[ancienX][ancienY].getChildren().remove(joueurView);
                casesPane[x][y].getChildren().add(joueurView);
                ancienX = x;
                ancienY = y;// met l'opacité selon vision
            }
            // --- Étapes 3 et 6 : mini-carte uniquement ---
            else if (numEtape == 6) {
                majMiniCarte();
                majVueGlobal();   // applique le masque sur la grande grille
            }
            else if (numEtape == 3) {
                majMiniCarte();
            }

            // --- Autres étapes : vue normale avec joueur qui bouge ---
            else {
                boolean aFrappeMur = (x == ancienX && y == ancienY);
                if (!aFrappeMur) {
                    Rectangle rect = cell[ancienX][ancienY];
                    if (rect != null) {
                        ImageView cheminView = new ImageView(imgChemin);
                        cheminView.setFitWidth(taille_case);
                        cheminView.setFitHeight(taille_case);
                        casesPane[ancienX][ancienY].getChildren().add(cheminView);
                    }
                    cpt++;
                } else {
                    cptMur++;
                }

                // Déplacement joueur uniquement si étape normale
                casesPane[ancienX][ancienY].getChildren().remove(joueurView);
                casesPane[x][y].getChildren().add(joueurView);
                ancienX = x;
                ancienY = y;

                compteur.setText("Nombre de coups : " + cpt);
                labelCptMur.setText(texteCptMur(cptMur));
            }
        });

        // Fin de partie
        if (partie.terminerPartie(laby, joueur.getProgression(), diff)) {
            laby.bloquerMouvement();
            joueur.getProgression().validerDefi(numEtape - 1, diff);
            Sauvegarde.majJoueurSer(joueur);
            compteur.setText("Défi terminé !");
            if (partie.terminerPartie(laby)) {
                new FinLabyrinthe().afficherFin(new Stage(), stage, progController, joueur, numEtape);
            }
        }
    }

    private String texteCptMur(int cptMur) {
        if (cptMur >= 1005) return "T'es un détraqué toi, t'es quand même resté un total de 33,60 secondes à foncer sans un mur";
        if (cptMur >= 100) return "Bon tu sais quoi? J'abandonne, débrouilles-toi";
        if (cptMur >= 60) return "J'suis pas sûr, mais je crois c'est toujours un mur que tu tapes";
        if (cptMur >= 40) return "Après tout... pourquoi pas hein?";
        if (cptMur >= 20) return "Briques = Mur, Herbe = Chemin, Vert = Entrée, Rouge = Sortie, Champignon = toi, joueur";
        if (cptMur >= 10) return "Hum, les briques sont des murs au cas où";
        if (cptMur >= 2) return "Aïe!";
        return "";
    }
}