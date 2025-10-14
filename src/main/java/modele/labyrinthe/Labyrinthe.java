package modele.labyrinthe;
import java.util.*;

public class Labyrinthe {
    /*---Attributs :---*/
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

    /*---Méthodes :---*/
    /*Génération des murs du labyrinthe :*/
    public void genererMurs() {
        Random rand = new Random();
        double pourcentageMurs = 0.3; // par défaut, 30% de murs ; peut dépendre de difficulte

        // Initialisation des cases
        for (int x = 0; x < LARGEUR; x++) {
            for (int y = 0; y < HAUTEUR; y++) {
                grille[x][y] = new Case(x,y);
                // Entrée et sortie libres
                if ((x == coordEntree[0] && y == coordEntree[1]) ||
                        (x == coordSortie[0] && y == coordSortie[1])) {
                    grille[x][y].setEstMur(false);
                } else {
                    grille[x][y].setEstMur(rand.nextDouble() < pourcentageMurs);
                }
            }
        }
    }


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

    // pour ce qui est des murs et du marquage de chemin (joueur et réponse de sortie)
    // on le fait dans case ou ici dans labyrinthe ?

}
