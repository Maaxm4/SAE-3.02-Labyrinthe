package modele.joueur;

import java.io.Serializable;

public class Etape implements Serializable {
    /*---Attributs :---*/
    //String nom d'étape ?
    private Defi[] defis;

    /*---Constructeurs :---*/
    public Etape(Defi[] defis){
        this.defis= defis;
    }
    public Etape(){
        this.defis=new Defi[3];
    }

    /*---Getters :---*/
    // ...
    public Defi[] getDefis(){
        return defis;
    }


    /*---Méthodes :---*/
    // ...

}
