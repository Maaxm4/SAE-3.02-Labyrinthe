package modele.labyrinthe;

import java.util.Random;

public class LabyrintheParfait {
    private final int LARGEUR, HAUTEUR;
    private boolean[][] mursVerticaux, murHorizontaux;

    private int[] coordEntree;
    private int[] coordSortie;
    private int[] coordJoueur;


    public LabyrintheParfait(int largeur, int hauteur){
        this.HAUTEUR=hauteur;
        this.LARGEUR=largeur;

        this.mursVerticaux = new boolean[this.LARGEUR-1][this.HAUTEUR];
        this.murHorizontaux= new boolean[this.HAUTEUR-1][this.LARGEUR];

        for(int i = 0; i<this.LARGEUR-1;i++){
            for(int j = 0; j<this.HAUTEUR-1;j++){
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

    public void enleverMurEntre(int x){

    }

}
