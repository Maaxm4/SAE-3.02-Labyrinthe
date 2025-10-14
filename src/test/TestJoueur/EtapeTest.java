package test.TestJoueur;

import modele.joueur.Defi;
import modele.joueur.Etape;
import modele.labyrinthe.Difficulte;
import modele.labyrinthe.Labyrinthe;
import org.junit.jupiter.api.Test;
import org.testng.annotations.Test;

import static junit.framework.TestCase.assertEquals;
import static junit.framework.TestCase.assertNotNull;
import static org.junit.Assert.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.*;
import static org.testng.Assert.assertNull;

class EtapeTest {

    private Defi[] defis;
    private Labyrinthe labyrinthe;
    void setUp() {
        labyrinthe = new Labyrinthe(50,50, Difficulte.DIFFICILE);
        defis = new Defi[] {
                new Defi(labyrinthe),
                new Defi(labyrinthe),
                new Defi(labyrinthe)
        };
    }

    @Test
    public void testConstructeurParametre(){
        Etape etape = new Etape((defis));
        Defi[] resultat = etape.getDefis();
        assertNotNull(resultat, "Le tableau defis ne doit pas être null");
        assertEquals(defis.length, resultat.length, "La taille du tableau defis doit correspondre");
        assertArrayEquals(defis, resultat, "Le tableau defis doit contenir les mêmes éléments");
    }

    @Test
    public void testConstructeurParametreNull(){
        Etape etape = new Etape(null);
        Defi[] resultat = etape.getDefis();
        assertNull(resultat, "Le tableau defis doit être null lorsque construit avec null");
    }

    @Test
    public void testCosntructeurDefaut(){
        Etape etape = new Etape();
        Defi[] resultat = etape.getDefis();
        assertNotNull(resultat, "Le tableau defis ne doit pas être null");
        assertEquals(3, resultat.length, "Le tableau defis doit avoir une taille de 3");
        for (Defi defi : resultat) {
            assertNull(defi, "Chaque élément du tableau defis doit être null");
        }

    }


}