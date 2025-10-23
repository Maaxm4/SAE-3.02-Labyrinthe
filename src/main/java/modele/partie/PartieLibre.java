package modele.partie;
import modele.labyrinthe.*;

public class PartieLibre extends Partie{
    /*---Constructeur :---*/
    public PartieLibre(Labyrinthe lab){
        super(lab);
    }

    /*---Méthodes :*/
    public Labyrinthe getLabyrinthe() {
        return labyrinthe;
    }

}
