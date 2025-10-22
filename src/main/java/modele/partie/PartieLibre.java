package modele.partie;

import modele.joueur.Progression;
import modele.labyrinthe.*;

public class PartieLibre extends Partie{
    // attribut difficulté ici ou dans la classe Labyrinthe direct ?

    /*---Constructeur :---*/
    public PartieLibre(Labyrinthe lab){
        super(lab);
    }

    /*---Méthodes :*/
     @Override
    public void terminerPartie(Progression prog) {
        // regénérer une nouvelle partie ?
    }
    public Labyrinthe getLabyrinthe() {
        return labyrinthe;
    }

}
