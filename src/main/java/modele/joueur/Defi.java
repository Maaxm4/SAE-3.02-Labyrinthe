package modele.joueur;

import modele.labyrinthe.Difficulte;
import modele.labyrinthe.Labyrinthe;

public class Defi {
    /*---Attributs :---*/
    private Labyrinthe labyrinthe;
    private boolean termine = false;

    /*---Constructeurs :---*/
    public Defi(Labyrinthe lab){
        this.labyrinthe=lab;
    }

    /*---Setters :---*/
    public void defiTermine(){this.termine=true;}

    /*---Getters :---*/
    public Labyrinthe getLabyrinthe(){return this.labyrinthe;}
}
