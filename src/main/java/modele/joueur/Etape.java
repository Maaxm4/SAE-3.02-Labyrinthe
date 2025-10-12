package modele.joueur;

public class Etape {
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


    /*---Méthodes :---*/
    // ...

}
