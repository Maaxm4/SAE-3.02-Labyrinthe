package test.TestJoueur;

import modele.joueur.Etape;
import modele.joueur.Progression;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProgressionTest {

    private List<Etape> etapes;
    private int etapeActuelle;
    private Etape etape;

    void setUp() {
        etape = new Etape();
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
        assertEquals(0, progression.getEtapes().size(), "La taille de la liste d'étapes doit être 0");
    }

    @Test
    void testGetEtapeActuelle() {
        Progression progression = new Progression(etapes, etapeActuelle);
        Etape resultat = progression.getEtapeActuelle();
        assertEquals(etape, resultat, "getEtapeActuelle() doit retourner l'étape à l'index etapeActuelle");
    }

    @Test
    void testGetEtapes() {
        Progression progression = new Progression(etapes, etapeActuelle);
        List<Etape> resultat = progression.getEtapes();
        assertEquals(etapes, resultat, "getEtapes() doit retourner la liste d'étapes correcte");
    }

    @Test
    void testAvancerEtape() {
        Progression progression = new Progression(etapes, etapeActuelle);
        progression.avancerEtape();
        assertEquals(1, progression.getEtapes().size(), "La taille de la liste d'étapes ne doit pas changer");
        assertEquals(etape, progression.getEtapeActuelle(), "L'étape actuelle doit correspondre à l'index incrémenté");
    }

    @Test
    void testAddEtape() {
        Progression progression = new Progression();
        Etape nouvelleEtape = new Etape();
        progression.addEtape(nouvelleEtape);
        assertEquals(1, progression.getEtapes().size(), "La liste d'étapes doit contenir une étape");
        assertEquals(nouvelleEtape, progression.getEtapes().get(0), "L'étape ajoutée doit être correcte");
    }
}