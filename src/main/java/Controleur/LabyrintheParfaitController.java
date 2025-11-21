package Controleur;

import modele.labyrinthe.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class LabyrintheParfaitController {
    private LabyrintheParfait laby;
    public final int VISION = 8;

    public LabyrintheParfaitController(LabyrintheParfait laby) {
        this.laby = laby;
    }

    // Déplacements avec vérification des murs
    public void deplacerHaut() {
        deplacer(Direction.HAUT);
    }

    public void deplacerBas() {
        deplacer(Direction.BAS);
    }

    public void deplacerGauche() {
        deplacer(Direction.GAUCHE);
    }

    public void deplacerDroite() {
        deplacer(Direction.DROITE);
    }

    public GridPane creerMiniGrille(Rectangle[][] miniCell, int vision) {
        GridPane miniGrid = new GridPane();
        for (int i = 0; i < vision; i++) {
            for (int j = 0; j < vision; j++) {
                Rectangle r = new Rectangle(20, 20);
                r.setStroke(Color.GRAY);
                r.setFill(Color.DARKGRAY);
                miniCell[i][j] = r;
                miniGrid.add(r, i, j);
            }
        }
        return miniGrid;
    }

    public Color[][] visionZoom(){
        int[] pos = laby.getCoordJoueur();
        int jx = pos[0];
        int jy = pos[1];
        int centre = VISION / 2;

        Color[][] vision = new Color[VISION][VISION];

        for (int cx = -centre; cx < centre; cx++) {
            for (int cy = -centre; cy < centre; cy++) {
                int x = jx + cx;
                int y = jy + cy;
                int gx = cx + centre;
                int gy = cy + centre;
                boolean marqEntree = x == laby.getCoordEntree()[0] && y == laby.getCoordEntree()[1];
                boolean marqSortie = x == laby.getCoordSortie()[0] && y == laby.getCoordSortie()[1];

                if (x < 0 || y < 0 || x >= laby.getLARGEUR() || y >= laby.getHAUTEUR()) {
                    vision[gx][gy] = Color.BLACK; // hors limites
                } else {
                    Case c = laby.getGrille()[x][y];
                    if (x == jx && y == jy) {
                        vision[gx][gy] = Color.GOLD;
                    } else if (c.estMur()) {
                        vision[gx][gy] = Color.BLACK;
                    } else if(marqEntree){
                        vision[gx][gy] = Color.GREEN;
                    } else if(marqSortie){
                        vision[gx][gy] = Color.RED;
                    }else {
                        vision[gx][gy] = Color.WHITE;
                    }
                }
            }
        }

        return vision;
    }

    private void deplacer(Direction dir) {
        int[] pos = laby.getCoordJoueur();
        int x = pos[0];
        int y = pos[1];
        int nx = x;
        int ny = y;

        switch (dir) {
            case HAUT -> ny = y - 1;
            case BAS -> ny = y + 1;
            case GAUCHE -> nx = x - 1;
            case DROITE -> nx = x + 1;
        }

        // Vérifie les limites
        if (nx < 0 || ny < 0 || nx >= laby.getLARGEUR() || ny >= laby.getHAUTEUR()) return;

        // Vérifie le mur entre cases
        if (murEntreCases(x, y, nx, ny)) return;

        // Déplace le joueur
        laby.setCoordJoueur(new int[]{nx, ny});

        // Notifie la vue pour mettre à jour l'affichage
        laby.notifierObservateurs();
    }

    // Vérifie s'il y a un mur entre deux cases (horizontal ou vertical)
    private boolean murEntreCases(int x1, int y1, int x2, int y2) {
        if (x1 == x2) { // Déplacement vertical
            int minY = Math.min(y1, y2);
            return laby.murHorizontaux[minY][x1];
        } else if (y1 == y2) { // Déplacement horizontal
            int minX = Math.min(x1, x2);
            return laby.mursVerticaux[minX][y1];
        }
        return true; // Déplacement diagonal impossible
    }

    public enum Direction {
        HAUT, BAS, GAUCHE, DROITE
    }
}
