package modele.labyrinthe;

public class Case {
    /*---Attributs :---*/
    private int x;
    private int y;

    private boolean estMur;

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

    public void setEstMur(boolean estMur) {
        this.estMur = estMur;
    }

    public boolean estMur() {
        return estMur;
    }

    /*--- Méthodes :---*/
    // Les autres méthodes dépendront de comment on voit les choses pour murs et marquages
}
