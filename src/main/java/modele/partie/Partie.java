package modele.partie;

import modele.joueur.Joueur;
import modele.joueur.Progression;
import modele.labyrinthe.Labyrinthe;

public abstract class Partie {
    /*---Attributs :---*/
    protected Labyrinthe labyrinthe;

    /*---Constructeur :---*/
    public Partie(Labyrinthe lab){
        this.labyrinthe=lab;
    }

    /*---Méthodes à implémenter :---*/
    public boolean terminerPartie(Labyrinthe laby){
        return laby.getCoordSortie() == laby.getCoordJoueur();
    }
}
