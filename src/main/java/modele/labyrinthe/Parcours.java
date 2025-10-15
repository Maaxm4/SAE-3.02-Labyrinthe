package modele.labyrinthe;
import java.sql.SQLOutput;
import java.util.Stack;


public class Parcours {
    public Stack<int[]> parcoursLaby(Labyrinthe laby) {

        Stack<int[]> cell = new Stack<>();
        int[] entree = laby.getCoordEntree();
        int[] sortie = laby.getCoordSortie();
        cell.add(entree);

        boolean sortieTrouve = false;

        while (!cell.isEmpty()) {
            int[] c = cell.peek();
            if (laby.estSortie(c)) {
                return cell;
            } else {

            }
        }

    }


}
