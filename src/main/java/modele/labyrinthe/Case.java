package modele.labyrinthe;

public class Case {
    /*---Attributs :---*/
    private int x;
    private int y;

    private boolean estMur;
    private boolean estChemin;

    //Question des marquages et murs (cf. classe Labyritnhe)

    /*---Constructeur :---*/
    public Case(int x, int y){
        this.x=x;
        this.y=y;
    }

    /*---Getters :---*/
    public int[] getCoordonnees(){
        return new int[]{this.x, this.y};
    }

    public void setMur(boolean estMur) {
        this.estMur = estMur;
    }
    public void setChemin(boolean estChemin){this.estChemin = estChemin;}

    public boolean estMur() {
        return estMur;
    }
    public boolean estChemin(){return estChemin;}

    /*--- Méthodes :---*/
    // Les autres méthodes dépendront de comment on voit les choses pour murs et marquages
}
