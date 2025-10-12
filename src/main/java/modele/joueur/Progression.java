package modele.joueur;

import java.util.ArrayList;
import java.util.List;

public class Progression {
    /*---Attributs :---*/
    private List<Etape> etapes;
    private int etapeActuelle;

    /*---Constructeurs :---*/
    public Progression(List<Etape> etapes, int etapeActuelle){
        this.etapes=etapes;
        this.etapeActuelle=etapeActuelle;
    }
    public Progression(){
        this(new ArrayList<>(), 0);
    }

    /*---Getters :---*/
    public Etape getEtapeActuelle(){return this.etapes.get(this.etapeActuelle);}
    public List<Etape> getEtapes(){return this.etapes;}

    /*---Méthodes :---*/
    public void avancerEtape(){
        this.etapeActuelle++;
    }
    public void addEtape(Etape e){
        this.etapes.add(e);
    }

}
