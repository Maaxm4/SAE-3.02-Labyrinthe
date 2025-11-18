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


    // Basé sur le TP :
    public static LabyrintheParfait genererParfait(int largeur, int hauteur, double distance ){
        LabyrintheParfait laby = new LabyrintheParfait(largeur, hauteur, distance);
        
        boolean[][] visite = new boolean[largeur][hauteur];
        Stack<int[]> pile = new Stack<>();

        Random rand = new Random();
        int [] coordEntree = laby.getCoordEntree();
        laby.setCoordJoueur(coordEntree[0],coordEntree[1]);
        visite[coordEntree[0]][coordEntree[1]] = true; //cellule de départ visitée

        pile.push(coordEntree); // ajout de la cellule de départ dans la pile

        while(!pile.isEmpty()){
            int[] courant = pile.peek();
            int x = courant[0];
            int y = courant[1];

            List<int[]> voisins = new ArrayList<>();
            //on regarde voisin du haut
            if (y > 0 && !visite[x][y-1]) voisins.add(new int[]{x, y-1});
            //celui du bas
            if (y < hauteur-1 && !visite[x][y+1]) voisins.add(new int[]{x, y+1});
            //gauche
            if (x > 0 && !visite[x-1][y]) voisins.add(new int[]{x-1, y});
            //droite
            if (x < largeur-1 && !visite[x+1][y]) voisins.add(new int[]{x+1, y});

            if(!voisins.isEmpty()){
                int[] voisinAlea = voisins.get(rand.nextInt(voisins.size())); //un voisin aléatoire parmi les voisins
                int vx = voisinAlea[0]; // coordonnée x
                int vy = voisinAlea[1]; // et y du voisin choisi

                laby.enleverMur(x, y, vx, vy); //on enlève le mur entre les deux voisins

                visite[vx][vy] = true; //on indique que le voisin choisi a été déjà visité
                pile.push(voisinAlea); // on l'ajoute à la pile
            }else{
                pile.pop();
            }
        }
        laby.construireGrilleDepuisMurs();
        return laby;
    }

    public static void main(String[] args) {
        LabyrintheParfait lab = GenererLabyrinthe.genererParfait(15, 20,10);
        lab.afficher();
    }
}