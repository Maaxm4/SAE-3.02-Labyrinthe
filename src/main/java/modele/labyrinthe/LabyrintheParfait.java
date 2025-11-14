package modele.labyrinthe;

import java.util.Random;

public class LabyrintheParfait {
    private final int LARGEUR, HAUTEUR;
    private boolean[][] mursVerticaux, murHorizontaux;

    private int[] coordEntree;
    private int[] coordSortie;
    private int[] coordJoueur;

    /* Constructeur */
    public LabyrintheParfait(int largeur, int hauteur){
        this.HAUTEUR=hauteur;
        this.LARGEUR=largeur;

        this.mursVerticaux = new boolean[this.LARGEUR-1][this.HAUTEUR];
        this.murHorizontaux= new boolean[this.HAUTEUR-1][this.LARGEUR];

        for(int i = 0; i<this.LARGEUR-1;i++){
            for(int j = 0; j<this.HAUTEUR;j++){
                this.mursVerticaux[i][j]=true;
            }
        }

        for(int i = 0; i<this.HAUTEUR-1; i++){
            for(int j = 0; j<this.LARGEUR;j++){
                this.murHorizontaux[i][j]=true;
            }
        }

        Random rand = new Random();
        this.coordEntree = new int[]{rand.nextInt(this.LARGEUR-2)+1, 0};
        this.coordSortie = new int[]{rand.nextInt(this.LARGEUR-2)+1, this.HAUTEUR-1};
    }

    /*Getters et Setters */

    public int[] getCoordEntree() {
        return coordEntree;
    }

    public int[] getCoordSortie() {
        return coordSortie;
    }

    public void setCoordSortie(int[] coordSortie) {
        this.coordSortie = coordSortie;
    }

    public int[] getCoordJoueur() {
        return coordJoueur;
    }

    public void setCoordJoueur(int[] coordJoueur) {
        this.coordJoueur = coordJoueur;
    }

    public int getHAUTEUR() {
        return this.HAUTEUR;
    }

    public int getLARGEUR() {
        return this.LARGEUR;
    }

    /*Méthodes :*/

    public void enleverMur(int x1, int y1, int x2, int y2){ //coordonnées des deux cellules
        if(y1==y2){
            int minX = Math.min(x1, x2);
            mursVerticaux[minX][y1] = false;
        }
        if(x1==x2){
            int minY = Math.min(y1, y2);
            murHorizontaux[minY][x1] = false;
        }
    }

    public void afficher() {
        for (int x = 0; x < LARGEUR; x++) System.out.print("+---");
        System.out.println("+");

        for (int y = 0; y < HAUTEUR; y++) {
            for (int x = 0; x < LARGEUR; x++) {
                // Mur vertical à gauche
                if (x == 0) System.out.print("|");
                else if (mursVerticaux[x - 1][y]) System.out.print("|");
                else System.out.print(" ");

                // Contenu de la cellule
                if (coordEntree[0] == x && coordEntree[1] == y) System.out.print(" E ");
                else if (coordSortie[0] == x && coordSortie[1] == y) System.out.print(" S ");
                else System.out.print("   ");
            }
            System.out.println("|"); // mur droit de la dernière cellule

            // Ligne des murs horizontaux
            for (int x = 0; x < LARGEUR; x++) {
                System.out.print("+");
                if (y < HAUTEUR - 1 && murHorizontaux[y][x]) System.out.print("---");
                else System.out.print("   ");
            }
            System.out.println("+");
        }
    }

//    public void afficher(){
//        for (int x = 0; x < LARGEUR; x++) System.out.print("+---");
//        System.out.println("+");
//
//        for (int y = 0; y < HAUTEUR; y++) {
//
//            // Ligne des cellules
//            for (int x = 0; x < LARGEUR; x++) {
//                System.out.print("|");
//
//
//                if (coordEntree[0] == x && coordEntree[1] == y){
//                    System.out.print(" E ");
//                }else if (coordSortie[0] == x && coordSortie[1] == y) {
//                    System.out.print(" S ");
//                }else {
//                    System.out.print("   ");
//                }
//            }
//            System.out.println("|");
//
//            // Ligne des murs horizontaux
//            for (int x = 0; x < LARGEUR; x++) {
//                System.out.print("+");
//                if (y < HAUTEUR - 1 && murHorizontaux[y][x]) System.out.print("---");
//                else System.out.print("   ");
//            }
//            System.out.println("+");
//        }
//    }

}
