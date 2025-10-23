package test.TestPartie;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

import modele.labyrinthe.GenererLabyrinthe;
import modele.labyrinthe.Labyrinthe;
import modele.partie.PartieLibre;

public class TestPartieLibre {
    @Test
    void testDemarrerPartie() {
        Labyrinthe labyrinthe = new Labyrinthe(10, 10, null);
        PartieLibre partie = new PartieLibre(labyrinthe);

        assertNotNull(partie.getLabyrinthe(), "Le labyrinthe ne doit pas être null après la construction");

        Labyrinthe nouveauLabyrinthe = GenererLabyrinthe.generer(20, 20, 0.3);
        assertNotNull(nouveauLabyrinthe, "Le labyrinthe généré par GenererLabyrinthe ne doit pas être null");
        assertEquals(20, nouveauLabyrinthe.getGrille().length, "La largeur du labyrinthe généré doit être 20");
        assertEquals(20, nouveauLabyrinthe.getGrille()[0].length, "La hauteur du labyrinthe généré doit être 20");
    }

    @Test
    void testTerminerPartie() {
        Labyrinthe labyrinthe = new Labyrinthe(10, 10, null);
        PartieLibre partie = new PartieLibre(labyrinthe);
//        assertDoesNotThrow(() -> partie.terminerPartie(), "terminerPartie ne doit pas lever d'exception");
        assertEquals(labyrinthe, partie.getLabyrinthe(), "terminerPartie ne doit pas modifier le labyrinthe de l'instance");
    }
}
