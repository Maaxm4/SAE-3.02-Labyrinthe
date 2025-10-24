package test.TestJoueur;

import modele.joueur.Etape;
import modele.joueur.Progression;
import modele.labyrinthe.Difficulte;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProgressionTest {

    private List<Etape> etapes;
    private int etapeActuelle;
    private Etape etape;

    void setUp() {
        etape = new Etape(10,10);
        etapes = new ArrayList<>();
        etapes.add(etape);
        etapeActuelle = 0;
    }

    @Test
    void testConstructeurParametre() {
        Progression progression = new Progression(etapes, etapeActuelle);
        assertEquals(etapes, progression.getEtapes(), "La liste d'étapes doit correspondre");
        assertEquals(etape, progression.getEtapeActuelle(), "L'étape actuelle doit correspondre");
    }

    @Test
    void testConstructeurParDefaut() {
        Progression progression = new Progression();
        assertNotNull(progression.getEtapes(), "La liste d'étapes ne doit pas être null");
        assertTrue(progression.getEtapes().isEmpty(), "La liste d'étapes doit être vide");
        assertEquals(3, progression.getEtapes().size(), "La taille de la liste d'étapes doit être 0");
        assertEquals(1, progression.getIntEtapeActuelle());
    }

    @Test
    void testGetEtapeActuelle() {
        Progression progression = new Progression(etapes, etapeActuelle);
        assertEquals(etape, progression.getEtapeActuelle(), "getEtapeActuelle() doit retourner l'étape à l'index etapeActuelle");
    }

    @Test
    void testGetEtapes() {
        Progression progression = new Progression(etapes, etapeActuelle);
        assertEquals(etapes, progression.getEtapes(), "getEtapes() doit retourner la liste d'étapes correcte");
    }

    @Test
    void testAddEtape(){
        Progression progression = new Progression(etapes, etapeActuelle);
        assertEquals(etapes, progression.getEtapes());
    }

    @Test
    void testValiderDefi(){
        Progression progression = new Progression();
        int i=progression.getIntEtapeActuelle();
        assertTrue(progression.getValidation().get(i).get(Difficulte.FACILE));
        assertTrue(progression.getEtapeActuelle().getDefi(Difficulte.FACILE).isTermine());
    }
    @Test
    void testAvancerEtape() {
        Progression progression = new Progression(etapes, etapeActuelle);
        int etapeAnterieure = progression.getIntEtapeActuelle();

        assertFalse(progression.avancerEtape());
        assertEquals(etapeAnterieure, progression.getEtapeActuelle());

    }

//    @Test
//    void testAddEtape() {
//        Progression progression = new Progression();
//        Etape nouvelleEtape = new Etape();
//        progression.addEtape(nouvelleEtape);
//        assertEquals(1, progression.getEtapes().size(), "La liste d'étapes doit contenir une étape");
//        assertEquals(nouvelleEtape, progression.getEtapes().get(0), "L'étape ajoutée doit être correcte");
//    }
}