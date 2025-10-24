package modele.labyrinthe;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
Classe Genererlabyrinthe
 */
public class GenererLabyrinthe {

    /**
     * Génère un labyrinthe avec les dimensions et le pourcentage de murs spécifiés.
     *
     * @param largeur Largeur du labyrinthe.
     * @param hauteur Hauteur du labyrinthe.
     * @param pourcentageMurs Pourcentage de cellules qui seront des murs (entre 0 et 1).
     * @return Un labyrinthe généré avec un chemin garanti.
     */
    public static Labyrinthe generer(int largeur, int hauteur, double pourcentageMurs) {
        Labyrinthe laby = new Labyrinthe(largeur, hauteur, null);
        Parcours prc = new Parcours(laby);
        List<Case> chemin = prc.genererChemin();

        Random rand = new Random();

        // Création de la grille
        for (int x = 0; x < largeur; x++) {
            for (int y = 0; y < hauteur; y++) {
                Case c = laby.getCase(x, y);

                // Entrée et sortie
                if (chemin.contains(c)) {
                    c.setMur(false);
                    c.setChemin(true);
                }
                // Murs sur les côtés
                else if (x == 0 || x == largeur - 1 || y == 0 || y == hauteur - 1) {
                    c.setMur(true);
                }
                // Murs aléatoires à l'intérieur
                else {
                    c.setMur(rand.nextDouble() < pourcentageMurs);
                }

                laby.getGrille()[x][y] = c;
            }
        }
        return laby;
    }
}