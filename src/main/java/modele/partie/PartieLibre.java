package modele.partie;

import modele.labyrinthe.*;

public class PartieLibre extends Partie{
    // attribut difficulté ici ou dans la classe Labyrinthe direct ?

    /*---Constructeur :---*/
    public PartieLibre(Labyrinthe lab){
        super(lab);
    }

    /*---Méthodes :*/
    @Override
    public void demarrerPartie() {
        GenererLabyrinthe.generer(20,20,0.3);
    }

    @Override
    public void terminerPartie() {

    }
    public Labyrinthe getLabyrinthe() {
        return labyrinthe;
    }

}
