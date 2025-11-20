package modele.labyrinthe;

import java.util.*;


public class Parcours {
    private Labyrinthe lab;

    public Parcours(Labyrinthe lab){
        this.lab=lab;
    }

    /* Méthode permettant de garantir un labyrinthe avec une solution */
    public List<Case> genererChemin(){
        List<Case> chemin = new ArrayList<>();
        Set<Case> cheminRapide = new HashSet<>(); // pour contains + rapide

        int x = this.lab.getCoordEntree()[0];  //colonne de la grille
        int y = this.lab.getCoordEntree()[1]; // ligne
        Case courant = this.lab.getCase(x,y);

        chemin.add(courant);
        cheminRapide.add(courant);

        // Ajouter la case juste en dessous
        courant = this.lab.getCase(x, y + 1);
        chemin.add(courant);
        cheminRapide.add(courant);

        int largeur = this.lab.getLARGEUR();
        int hauteur = this.lab.getHAUTEUR();
        boolean sortieFixee = false;
        Random rand = new Random();

        while (!sortieFixee) {
            // Récupère les voisins valides non encore dans le chemin
            List<Case> voisins = getVoisinsChemin(courant, cheminRapide);
            List<Case> voisinsValides = new ArrayList<>();

            for (Case c : voisins) {
                int cx = c.getCoordonnees()[0];
                if (!cheminRapide.contains(c) && cx > 0 && cx < largeur - 1) {
                    voisinsValides.add(c);
                }
            }

            if (voisinsValides.isEmpty()) break; // pas de voisin valide, arrêt

            // Choisir un voisin aléatoire
            courant = voisinsValides.get(rand.nextInt(voisinsValides.size()));
            chemin.add(courant);
            cheminRapide.add(courant);

            // Si on atteint le bas - 1 (donc -2) --> fixer la sortie
            if (courant.getCoordonnees()[1] == hauteur - 2) {
                this.lab.setCoordSortie(courant.getCoordonnees()[0], hauteur - 1);
                sortieFixee = true;
            }

            if (!sortieFixee) {
                Case fin = chemin.get(chemin.size() - 1);
                int[] coordFin = fin.getCoordonnees();
                int sortieX = coordFin[0];
                int sortieY = Math.min(coordFin[1] + 1, hauteur - 1);
                this.lab.setCoordSortie(sortieX, sortieY);
            }
        }

        return chemin;
    }

    /* Méthodes pour créer la garantie de parcours, recherchant les voisins déjà dans le chemin */
    public List<Case> getVoisinsChemin(Case c, Set<Case> cheminRapide){
        List<Case> voisins = new ArrayList<>();

        int x = c.getCoordonnees()[0];
        int y = c.getCoordonnees()[1];
        int largeur = this.lab.getLARGEUR();
        int hauteur = this.lab.getHAUTEUR();

        int[][] directions = {{1,0},{0,1},{0,-1}}; // droite, bas, haut

        for(int[] d : directions){
            int nx = x + d[1];
            int ny = y + d[0];

            if(nx >= 0 && nx < largeur && ny >= 0 && ny < hauteur){
                Case voisin = this.lab.getCase(nx, ny);

                if(!cheminRapide.contains(voisin) && voisinValideChemin(voisin, cheminRapide)){
                    voisins.add(voisin);
                }
            }
        }

        return voisins;
    }

    public boolean voisinValideChemin(Case c, Set<Case> cheminRapide){
        int x = c.getCoordonnees()[0];
        int y = c.getCoordonnees()[1];

        for(int i=-1; i<=0; i++){
            for(int j=-1; j<=0;j++){
                int cx = x + i;
                int cy = y + j;

                if(cx >=0 && cy>=0 && cx+1< this.lab.getLARGEUR() && cy +1 < lab.getHAUTEUR()){
                    int cpt=0;
                    if(cheminRapide.contains(this.lab.getCase(cx,cy))) cpt++;
                    if(cheminRapide.contains(this.lab.getCase(cx,cy+1))) cpt++;
                    if(cheminRapide.contains(this.lab.getCase(cx+1,cy))) cpt++;
                    if(cheminRapide.contains(this.lab.getCase(cx+1,cy+1))) cpt++;

                    if(cpt>2) return false;
                }
            }
        }
        return true;
    }


    /* PARCOURS EN LARGEUR (pour trouver le plus court chemin */
    public List<Case> plusCourtChemin(){
        Queue<Case> file = new LinkedList<>();

        int[] coordEntree = this.lab.getCoordEntree();
        int[] coordSortie = this.lab.getCoordSortie();

        Case depart = this.lab.getCase(coordEntree[0],coordEntree[1]);
        Case sortie = this.lab.getCase(coordSortie[0],coordSortie[1]);
        sortie.setMur(false);

        depart.setEstVisitee(true);
        file.add(depart);

        boolean trouve = false;
        while(!trouve && !file.isEmpty()){
            Case courante = file.peek();
            if(courante.equals(sortie)){
                trouve=true;
            }else{
                List<Case> voisins = getVoisinsParcours(courante);
                for(Case c : voisins){
                    if(!c.estMur() && !c.estVisitee()){
                        c.setEstVisitee(true);
                        c.setPredecesseur(courante);
                        file.offer(c);
                    }
                }

                file.poll();
                //System.out.println("File :"+file);
            }
        }

        List<Case> parcours = new ArrayList<>();

        Case courante = sortie;

        while(courante !=null){
            parcours.add(courante);
            courante = courante.getPredecesseur();
        }

        return parcours;
    }

    public List<Case> getVoisinsParcours(Case c){
        List<Case> voisins = new ArrayList<>();

        int x = c.getCoordonnees()[0];
        int y = c.getCoordonnees()[1];
        int largeur = this.lab.getLARGEUR();
        int hauteur = this.lab.getHAUTEUR();

        int[][] directions = {{1,0},{0,1},{0,-1},{-1,0}}; //Toutes les cases autour de c

        for(int[] d : directions) {
            int nx = x + d[1];
            int ny = y + d[0];

            if ((nx >= 0 && nx < largeur) && (ny >= 0 && ny < hauteur)) {
                Case voisine = this.lab.getCase(nx,ny);
                if(!voisine.estMur())
                    voisins.add(voisine);
            }
        }
        //System.out.println("Voisins :"+voisins);
        return voisins;
    }


}
