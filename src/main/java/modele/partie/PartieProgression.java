package modele.partie;

import modele.joueur.Joueur;
import modele.joueur.Progression;
import modele.joueur.Sauvegarde;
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
    public void terminerPartie(Progression prog) {
        Sauvegarde.sauvegarderProfil(this.joueur,prog);
    }

    public Joueur getJoueur(){
        return joueur;
    }
    public Labyrinthe getLabyrinthe(){
        return labyrinthe;
    }
}
