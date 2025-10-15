package test.TestLabyrinthe;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import modele.labyrinthe.GenererLabyrinthe;
import modele.labyrinthe.Labyrinthe;
import modele.labyrinthe.Case;

public class TestGenererLabyrinthe {
    @Test
    void testGenerer() {
        int largeur = 5;
        int hauteur = 5;
        double pourcentageMurs = 0.5;
        Labyrinthe labyrinthe = GenererLabyrinthe.generer(largeur, hauteur, pourcentageMurs);

        assertNotNull(labyrinthe, "Le labyrinthe généré ne doit pas être null");        

        Case[][] grille = labyrinthe.getGrille();
        assertEquals(largeur, grille.length, "La largeur du labyrinthe doit correspondre à celle demandée");
        assertEquals(hauteur, grille[0].length, "La hauteur du labyrinthe doit correspondre à celle demandée");

        int[] entree = labyrinthe.getCoordEntree();
        assertArrayEquals(new int[]{1, 0}, entree, "L'entrée doit être à la position (1,0)");
        assertFalse(grille[1][0].estMur(), "La case d'entrée ne doit pas être un mur");

        int[] sortie = labyrinthe.getCoordSortie();
        assertArrayEquals(new int[]{largeur - 2, hauteur - 2}, sortie, "La sortie doit être à la position (largeur-2, hauteur-2)");
        assertFalse(grille[largeur - 2][hauteur - 2].estMur(), "La case de sortie ne doit pas être un mur");

        for(int x= 0; x<largeur; x++){
            assertTrue(grille[x][0].estMur(), "Les cases du bord supérieur doivent être des murs");            
        }
        for(int x=0; x<largeur; x++){
            assertTrue(grille[x][hauteur - 1].estMur(), "Les cases du bord inférieur doivent être des murs");
        }
        for(int y=0; y<hauteur; y++){
            assertTrue(grille[0][y].estMur(), "Les cases du bord gauche doivent être des murs");
        }
        for(int y=0; y<hauteur; y++){
            assertTrue(grille[largeur - 1][y].estMur(), "Les cases du bord droit doivent être des murs");
        }
        for(int x=0; x<largeur; x++){
            for(int y=0; y<hauteur;y++){
                int[] coo = grille[x][y].getCoordonnees();
                assertArrayEquals(new int[]{x, y}, coo, "La case à la position (" + x + "," + y + ") doit avoir les bonnes coordonnées");
            }
        }

    }
}
