package modele.partie;

import modele.joueur.*;
import modele.labyrinthe.Difficulte;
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

    public boolean terminerPartie(Labyrinthe laby, Progression prog, Difficulte diff) {
        int[] sortie = laby.getCoordSortie();
        int[] joueur = laby.getCoordJoueur();

        if(sortie[0] == joueur[0] && sortie[1] == joueur[1]) {
            laby.bloquerMouvement();
            Defi defiActuel = prog.getEtapeActuelle().getDefi(diff);
            defiActuel.defiTermine();
            Sauvegarde.sauvegarderProfil(this.joueur, prog);
            if(prog.getEtapeActuelle().isEtapeTerminee()){
                prog.avancerEtape();
            }
            return true;
        }
        return false;
    }

    public Joueur getJoueur(){
        return joueur;
    }
    public Labyrinthe getLabyrinthe(){
        return labyrinthe;
    }
}
