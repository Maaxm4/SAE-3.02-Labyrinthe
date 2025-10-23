package modele.partie;

import modele.labyrinthe.Labyrinthe;

public class Partie {
    /*---Attributs :---*/
    protected Labyrinthe labyrinthe;

    /*---Constructeur :---*/
    public Partie(Labyrinthe lab){
        this.labyrinthe=lab;
    }

    /*---Méthodes à implémenter :---*/
    public boolean terminerPartie(Labyrinthe laby){
        int[] sortie = laby.getCoordSortie();
        int[] joueur = laby.getCoordJoueur();
        if(sortie[0] == joueur[0] && sortie[1] == joueur[1]) {
            laby.bloquerMouvement();
            return true;
        }
        return false;
    }
}
