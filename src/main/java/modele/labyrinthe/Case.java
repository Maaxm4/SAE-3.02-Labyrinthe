package modele.labyrinthe;

public class Case {
    /*---Attributs :---*/
    private int x;
    private int y;

    private Case predecesseur; //utilisé pour le parcours en largeur uniquement
    private boolean estMur;
    private boolean estChemin;

    private boolean estVisitee; //utilisé pour le parcours en largeur uniquement

    //Question des marquages et murs (cf. classe Labyritnhe)

    /*---Constructeur :---*/
    public Case(int x, int y){
        this.x=x;
        this.y=y;
        this.predecesseur=null;
        this.estMur=false;
        this.estChemin=false;
        this.estVisitee=false;
    }

    /*---Getters :---*/
    public int[] getCoordonnees(){
        return new int[]{this.x, this.y};
    }
    public Case getPredecesseur(){return this.predecesseur;}

    public boolean estMur() {
        return estMur;
    }
    public boolean estChemin(){return estChemin;}
    public boolean estVisitee(){return estVisitee;}

    /*Méthodes */
    public void setMur(boolean estMur) {this.estMur = estMur;}
    public void setChemin(boolean estChemin){this.estChemin = estChemin;}
    public void setEstVisitee(boolean estPlusCourtChemin){this.estVisitee=estPlusCourtChemin;}
    public void setPredecesseur(Case predecesseur){this.predecesseur=predecesseur;}

    @Override
    public boolean equals(Object obj) {
        if(this==obj) return true;
        if(obj==null) return false;
        if(this.getClass()!=obj.getClass())return false;
        Case other = (Case) obj;
        return this.x== other.x && this.y== other.y;
    }

    @Override
    public String toString() {
        return x +","+ y;
    }
}
