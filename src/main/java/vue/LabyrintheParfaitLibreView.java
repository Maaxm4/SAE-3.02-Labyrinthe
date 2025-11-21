package vue;

import Controleur.LabyrintheParfaitController;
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
import javafx.stage.Stage;
import modele.labyrinthe.*;
import modele.partie.Partie;
import vue.utils.ThemeManager;

public class LabyrintheParfaitLibreView implements Observateur {

    private boolean deplacementEnCours = false;
    private LabyrintheParfait laby;
    private LabyrintheParfaitController controller;
    private int ancienX, ancienY;
    private Label compteur;
    private Label labelCptMur;
    private int cpt = 0;
    private int cptMur = 0;
    private Partie partie;
    private Stage stage;
    private Image imgJoueur;
    private Image imgChemin;
    private ImageView joueurView;
    private StackPane[][] casesPane;
    private int taille_case = 40;

    public LabyrintheParfaitLibreView(int largeur, int hauteur, double distanceMin) {
        this.laby = GenererLabyrinthe.genererParfait(largeur, hauteur, distanceMin);
    }

    public void afficher(Stage stage) {
        this.stage = stage;

        // Images
        imgJoueur = new Image(getClass().getResourceAsStream("/images/joueur.jpg"));
        imgChemin = new Image(getClass().getResourceAsStream("/images/chemin.png"));

        laby.ajouterObservateur(this);
        controller = new LabyrintheParfaitController(laby);
        partie = new Partie(laby);

        int[] entree = laby.getCoordEntree();
        laby.setCoordJoueur(entree[0], entree[1]);
        int[] posJoueur = laby.getCoordJoueur();
        ancienX = posJoueur[0];
        ancienY = posJoueur[1];

        // Calcul taille des cases
        double screenWidth = javafx.stage.Screen.getPrimary().getBounds().getWidth();
        double screenHeight = javafx.stage.Screen.getPrimary().getBounds().getHeight();
        taille_case = (int) Math.min(screenWidth * 0.6 / laby.getLARGEUR(), screenHeight * 0.7 / laby.getHAUTEUR());

        // Grille
        GridPane grid = new GridPane();
        casesPane = new StackPane[laby.getLARGEUR()][laby.getHAUTEUR()];

        for (int x = 0; x < laby.getLARGEUR(); x++) {
            for (int y = 0; y < laby.getHAUTEUR(); y++) {
                StackPane spCase = new StackPane();
                spCase.setPrefSize(taille_case, taille_case);
                spCase.setAlignment(Pos.CENTER);
                spCase.setPadding(Insets.EMPTY);
                GridPane.setMargin(spCase, Insets.EMPTY);

                // Murs en bordures
                Color murColor = Color.web("#4E342E");
                double epaisseur = 0.8;
                boolean murHaut = (y == 0) || laby.murHorizontaux[y - 1][x];
                boolean murBas = (y == laby.getHAUTEUR() - 1) || laby.murHorizontaux[y][x];
                boolean murGauche = (x == 0) || laby.mursVerticaux[x - 1][y];
                boolean murDroite = (x == laby.getLARGEUR() - 1) || laby.mursVerticaux[x][y];
                spCase.setBorder(new Border(new BorderStroke(Color.BLACK, BorderStrokeStyle.SOLID, CornerRadii.EMPTY,
                        new BorderWidths(murHaut ? epaisseur : 0, murDroite ? epaisseur : 0, murBas ? epaisseur : 0, murGauche ? epaisseur : 0))));

                // Fond chemin
                ImageView cheminView = new ImageView(imgChemin);
                cheminView.setFitWidth(taille_case);
                cheminView.setFitHeight(taille_case);
                cheminView.setPreserveRatio(false);
                cheminView.setSmooth(true);
                cheminView.setOpacity(0.5);
                spCase.getChildren().add(cheminView);

                // Entrée et sortie en couleur
                Region overlay = new Region();
                overlay.setPrefSize(taille_case, taille_case);

                if (x == laby.getCoordEntree()[0] && y == laby.getCoordEntree()[1]) {
                    overlay.setBackground(new Background(new BackgroundFill(Color.GREEN, CornerRadii.EMPTY, Insets.EMPTY)));
                } else if (x == laby.getCoordSortie()[0] && y == laby.getCoordSortie()[1]) {
                    overlay.setBackground(new Background(new BackgroundFill(Color.RED, CornerRadii.EMPTY, Insets.EMPTY)));
                } else {
                    overlay.setBackground(Background.EMPTY);
                }

                spCase.getChildren().add(overlay);

                casesPane[x][y] = spCase;
                grid.add(spCase, x, y);
            }
        }


        // Joueur
        joueurView = new ImageView(imgJoueur);
        joueurView.setFitWidth(taille_case - 4);
        joueurView.setFitHeight(taille_case - 4);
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
        boutons.setHgap(5);
        boutons.setVgap(5);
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

        int nbDeplacements = CheminMinimum.plusCourtCheminParfait(laby).size()-2;
        Label CheminMin = new Label("Labyrinthe possible en " + nbDeplacements + " mouvement.");

        compteur = new Label("Nombre de coups : " + cpt);
        labelCptMur = new Label("");
        VBox panneauBas = new VBox(5,CheminMin, compteur, labelCptMur);
        panneauBas.setPadding(new Insets(10));
        panneauBas.setAlignment(Pos.BOTTOM_CENTER);

        VBox panneauGauche = new VBox(20, boutons);
        panneauGauche.setPadding(new Insets(10));
        panneauGauche.setAlignment(Pos.CENTER);

        grid.setAlignment(Pos.CENTER);

        Region background = new Region();
        background.setId(ThemeManager.getCurrentBackground());
        background.prefWidthProperty().bind(stage.widthProperty());
        background.prefHeightProperty().bind(stage.heightProperty());

        BorderPane bp = new BorderPane();
        bp.setLeft(panneauGauche);
        bp.setCenter(grid);
        bp.setBottom(panneauBas);
        bp.setTop(topBar);
        bp.setBackground(Background.EMPTY);

        StackPane root = new StackPane(background, bp);

        Scene scene = new Scene(root);
        scene.getStylesheets().add(getClass().getResource("/vueCss/style.css").toExternalForm());

        stage.setScene(scene);
        stage.setTitle("Labyrinthe Parfait");
        stage.setFullScreen(true);
        stage.setFullScreenExitHint("");
        stage.show();
        stage.centerOnScreen();
        bp.requestFocus();

        // Déplacements clavier
        bp.setOnKeyPressed(event -> {
            switch (event.getCode()) {
                case UP -> controller.deplacerHaut();
                case DOWN -> controller.deplacerBas();
                case LEFT -> controller.deplacerGauche();
                case RIGHT -> controller.deplacerDroite();
            }
        });
    }

