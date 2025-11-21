package modele.labyrinthe;

import java.util.*;

public class CheminMinimum {

    private static int find(int[] parent, int i) {
        if (parent[i] != i) {
            parent[i] = find(parent, parent[i]);
        }
        return parent[i];
    }

    private static void union(int[] parent, int x, int y) {
        int px = find(parent, x);
        int py = find(parent, y);
        if (px != py) {
            parent[px] = py;
        }
    }

    public static Labyrinthe genererAvecCheminMinimum(int largeur, int hauteur, int longueurCheminMin, Difficulte difficulte) {
        if (longueurCheminMin < 2) {
            throw new IllegalArgumentException("longueurCheminMin doit être >= 2");
        }

        Labyrinthe laby = new Labyrinthe(largeur, hauteur, difficulte);
        Random rand = new Random();

        int cellulesX = (largeur - 1) / 2;
        int cellulesY = (hauteur - 1) / 2;

        int[] parent = new int[cellulesX * cellulesY];
        for (int i = 0; i < parent.length; i++) {
            parent[i] = i;
        }

        List<Arete> aretes = new ArrayList<>();
        for (int y = 0; y < cellulesY; y++) {
            for (int x = 0; x < cellulesX; x++) {
                if (x < cellulesX - 1) aretes.add(new Arete(x, y, x + 1, y));
                if (y < cellulesY - 1) aretes.add(new Arete(x, y, x, y + 1));
            }
        }
        Collections.shuffle(aretes, rand);

        for (Arete a : aretes) {
            int id1 = a.y1 * cellulesX + a.x1;
            int id2 = a.y2 * cellulesX + a.x2;

            if (find(parent, id1) != find(parent, id2)) {
                union(parent, id1, id2);

                int px1 = a.x1 * 2 + 1;
                int py1 = a.y1 * 2 + 1;
                int px2 = a.x2 * 2 + 1;
                int py2 = a.y2 * 2 + 1;

                laby.getCase(px1, py1).setMur(false);
                laby.getCase(px2, py2).setMur(false);

                if (a.x1 == a.x2) {
                    int murY = Math.min(py1, py2) + 1;
                    laby.getCase(px1, murY).setMur(false);
                } else {
                    int murX = Math.min(px1, px2) + 1;
                    laby.getCase(murX, py1).setMur(false);
                }
            }
        }

        int entreeCellX = rand.nextInt(cellulesX - 2) + 1;
        int entreePhysX = entreeCellX * 2 + 1;
        laby.setCoordEntree(entreePhysX, 0);
        laby.getCase(entreePhysX, 0).setMur(false);
        laby.getCase(entreePhysX, 1).setMur(false);

        List<int[]> candidatsSortie = new ArrayList<>();
        for (int x = 1; x < cellulesX - 1; x++) {
            int cellX = x;
            int cellY = cellulesY - 1;
            int physX = x * 2 + 1;
            int physY = hauteur - 2;
            if (distanceChemin(laby, entreePhysX, 1, physX, hauteur - 2) >= longueurCheminMin - 1) {
                candidatsSortie.add(new int[]{physX, hauteur - 1});
            }
        }

        int[] sortie;
        if (candidatsSortie.isEmpty()) {
            int maxDist = 0;
            int bestX = 1;
            for (int x = 1; x < cellulesX - 1; x++) {
                int d = distanceChemin(laby, entreePhysX, 1, x * 2 + 1, hauteur - 2);
                if (d > maxDist) {
                    maxDist = d;
                    bestX = x;
                }
            }
            sortie = new int[]{bestX * 2 + 1, hauteur - 1};
        } else {
            sortie = candidatsSortie.get(rand.nextInt(candidatsSortie.size()));
        }

        laby.setCoordSortie(sortie[0], sortie[1]);
        laby.getCase(sortie[0], sortie[1]).setMur(false);
        laby.getCase(sortie[0], sortie[1] - 1).setMur(false);

        laby.setCoordJoueur(entreePhysX, 0);

        if (difficulte != Difficulte.FACILE) {
            double taux = difficulte.getPourcentage();
            for (int x = 1; x < largeur - 1; x++) {
                for (int y = 1; y < hauteur - 1; y++) {
                    Case c = laby.getCase(x, y);
                    if (!c.estMur() && rand.nextDouble() < taux) {
                        if (x % 2 == 1 && y % 2 == 1) continue;
                        if (x == entreePhysX && y <= 1) continue;
                        if (x == sortie[0] && y >= hauteur - 2) continue;
                        c.setMur(true);
                    }
                }
            }
        }

        return laby;
    }

    private static int distanceChemin(Labyrinthe laby, int startX, int startY, int endX, int endY) {
        Queue<int[]> q = new LinkedList<>();
        boolean[][] visite = new boolean[laby.getLARGEUR()][laby.getHAUTEUR()];
        q.add(new int[]{startX, startY});
        visite[startX][startY] = true;
        int[][] dirs = {{0,1},{1,0},{0,-1},{-1,0}};
        int dist = 0;

        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                int[] c = q.poll();
                if (c[0] == endX && c[1] == endY) return dist;

                for (int[] d : dirs) {
                    int nx = c[0] + d[0];
                    int ny = c[1] + d[1];
                    if (nx > 0 && nx < laby.getLARGEUR() - 1 && ny > 0 && ny < laby.getHAUTEUR() - 1
                            && !visite[nx][ny] && !laby.getCase(nx, ny).estMur()) {
                        visite[nx][ny] = true;
                        q.add(new int[]{nx, ny});
                    }
                }
            }
            dist++;
        }
        return -1;
    }

    private static class Arete {
        int x1, y1, x2, y2;
        Arete(int x1, int y1, int x2, int y2) {
            this.x1 = x1; this.y1 = y1; this.x2 = x2; this.y2 = y2;
        }
    }
}