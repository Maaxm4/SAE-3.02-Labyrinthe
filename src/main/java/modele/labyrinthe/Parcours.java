//package modele.labyrinthe;
//import java.sql.SQLOutput;
//import java.util.Stack;
//
//
//public class Parcours {
//    public Stack<int[]> parcoursLaby(Labyrinthe laby) {
//
//        Stack<int[]> cell = new Stack<>();
//        int[] entree = laby.getCoordEntree();
//        int[] sortie = laby.getCoordSortie();
//        cell.add(entree);
//
//        boolean sortieTrouve = false;
//
//        while (!cell.isEmpty()) {
//            int[] c = cell.peek();
//            if (laby.estSortie(c)) {
//                return cell;
//            } else {
//
//            }
//        }
//
//    }
//
//    private static int[] voisinLibre(int[] c){
//        int[][] directions = {
//                {1,0},{-1,0},{0,1},{0,-1}
//        };
//
//        for(int[] d: directions){
//            int nx = c[0] + d[0];
//            int ny = c[1] + d[1];
//
//            if(nx>=0 && nx < )
//        }
//
//    }
//
//
//}
