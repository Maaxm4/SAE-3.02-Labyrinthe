package Controleur;

import modele.labyrinthe.Direction;
import modele.labyrinthe.Labyrinthe;
import modele.labyrinthe.Observateur;
import vue.LabyrintheLibreView;

public class LabyrintheController {
    private Labyrinthe laby;

    public LabyrintheController(Labyrinthe laby){
        this.laby = laby;
    }

    public void deplacerHaut() {
        laby.deplacerJoueur(Direction.HAUT);
    }

    public void deplacerBas() {
        laby.deplacerJoueur(Direction.BAS);
    }

    public void deplacerGauche() {
        laby.deplacerJoueur(Direction.GAUCHE);
    }

    public void deplacerDroite() {
        laby.deplacerJoueur(Direction.DROITE);
    }
}
