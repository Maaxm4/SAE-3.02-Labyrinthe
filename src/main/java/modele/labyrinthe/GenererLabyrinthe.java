package modele.labyrinthe;

import java.util.*;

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
    public static Labyrinthe genererAlea(int largeur, int hauteur, double pourcentageMurs) {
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

    public static Labyrinthe genererParfait(int largeur, int hauteur, double pourcentageMurs){
        Labyrinthe laby = new Labyrinthe(largeur, hauteur, null);

        //Tout en murs :
        for(int x = 0; x<largeur;x++){
            for(int y = 0; y<hauteur;y++){
                laby.getCase(x,y).setMur(true);
            }
        }

        //On démure l'entrée
        int[] cooEntree = laby.getCoordEntree();
        int entreeX = cooEntree[0];
        int entreeY = cooEntree[1];
        Case entree = laby.getCase(entreeX, entreeY);
        entree.setMur(false);

        //Algo vu en tp (adapté)
        Set<Case> visite = new HashSet<>();
        Stack<Case> pile = new Stack<>();
        Random rand = new Random();

        visite.add(entree);
        pile.push(entree);

        while(!pile.isEmpty()) {
            Case courant = pile.peek();
            List<Case> voisinsNonVisites = new ArrayList<>();
            int[][] direction = new int[][]{{1, 0}, {0, 1}, {-1, 0}, {0, -1}};

            for (int[] d : direction) {
                int nx = courant.getCoordonnees()[0] + d[0];
                int ny = courant.getCoordonnees()[1] + d[1];
                if (nx > 0 && nx < largeur - 1 && ny > 0 && ny < hauteur - 1) {
                    Case voisin = laby.getCase(nx, ny);
                    if (!visite.contains(voisin)) {
                        voisinsNonVisites.add(voisin);
                    }
                }
            }

            if (!voisinsNonVisites.isEmpty()) {
                Case voisin = voisinsNonVisites.get(rand.nextInt(voisinsNonVisites.size()));
                int mx = (courant.getCoordonnees()[0] + voisin.getCoordonnees()[0])/2;
                int my = (courant.getCoordonnees()[1] + voisin.getCoordonnees()[1])/2;

                if (rand.nextDouble() < pourcentageMurs) {
                    laby.getCase(mx, my).setMur(false);
                    voisin.setMur(false);
                }
                visite.add(voisin);
                pile.push(voisin);
            } else {
                pile.pop();
            }
        }

        List<Case> bordures = new ArrayList<>(); // pour récup murs aux extremités
        for (int y = 1; y < hauteur; y++) {
            if (y != laby.getCoordEntree()[1]) { //pr pas prendre l'entrée
                bordures.add(laby.getCase(0, y)); // bord gauche
                bordures.add(laby.getCase(largeur - 1, y)); // bord droit
            }
        }
        for (int x = 1; x < largeur-1; x++) {
            bordures.add(laby.getCase(x, hauteur - 1)); // en bas
        }

        Case sortie=bordures.get(rand.nextInt(bordures.size()));
        sortie.setMur(false);

        int[] cooSortie = sortie.getCoordonnees();
        laby.setCoordSortie(cooSortie[0], cooSortie[1]);

        return laby;
    }
}