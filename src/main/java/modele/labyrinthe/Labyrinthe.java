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
    private boolean mouvementBloque = false;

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
       int nx = posJoueur[0];
       int ny= posJoueur[1];
       int[] entree = this.getCoordEntree();
       int[] sortie = this.getCoordSortie();



       switch(d){
           case HAUT:
               ny--;
               break;
           case BAS:
               ny++;
               break;
           case DROITE:
               nx++;
               break;
           case GAUCHE:
               nx--;
       }

       if (nx < 0 || ny < 0 || nx >= getLARGEUR() || ny >= getHAUTEUR()) {
           return;
       }

       if (mouvementBloque) return;

       Case nouvelleCase = getCase(nx, ny);
       int[] nouvelleCaseCoord = nouvelleCase.getCoordonnees();
       boolean estEntree = (nouvelleCaseCoord[0] == entree[0] && nouvelleCaseCoord[1] == entree[1]);
       boolean estSortie = (nouvelleCaseCoord[0] == sortie[0] && nouvelleCaseCoord[1] == sortie[1]);


       if(!nouvelleCase.estMur() && !estEntree || estSortie){
           setCoordJoueur(nx, ny);
           notifierObservateurs();
       }
   }

    public void bloquerMouvement() {
        this.mouvementBloque = true;
    }

    public void debloquerMouvement() {
        this.mouvementBloque = false;
    }
}
