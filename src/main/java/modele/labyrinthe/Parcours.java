package modele.labyrinthe;

import java.util.*;


public class Parcours {
    private Labyrinthe lab;

    public Parcours(Labyrinthe lab){
        this.lab=lab;
    }

    public List<Case> genererChemin(){
        List<Case> chemin = new ArrayList<>();

        int x =lab.getCoordEntree()[0];  //colonne de la grille
        int y = lab.getCoordEntree()[1]; // ligne
        Case courant = this.lab.getCase(x,y);

        chemin.add(courant);

        courant= this.lab.getCase(x,y+1);
        chemin.add(courant);

        int largeur = lab.getLARGEUR();
        int hauteur = lab.getHAUTEUR();
        boolean sortieFixee = false;
        Random rand = new Random();

        while(!sortieFixee){
            List<Case> voisins = getVoisinsChemin(courant,chemin);
            List<Case> voisinsValides = new ArrayList<>();

            for(Case c : voisins){
                int cx = c.getCoordonnees()[0];
                int cy = c.getCoordonnees()[1];
                if(!chemin.contains(c) && cx > 0 && cx <largeur-1){
                    voisinsValides.add(c);
                }
            }

            if (voisinsValides.isEmpty()) { // Si aucun voisin valide, on arrête la génération pour éviter l'erreur
                break;
            }

            courant = voisinsValides.get(rand.nextInt(voisinsValides.size()));
            chemin.add(courant);

            if(courant.getCoordonnees()[1] == hauteur -2){
//                lab.setCoordSortie(courant.getCoordonnees()[0], courant.getCoordonnees()[1]);
                lab.setCoordSortie(courant.getCoordonnees()[0], hauteur-1);
                sortieFixee=true;
            }

            if(!sortieFixee){
                Case fin = chemin.get(chemin.size()-1);
                int[] coordFin = fin.getCoordonnees();
//                lab.setCoordSortie(coordFin[0],coordFin[1]);
                int sortieX=coordFin[0];
                int sortieY=Math.min(coordFin[1]+1, hauteur-1);
                lab.setCoordSortie(sortieX,sortieY);
            }
        }

        return chemin;
    }

    public List<Case> getVoisinsChemin(Case c, List<Case> chemin){
        List<Case> voisins = new ArrayList<>();

        int x = c.getCoordonnees()[0];
        int y = c.getCoordonnees()[1];
        int largeur = this.lab.getLARGEUR();
        int hauteur = this.lab.getHAUTEUR();

        int[][] directions = {{1,0},{0,1},{0,-1}}; //droite, gauche et bas

        for(int[] d : directions) {
            int nx = x + d[1];
            int ny = y + d[0];

            if ((nx >= 0 && nx < largeur) && (ny >= 0 && ny < hauteur)) {
                Case voisin = lab.getCase(nx, ny);

                if (!chemin.contains(voisin) && voisinValideChemin(voisin, chemin)) {
                    voisins.add(lab.getCase(nx, ny));
                }
            }
        }
        return voisins;
    }

    public boolean voisinValideChemin(Case c, List<Case> chemin){
        int x = c.getCoordonnees()[0];
        int y = c.getCoordonnees()[1];

//        if(x>= lab.getLARGEUR()-1 || y>=lab.getHAUTEUR()-1) return false;

        for(int i=-1; i<=0; i++){
            for(int j=-1; j<=0;j++){
                int cx = x + i;
                int cy = y + j;

                if(cx >=0 && cy>=0 && cx+1< lab.getLARGEUR() && cy +1 < lab.getHAUTEUR()){
                    int cpt=0;
                    if(chemin.contains(lab.getCase(cx,cy))) cpt++;
                    if(chemin.contains(lab.getCase(cx,cy+1))) cpt++;
                    if(chemin.contains(lab.getCase(cx+1,cy))) cpt++;
                    if(chemin.contains(lab.getCase(cx+1,cy+1))) cpt++;

                    if(cpt>2) return false;
                }
            }
        }
        return true;
    }

}
