package modele.labyrinthe;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Random;
import java.util.Set;

public class CheminMinimum {

    private static List<Case> getVoisinsInternesValides(Case c, Labyrinthe laby, Set<Case> chemin) {
        List<Case> voisins = new ArrayList<>();
        int x = c.getCoordonnees()[0];
        int y = c.getCoordonnees()[1];
        int[][] dirs = {{0,1},{1,0},{0,-1},{-1,0}};

        for (int[] d : dirs) {
            int nx = x + d[0];
            int ny = y + d[1];
            if (nx > 0 && nx < laby.getlargueur() - 1 && ny > 0 && ny < laby.getHAUTEUR() - 1) {
                Case voisin = laby.getCase(nx, ny);
                if (!chemin.contains(voisin) && !voisin.estMur()) {
                    voisins.add(voisin);
                }
            }
        }
        return voisins;
    }

    private static void connecterAuBord(Case depart, Case arrivee, Labyrinthe laby, Set<Case> chemin) {
        // Si déjà adjacent
        if (sontAdjacents(depart, arrivee)) {
            chemin.add(arrivee);
            return;
        }

        // Sinon, creuser un chemin simple (BFS court)
        Queue<Case> file = new LinkedList<>();
        Map<Case, Case> parent = new HashMap<>();
        file.add(depart);
        parent.put(depart, null);

        Case courant = null;
        while (!file.isEmpty()) {
            courant = file.poll();
            if (courant.equals(arrivee)) break;

            for (Case v : getVoisinsInternesValides(courant, laby, chemin)) {
                if (!parent.containsKey(v)) {
                    parent.put(v, courant);
                    file.add(v);
                }
            }
        }

        if (courant != null && courant.equals(arrivee)) {
            Case step = arrivee;
            while (step != null && !step.equals(depart)) {
                step.setMur(false);
                chemin.add(step);
                step = parent.get(step);
            }
        }
    }

    private static boolean sontAdjacents(Case a, Case b) {
        int dx = Math.abs(a.getCoordonnees()[0] - b.getCoordonnees()[0]);
        int dy = Math.abs(a.getCoordonnees()[1] - b.getCoordonnees()[1]);
        return (dx + dy) == 1;
    }

    public static Labyrinthe genererAvecCheminMinimum(int largueur, int hauteur, int longueurCheminMin, Difficulte Difficulte){
        if(longueurCheminMin < 2){
            throw new IllegalArgumentException("longueur mine >2");
        } 
        if (longueurCheminMin> (largueur-2)*(hauteur-2)){
            throw new IllegalArgumentException("La longueur du chemin minimum doit être au moins 2 (entrée + sortie)");
        }

        Labyrinthe laby = new Labyrinthe(largueur, hauteur, Difficulte);
        Random rand = new Random();

        //recup coo de l'entrée
        int entreeX = rand.nextInt(largueur - 2) + 1;
        laby.setCoordEntree(entreeX, 0);
        Case entree = laby.getCase(entreeX, 0);
        entree.setMur(false);

        

        List<Case> chemin = new ArrayList<>();
        Case courant = entree;
        chemin.add(courant);
        Set<Case> caseChemin = new HashSet<>(chemin);

        int tentatives = 0;
        final int MAX_TENTATIVES = 1000;


        while(chemin.size()<longueurCheminMin && tentatives<MAX_TENTATIVES){
            List<Case> candidats = getVoisinsInternesValides(courant,laby,caseChemin);

            if (candidats.isEmpty()){
                if(chemin.size()>1){
                    chemin.remove(chemin.size()-1);
                    courant = chemin.get(chemin.size()-1);
                }
                tentatives++;
                continue;
            }

            Case suivant = candidats.get(rand.nextInt(candidats.size()));
            chemin.add(suivant);
            caseChemin.add(suivant);
            suivant.setMur(false);
            courant = suivant;
            tentatives = 0; 

        }

        while (chemin.size() < longueurCheminMin) {
            List<Case> candidats = getVoisinsInternesValides(courant, laby, caseChemin);
            if (candidats.isEmpty()) break;
            Case suivant = candidats.get(rand.nextInt(candidats.size()));
            chemin.add(suivant);
            caseChemin.add(suivant);
            suivant.setMur(false);
            courant = suivant;
        }

        List<Case> bordsSortie = new ArrayList<>();
        for (int y = 1; y < hauteur - 1; y++) {
            Case cGauche = laby.getCase(0, y);
            Case cDroite = laby.getCase(largueur - 1, y);
            if (!cGauche.estMur()) bordsSortie.add(cGauche);
            if (!cDroite.estMur()) bordsSortie.add(cDroite);
        }

        Case sortie;
        if (!bordsSortie.isEmpty()) {
            sortie = bordsSortie.get(rand.nextInt(bordsSortie.size()));
        } else {
            // Forcer une sortie sur le bord bas
            int sortieX = rand.nextInt(largueur - 2) + 1;
            sortie = laby.getCase(sortieX, hauteur - 1);
        }
        sortie.setMur(false);
        laby.setCoordSortie(sortie.getCoordonnees()[0], sortie.getCoordonnees()[1]);

        // Connecter la fin du chemin à la sortie si nécessaire
        Case finChemin = chemin.get(chemin.size() - 1);
        connecterAuBord(finChemin, sortie, laby, caseChemin);

        // 4. Ajouter des murs aléatoires (selon difficulté)
        double pourcentageMurs = Difficulte.getPourcentage();
        for (int x = 1; x < largueur - 1; x++) {
            for (int y = 1; y < hauteur - 1; y++) {
                Case c = laby.getCase(x, y);
                if (!caseChemin.contains(c) && rand.nextDouble() < pourcentageMurs) {
                    c.setMur(true);
                }
            }
        }

        // 5. S'assurer que le joueur commence à l'entrée
        laby.setCoordJoueur(entreeX, 0);

        return laby;

    }
    
}
