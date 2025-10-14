package modele.partie;

import modele.labyrinthe.Labyrinthe;

public class PartieLibre extends Partie{
    // attribut difficulté ici ou dans la classe Labyrinthe direct ?

    /*---Constructeur :---*/
    public PartieLibre(Labyrinthe lab){
        super(lab);
    }

    /*---Méthodes :*/
    @Override
    public void demarrerPartie() {
        this.labyrinthe.genererMurs();

    }

    @Override
    public void terminerPartie() {

    }
}
