package modele.labyrinthe;

import java.util.*;


public class Parcours {
    private Labyrinthe lab;

    public Parcours(Labyrinthe lab){
        this.lab=lab;
    }

    public List<Case> genererChemin(){
        List<Case> chemin = new ArrayList<>();

        int x =lab.getCoordEntree()[0];
        int y = lab.getCoordEntree()[1];
        Case courant = this.lab.getCase(x,y);

        chemin.add(courant);

        courant= this.lab.getCase(x,y+1);
        chemin.add(courant);

        int largeur = lab.getLARGEUR();
        int hauteur = lab.getHAUTEUR();

        boolean sortieFixee = false;
        Random rand = new Random();

        while(!sortieFixee){
            List<Case> voisins = getVoisinsChemin(courant);

            List<Case> voisinsValides = new ArrayList<>();
            for(Case c : voisins){
                int cx = c.getCoordonnees()[0];
                if(!chemin.contains(c) && cx > 0 && cx <largeur-1){
                    voisinsValides.add(c);
                }
            }

            courant = voisinsValides.get(rand.nextInt(voisinsValides.size()));
            chemin.add(courant);

            if(courant.getCoordonnees()[1] == hauteur -1){
                lab.setCoordSortie(courant.getCoordonnees()[0], courant.getCoordonnees()[1]);
                sortieFixee=true;
            }
        }
        return chemin;
    }

    public List<Case> getVoisinsChemin(Case c){
        List<Case> voisins = new ArrayList<>();

        int x = c.getCoordonnees()[0];
        int y = c.getCoordonnees()[1];

        int largeur = this.lab.getLARGEUR();
        int hauteur = this.lab.getHAUTEUR();

        int[][] directions = {{1,0},{-1,0},{0,1},{0,-1}};

        for(int[] d : directions){
            int nx = d[0];
            int ny = d[1];

            if((nx >= 0 && nx < largeur) && (ny >= 0 && ny < hauteur)){
                voisins.add(lab.getCase(nx, ny));
            }
        }
        return voisins;
    }

}
