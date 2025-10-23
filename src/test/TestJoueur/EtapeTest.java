package test.TestJoueur;

import modele.joueur.Defi;
import modele.joueur.Etape;
import modele.labyrinthe.Difficulte;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EtapeTest {

//    private Defi[] defis;

//    @BeforeEach
//    void setUp() {
//        defis = new Defi[] {
//                new Defi(10, 10, Difficulte.FACILE),
//                new Defi(15, 15, Difficulte.NORMAL),
//                new Defi(20, 20, Difficulte.DIFFICILE)
//        };
//    }

//    @Test
//    void testConstructeurParametre() {
//        Etape etape = new Etape(defis);
//        Defi[] resultat = etape.getDefis();
//
//        assertNotNull(resultat, "Le tableau defis ne doit pas être null");
//        assertEquals(defis.length, resultat.length, "La taille du tableau defis doit correspondre");
//        assertArrayEquals(defis, resultat, "Le tableau defis doit contenir les mêmes éléments");
//    }
//
//    @Test
//    void testConstructeurParametreNull() {
//        Etape etape = new Etape(null);
//        Defi[] resultat = etape.getDefis();
//
//        assertNull(resultat, "Le tableau defis doit être null lorsque construit avec null");
//    }
//
//    @Test
//    void testConstructeurDefaut() {
//
//        Etape etape = new Etape();
//        Defi[] resultat = etape.getDefis();
//
//        assertNotNull(resultat, "Le tableau defis ne doit pas être null");
//        assertEquals(3, resultat.length, "Le tableau defis doit avoir une taille de 3");
//        for (Defi defi : resultat) {
//            assertNull(defi, "Chaque élément du tableau defis doit être null");
//        }
//    }
}