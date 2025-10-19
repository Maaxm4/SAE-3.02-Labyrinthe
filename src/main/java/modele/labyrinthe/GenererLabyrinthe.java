package modele.labyrinthe;

import java.util.Random;

public class GenererLabyrinthe {

    public static Labyrinthe generer(int largeur, int hauteur, double pourcentageMurs) {
        Labyrinthe laby = new Labyrinthe(largeur, hauteur, null);

        Random rand = new Random();

        // Entrée en (1,0), sortie en bas à droite
        laby.setCoordEntree(1, 0);
        laby.setCoordSortie(largeur - 2, hauteur - 2);

        // Création de la grille
        // Création de la grille
        for (int x = 0; x < largeur; x++) {
            for (int y = 0; y < hauteur; y++) {
                Case c = new Case(x, y);

                // Entrée et sortie
                if ((x == 1 && y == 0) || (x == largeur - 2 && y == hauteur - 1)) {
                    c.setMur(false);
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
