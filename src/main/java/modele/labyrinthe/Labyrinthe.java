package modele.labyrinthe;
import java.util.*;

public class Labyrinthe extends Observable {
    /*---Attributs :---*/
    private final int LARGEUR;
    private final int HAUTEUR;
    private Case[][] grille;
    private int[] coordEntree; //final ?
    private int[] coordSortie= new int[2]; // final ?
    private int[] coordJoueur = new int[2];

    /*---Constructeur :---*/
    public Labyrinthe(int l, int h, Difficulte d){
        this.LARGEUR=l;
        this.HAUTEUR=h;
        this.grille= new Case[LARGEUR][HAUTEUR];
        for (int x = 0; x < LARGEUR; x++) {
            for (int y = 0; y < HAUTEUR; y++) {
                grille[x][y] = new Case(x, y); // création de l'objet Case
            }
        }
        Random rand = new Random();
        int colEntree = rand.nextInt(LARGEUR-2)+2;
        this.coordEntree = new int[]{colEntree, 0};
    }

    public void setCoordEntree(int x, int y){
        coordEntree[0] = x;
        coordEntree[1] = y;
        if (grille[x][y] != null) {
            grille[x][y].setMur(false);
        }
    }

    public void setCoordSortie(int x, int y){
        coordSortie[0] = x;
        coordSortie[1] = y;
        if (grille[x][y] != null) {
            grille[x][y].setMur(false);
        }
    }
    public void setCoordJoueur(int x, int y){
        this.coordJoueur[0]=x;
        this.coordJoueur[1]=y;
    }


    /*---Getters :---*/
    public int[] getCoordEntree(){return this.coordEntree;}
    public int[] getCoordSortie(){return this.coordSortie;}
    public Case getCase(int x, int y) {return grille[x][y];}
    public Case[][] getGrille() {
        return grille;
    }
    public int getLARGEUR(){ return this.LARGEUR;}
    public int getHAUTEUR(){return this.HAUTEUR;}
    public int[] getCoordJoueur(){return this.coordJoueur;}

    /*---Méthodes :---*/

   /*Changement de position du joueur dans le labyrinthe*/
   public void deplacerJoueur(Direction d){

       int[] posJoueur = getCoordJoueur();
       switch(d){
           case HAUT:
               setCoordJoueur(posJoueur[0], posJoueur[1] - 1 );
               break;
           case BAS:
               setCoordJoueur(posJoueur[0], posJoueur[1] + 1);
               break;
           case DROITE:
               setCoordJoueur(posJoueur[0] + 1 , posJoueur[1]);
               break;
           case GAUCHE:
               setCoordJoueur(posJoueur[0] - 1 , posJoueur[1]);
       }

       notifierObservateurs();

   }




    /*---Affichage :---*/
    public void afficherGrille(){}

    // pour ce qui est des murs et du marquage de chemin (joueur et réponse de sortie)
    // on le fait dans case ou ici dans labyrinthe ?

}
