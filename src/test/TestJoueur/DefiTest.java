
package test.TestJoueur;

import modele.joueur.Defi;
import modele.labyrinthe.Difficulte;
import modele.labyrinthe.Labyrinthe;
import org.junit.Test;

import static junit.framework.TestCase.assertEquals;
import static junit.framework.TestCase.assertTrue;
import static org.junit.jupiter.api.Assertions.*;
class DefiTest {

    @Test
    public void testConstructeur() {
        Labyrinthe lab = new Labyrinthe(50,50, Difficulte.DIFFICILE);
        Defi defi = new Defi(lab);
        assertEquals(lab, defi.getLabyrinthe());
    }

    @Test
    public void testDefiTermine(){
        Labyrinthe lab = new Labyrinthe(50,50, Difficulte.DIFFICILE);
        Defi defi = new Defi(lab);
        defi.defiTermine();
        assertTrue(defi.defiTermine());
    }

    @Test
    public void testGetLabyrinthe(){
        Labyrinthe lab = new Labyrinthe(50,50, Difficulte.DIFFICILE);
        Defi defi = new Defi(lab);
        defi.defiTermine();
        assertEquals(lab, defi.getLabyrinthe());
    }

}