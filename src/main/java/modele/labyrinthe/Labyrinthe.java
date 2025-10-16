package modele.labyrinthe;
import java.util.*;

public class Labyrinthe {
    /*---Attributs :---*/
    private int[] sortie;
    private final int LARGEUR;
    private final int HAUTEUR;
    private Case[][] grille;
    private int[] coordEntree= new int[2]; //final ?
    private int[] coordSortie= new int[2]; // final ?
    private int[] coordJoueur = new int[2];
    private Difficulte difficulte;

    /*---Constructeur :---*/
    public Labyrinthe(int l, int h, Difficulte d){
        this.LARGEUR=l;
        this.HAUTEUR=h;
        this.difficulte=d;
        this.grille= new Case[LARGEUR][HAUTEUR];
        //voir pour ajouter coordonnées entrée et sortie au labyrinthe
    }

    /*---Setters :---*/
    public void setCoordJoueur(int x, int y){
        this.coordJoueur[0]=x;
        this.coordJoueur[1]=y;
    }
    public void setCoordEntree(int x, int y){}
    public void setCoordSortie(int x, int y){}

    /*---Getters :---*/
    public int[] getCoordEntree(){return this.coordEntree;}
    public int[] getCoordSortie(){return this.coordSortie;}
    public int[] getCoordJoueur(){return this.coordJoueur;}
    public Case getCase(int x, int y) {return grille[x][y];}


    /*---Méthodes :---*/

    /*Changement de position du joueur dans le labyrinthe*/
    public void deplacerJoueur(Direction d){

        int[] posJoueur = getCoordJoueur();
        switch(d){
            case HAUT:
                setCoordJoueur(posJoueur[0], posJoueur[1] + 1);
                break;
            case BAS: 
                setCoordJoueur(posJoueur[0], posJoueur[1] - 1);
                break;
            case DROITE:
                setCoordJoueur(posJoueur[0] + 1 , posJoueur[1]);
                break;
            case GAUCHE: 
                setCoordJoueur(posJoueur[0] - 1 , posJoueur[1]);
        }

    }

    /*Pile de case représentant le chemin vers la sortie*/
    public Stack<Case> cheminSortie(){
        //est ce qu'on se base sur le TP de quali dév ?
        return null;
    }

    /*---Affichage :---*/
    public void afficherGrille(){}

    public Case[][] getGrille() {
        return grille;
    }

    boolean estSortie(int[] s) {
        if (s == null || sortie == null || s.length < 2 || sortie.length < 2) return false;
        return s[0] == this.sortie[0] && s[1] == this.sortie[1];
    }
    // pour ce qui est des murs et du marquage de chemin (joueur et réponse de sortie)
    // on le fait dans case ou ici dans labyrinthe ?

}
