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

    public boolean estMur() {
        return estMur;
    }
    public boolean estChemin(){return estChemin;}

    /*Méthodes */
    public void setMur(boolean estMur) {this.estMur = estMur;}
    public void setChemin(boolean estChemin){this.estChemin = estChemin;}

    @Override
    public boolean equals(Object obj) {
        if(this==obj) return true;
        if(obj==null) return false;
        if(this.getClass()!=obj.getClass())return false;
        Case other = (Case) obj;
        return this.x== other.x && this.y== other.y;
    }
}
