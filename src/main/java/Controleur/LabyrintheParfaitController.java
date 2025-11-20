package Controleur;

import modele.labyrinthe.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class LabyrintheParfaitController {
    private LabyrintheParfait laby;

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
