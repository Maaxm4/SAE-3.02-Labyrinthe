package modele.partie;

import modele.joueur.Joueur;
import modele.labyrinthe.Labyrinthe;

public class PartieProgression extends Partie{
    /*---Attribut :---*/
    private Joueur joueur;

    /*---Constructeur :---*/
    public PartieProgression(Labyrinthe lab, Joueur joueur){
        super(lab);
        this.joueur=joueur;
    }

    /*---Méthodes :---*/
    @Override
    public void demarrerPartie() {
        // jsp encore quoi mettre
    }

    @Override
    public void terminerPartie() {
        // idem
    }

    public void sauvegarderProgression(){}

    public Joueur getJoueur(){
        return joueur;
    }
    public Labyrinthe getLabyrinthe(){
        return labyrinthe;
    }
}
