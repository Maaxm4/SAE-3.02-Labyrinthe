package modele.labyrinthe;
import java.util.*;

public class Labyrinthe {
    /*---Attributs :---*/
    private final int LARGEUR;
    private final int HAUTEUR;
    private Case[][] grille;
    private int[] coordEntree= new int[2]; //final ?
    private int[] coordSortie= new int[2]; // final ?

    /*---Constructeur :---*/
    public Labyrinthe(int l, int h, Difficulte d){
        this.LARGEUR=l;
        this.HAUTEUR=h;
        this.grille= new Case[LARGEUR][HAUTEUR];
    }

    public void setCoordEntree(int x, int y){}
    public void setCoordSortie(int x, int y){}

    /*---Getters :---*/
    public int[] getCoordEntree(){return this.coordEntree;}
    public int[] getCoordSortie(){return this.coordSortie;}
    public Case getCase(int x, int y) {return grille[x][y];}
    public Case[][] getGrille() {
        return grille;
    }
    public int getLARGEUR(){ return this.LARGEUR;}
    public int getHAUTEUR(){return this.HAUTEUR;}

    /*---Méthodes :---*/

//    /*Changement de position du joueur dans le labyrinthe*/
//    public void deplacerJoueur(Direction d){
//
//        int[] posJoueur = getCoordJoueur();
//        switch(d){
//            case HAUT:
//                setCoordJoueur(posJoueur[0], posJoueur[1] + 1);
//                break;
//            case BAS:
//                setCoordJoueur(posJoueur[0], posJoueur[1] - 1);
//                break;
//            case DROITE:
//                setCoordJoueur(posJoueur[0] + 1 , posJoueur[1]);
//                break;
//            case GAUCHE:
//                setCoordJoueur(posJoueur[0] - 1 , posJoueur[1]);
//        }
//
//    }


    /*---Affichage :---*/
    public void afficherGrille(){}

    // pour ce qui est des murs et du marquage de chemin (joueur et réponse de sortie)
    // on le fait dans case ou ici dans labyrinthe ?

}
