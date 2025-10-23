package test.TestJoueur;

import modele.joueur.Defi;
import modele.labyrinthe.Difficulte;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DefiTest {

    @Test
    void testConstructeurEtGetters() {

        Difficulte difficulte = Difficulte.FACILE; 
        Defi defi = new Defi(10, 15, difficulte);

        assertEquals(10, defi.getLargeur(), "La largeur doit être 10");
        assertEquals(15, defi.getHauteur(), "La hauteur doit être 15");
        assertEquals(difficulte, defi.getDifficulte(), "La difficulté doit correspondre à celle passée au constructeur");
        assertFalse(defi.isTermine(), "Le défi ne doit pas être terminé par défaut");
    }

//    @Test
//    void testDefiTermine() {
//        Difficulte difficulte = Difficulte.FACILE;
//        Defi defi = new Defi(5, 5, difficulte);
//
//        assertFalse(defi.isTermine(), "Le défi ne doit pas être terminé avant appel de defiTermine");
//
//
//        boolean resultat = defi.defiTermine();
//        assertTrue(resultat, "defiTermine doit retourner true");
//        assertTrue(defi.isTermine(), "Le défi doit être marqué comme terminé après appel de defiTermine");
//    }

    @Test
    void testConstructeurValeursLimites() {

        Difficulte difficulte = Difficulte.FACILE;
        Defi defi = new Defi(1, 1, difficulte);

        assertEquals(1, defi.getLargeur(), "La largeur doit être 1");
        assertEquals(1, defi.getHauteur(), "La hauteur doit être 1");
        assertEquals(difficulte, defi.getDifficulte(), "La difficulté doit correspondre");
        assertFalse(defi.isTermine(), "Le défi ne doit pas être terminé par défaut");
    }
}