package test.TestLabyrinthe;

import modele.labyrinthe.Case;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestCase {
    @Test
    void testEstMur() {
        Case c = new Case(1, 2);
        assertFalse(c.estMur(), "Une case nouvellement créée ne devrait pas être un mur par défaut");
        c.setMur(true);
        assertTrue(c.estMur(), "La case devrait être un mur après appel de setMur(true)");
    }

    @Test
    void testGetCoordonnees() {
        Case c = new Case(1, 2);
        int[] coo  = c.getCoordonnees();
        assertArrayEquals(new int[]{3, 4}, coo, "Les coordonnées doivent correspondre à celles définies dans le constructeur");
        assertNotNull(coo, "Le tableau des coordonnées ne doit pas être null");
        assertEquals(2, coo.length, "Le tableau des coordonnées doit contenir exactement deux éléments");
    }

    @Test
    void testSetMur() {
        Case c = new Case(1, 2);
        assertFalse(c.estMur(), "La case ne devrait pas être un mur au départ");
        c.setMur(true);
        assertTrue(c.estMur(), "La case devrait être un mur après setMur(true)");
        c.setMur(false);
        assertFalse(c.estMur(), "La case ne devrait plus être un mur après setMur(false)");
    }
}
