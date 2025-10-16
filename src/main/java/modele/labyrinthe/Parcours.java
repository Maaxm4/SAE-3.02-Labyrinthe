package modele.labyrinthe;
import java.sql.SQLOutput;
import java.util.Stack;


public class Parcours {
    public Stack<int[]> parcoursLaby(Labyrinthe laby) {

        Stack<int[]> cell = new Stack<>();
        int[] entree = laby.getCoordEntree();
        // Je fais un tableau pour mémoriser les cases déjà vérifiée (laby.getGrille() --> largeur(colonnes) et laby.getGrille()[0].length --> hauteur (ligne))
        boolean[][] visite = new boolean[laby.getGrille().length][laby.getGrille()[0].length];
        cell.add(entree);


        boolean sortieTrouve = false;

        while (!cell.isEmpty()) {
            int[] c = cell.peek();
            if (laby.estSortie(c)) {
                sortieTrouve = true;
                System.out.println("Sortie Possible");
                return cell;
            }

            int[] voisin = voisinLibre(laby, c, visite);

            if (voisin != null){
                cell.push(voisin);
                visite[voisin[0]][voisin[1]] = true;
            }else{
                cell.pop();
            }
        }

        //No chemin

        return new Stack<>();

   }

    private static int[] voisinLibre(Labyrinthe laby, int[] c, boolean[][] visite){
        int[][] directions = {
                {1,0},{-1,0},{0,1},{0,-1}
        };

        for(int[] d: directions){
            int nx = c[0] + d[0];
            int ny = c[1] + d[1];

            if(nx>=0 && nx < laby.getGrille().length){
                    if(ny>=0 && ny < laby.getGrille()[0].length){
                        Case voisin  = laby.getGrille()[nx][ny];

                        if(!voisin.estMur() && !visite[nx][ny]){
                            return new int[]{nx,ny};
                        }
                    }
            }
        }
        return null;
    }


}