    private void resetLabyrinthe(Stage stage) {
        cpt = 0;
        laby = GenererLabyrinthe.genererParfait(laby.getLARGEUR(), laby.getHAUTEUR(), 0);
        afficher(stage);
    }

    @Override
    public void mettreAJour(Observable o) {
        if (!(o instanceof LabyrintheParfait)) return;

        Platform.runLater(() -> {
            deplacementEnCours = false;
            int[] pos = laby.getCoordJoueur();
            int x = pos[0];
            int y = pos[1];

            boolean aFrappeMur = (x == ancienX && y == ancienY);
            if (!aFrappeMur) {
                StackPane ancienneCase = casesPane[ancienX][ancienY];
                ImageView cheminView = new ImageView(imgChemin);
                cheminView.setFitWidth(taille_case);
                cheminView.setFitHeight(taille_case);
                // Ajout derrière les autres enfants
                ancienneCase.getChildren().add(0, cheminView);
                cpt++;
            } else {
                cptMur++;
            }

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
        if (cptMur >= 20) return "Brique = Mur, Herbe = Chemin, Vert = Entrée, Rouge = Sortie, Joueur = toi";
        if (cptMur >= 10) return "Hum, les briques marrons sont des murs au cas où";
        if (cptMur >= 2) return "Aïe!";
        return "";
    }
}
