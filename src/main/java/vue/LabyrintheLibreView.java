package vue;

import Controleur.LabyrintheController;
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
import modele.labyrinthe.*;
import modele.partie.*;
import vue.utils.ThemeManager;

import java.util.List;

public class LabyrintheLibreView implements Observateur {

    private boolean labyParfait;
    private boolean deplacementEnCours = false;
    private Labyrinthe laby;
    private LabyrintheController controller;
    private int ancienX, ancienY;
    private Rectangle[][] cell;
    private int largeur;
    private int hauteur;
    private double pourcentageMurs;
    private Label compteur;
    private Label labelCptMur;
    private int cpt = 0;
    private int cptMur = 0;
    private Partie partie;
    private Stage stage;
    private Image imgJoueur;
    private Image imgMur;
    private Image imgChemin;
    private ImageView joueurView;
    private StackPane[][] casesPane;
    private int TAILLE_CASE = 0;

    public LabyrintheLibreView(int largeur, int hauteur, double pourcentageMurs, boolean labyParfait) {
        this.largeur = largeur;
        this.hauteur = hauteur;
        this.pourcentageMurs = pourcentageMurs;
        this.labyParfait = labyParfait;
    }
    public void afficher(Stage stage) {
        this.stage = stage;

        // Chargement des images
        imgJoueur = new Image(getClass().getResourceAsStream("/images/joueur.jpg"));
        imgMur = new Image(getClass().getResourceAsStream("/images/mur.jpg"));
        imgChemin = new Image(getClass().getResourceAsStream("/images/chemin.png"));

        
        // Crée le labyrinthe
        if(labyParfait){
            this.laby = GenererLabyrinthe.genererParfait(largeur, hauteur, pourcentageMurs);
        }else{
            this.laby = GenererLabyrinthe.genererAlea(largeur, hauteur, pourcentageMurs);
        }
       
        

        laby.ajouterObservateur(this);
        controller = new LabyrintheController(laby);
        cell = new Rectangle[largeur][hauteur];
        casesPane = new StackPane[largeur][hauteur];
        partie = new Partie(laby);

        int[] entree = laby.getCoordEntree();
        laby.setCoordJoueur(entree[0], entree[1] + 1);
        int[] posJoueur = laby.getCoordJoueur();
        this.ancienX = posJoueur[0];
        this.ancienY = posJoueur[1];

        // Taille des cases calculée une seule fois
        double screenWidth = javafx.stage.Screen.getPrimary().getBounds().getWidth();
        double screenHeight = javafx.stage.Screen.getPrimary().getBounds().getHeight();
        this.TAILLE_CASE = (int) Math.min(screenWidth * 0.6 / largeur, screenHeight * 0.7 / hauteur);

        GridPane grid = new GridPane();
        Parcours parcours = new Parcours(laby);
        List<Case> courtChemin = parcours.plusCourtChemin();

        // Création des cases
        for (int x = 0; x < largeur; x++) {
            for (int y = 0; y < hauteur; y++) {
                StackPane spCase = new StackPane();
                Case c = laby.getGrille()[x][y];
                Rectangle rect = new Rectangle(TAILLE_CASE, TAILLE_CASE);

                if (c.estMur()) {
                    ImageView murView = new ImageView(imgMur);
                    murView.setFitWidth(TAILLE_CASE);
                    murView.setFitHeight(TAILLE_CASE);
                    spCase.getChildren().add(murView);
                } else {
                    ImageView cheminView = new ImageView(imgChemin);
                    cheminView.setOpacity(0.5);
                    cheminView.setFitWidth(TAILLE_CASE);
                    cheminView.setFitHeight(TAILLE_CASE);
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
        joueurView.setFitWidth(TAILLE_CASE);
        joueurView.setFitHeight(TAILLE_CASE);
        casesPane[ancienX][ancienY].getChildren().add(joueurView);

        // Boutons de déplacement
        Button haut = new Button("\u2191");
        Button bas = new Button("\u2193");
        Button gauche = new Button("\u2190");
        Button droite = new Button("\u2192");
        for (Button b : new Button[]{haut, bas, gauche, droite}) {
            b.setFocusTraversable(false);
            b.setMinSize(40, 40);
            b.getStyleClass().add("button-direction");
        }
        haut.setOnAction(e -> controller.deplacerHaut());
        bas.setOnAction(e -> controller.deplacerBas());
        gauche.setOnAction(e -> controller.deplacerGauche());
        droite.setOnAction(e -> controller.deplacerDroite());

        GridPane boutons = new GridPane();
        boutons.add(haut, 1, 0);
        boutons.add(gauche, 0, 1);
        boutons.add(droite, 2, 1);
        boutons.add(bas, 1, 2);
        boutons.setHgap(2);
        boutons.setVgap(2);
        boutons.setAlignment(Pos.CENTER);

        Button reset = new Button("Reset");
        reset.getStyleClass().add("button-principal");
        reset.setOnAction(e -> resetLabyrinthe(stage));

        Button accueil = new Button("Accueil");
        accueil.getStyleClass().add("button-principal");
        accueil.setOnAction(e -> new HomeView().start(stage));

        VBox topBar = new VBox(10, reset, accueil);
        topBar.setPadding(new Insets(10));
        topBar.setAlignment(Pos.TOP_RIGHT);

        VBox panneauGauche = new VBox(10, boutons);
        panneauGauche.setPadding(new Insets(10));
        panneauGauche.setAlignment(Pos.CENTER);

        grid.setAlignment(Pos.CENTER);

        Label CheminMin = new Label("Labyrinthe possible en " + (courtChemin.size() - 2) + " mouvements.");
        compteur = new Label("Nombre de coups : " + cpt);
        labelCptMur = new Label("");

        VBox mouvement = new VBox(5, CheminMin, compteur, labelCptMur);
        mouvement.setPadding(new Insets(10));
        mouvement.setAlignment(Pos.BOTTOM_CENTER);

        Region region = new Region();
        region.setId(ThemeManager.getCurrentBackground());
        region.prefWidthProperty().bind(stage.widthProperty());
        region.prefHeightProperty().bind(stage.heightProperty());

        BorderPane bp = new BorderPane();
        bp.setLeft(panneauGauche);
        bp.setCenter(grid);
        bp.setBottom(mouvement);
        bp.setTop(topBar);
        bp.setBackground(Background.EMPTY);

        StackPane sp = new StackPane(region, bp);

        Scene scene = new Scene(sp);
        scene.getStylesheets().add(getClass().getResource("/vueCss/style.css").toExternalForm());

        stage.setScene(scene);
        stage.setTitle("Labyrinthe Libre");
        stage.setFullScreen(true);
        stage.setFullScreenExitHint("");
        stage.show();
        stage.centerOnScreen();
        bp.requestFocus();

        // Gestion clavier
        bp.setOnKeyPressed(event -> {
            if (deplacementEnCours) return;
            deplacementEnCours = true;
            switch (event.getCode()) {
                case UP -> controller.deplacerHaut();
                case DOWN -> controller.deplacerBas();
                case LEFT -> controller.deplacerGauche();
                case RIGHT -> controller.deplacerDroite();
                default -> {}
            }
        });
    }

    private void resetLabyrinthe(Stage stage) {
        cpt = 0;
        laby = null;
        afficher(stage);
    }

    @Override
    public void mettreAJour(Observable o) {
        if (!(o instanceof Labyrinthe)) return;

        Platform.runLater(() -> {
            deplacementEnCours = false;
            int[] pos = laby.getCoordJoueur();
            int x = pos[0];
            int y = pos[1];

            boolean aFrappeMur = (x == ancienX && y == ancienY);
            if (!aFrappeMur) {
                Rectangle rect = cell[ancienX][ancienY];
                if (rect != null) {
                    ImageView cheminView = new ImageView(imgChemin);
                    cheminView.setFitWidth(TAILLE_CASE);
                    cheminView.setFitHeight(TAILLE_CASE);
                    casesPane[ancienX][ancienY].getChildren().add(cheminView);
                }
                cpt++;
            } else {
                cptMur++;
            }

            // Déplace le joueur
            casesPane[ancienX][ancienY].getChildren().remove(joueurView);
            casesPane[x][y].getChildren().add(joueurView);
            ancienX = x;
            ancienY = y;

            compteur.setText("Nombre de coups : " + cpt);
            labelCptMur.setText(texteCptMur(cptMur));

            if (partie.terminerPartie(laby)) {
                new FinLabyrinthe().afficherFinLibre(new Stage(), stage);
            }
        });
    }

    private String texteCptMur(int cptMur) {
        if (cptMur >= 1005) return "T'es un détraqué toi, t'es quand même resté un total de 33,60 secondes à foncer sans un mur";
        if (cptMur >= 100) return "Bon tu sais quoi? J'abandonne, débrouilles-toi";
        if (cptMur >= 60) return "J'suis pas sûr, mais je crois c'est toujours un mur que tu tapes";
        if (cptMur >= 40) return "Après tout... pourquoi pas hein?";
        if (cptMur >= 20) return "Brique = Mur, Herbe = Chemin, Vert = Entrée, Rouge = Sortie, Champignon = toi, joueur";
        if (cptMur >= 10) return "Hum, les briques marrons sont des murs au cas où";
        if (cptMur >= 2) return "Aïe!";
        return "";
    }
}
