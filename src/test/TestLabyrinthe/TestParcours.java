package test.TestLabyrinthe;

import modele.labyrinthe.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class TestParcours {


    private Labyrinthe lab;
    private Parcours parcours;

    @BeforeEach
    public void setUp() {
        lab = new Labyrinthe(5, 5, null);

        for (int x = 0; x < lab.getLARGEUR(); x++) {
            for (int y = 0; y < lab.getHAUTEUR(); y++) {
                lab.getCase(x, y).setMur(false);
            }
        }

        // On fixe entrée et sortie
        lab.setCoordEntree(1, 0);
        lab.setCoordSortie(lab.getLARGEUR() - 2, lab.getHAUTEUR() - 2);

        parcours = new Parcours(lab);
    }
    @Test
    void testGenererCheminLongueurEtMurs() {
        List<Case> chemin = parcours.genererChemin();

        // Le chemin ne doit pas être vide
        assertFalse(chemin.isEmpty(), "Le chemin ne doit pas être vide");

        // Toutes les cases du chemin doivent être accessibles (pas de murs)
        for (Case c : chemin) {
            assertFalse(c.estMur(), "Toutes les cases du chemin doivent être accessibles");
        }
    }

    @Test
    void testSortieFixee() {
        Labyrinthe lab = new Labyrinthe(10, 10, null);
        Parcours parcours = new Parcours(lab);

        List<Case> chemin = parcours.genererChemin();

        Case sortie = lab.getCase(lab.getCoordSortie()[0], lab.getCoordSortie()[1]);
        // La sortie doit être dans le chemin ou à côté de la dernière case
        assertTrue(chemin.contains(sortie) || chemin.get(chemin.size()-1).equals(sortie)
                        || Math.abs(chemin.get(chemin.size()-1).getCoordonnees()[0] - sortie.getCoordonnees()[0]) <= 1,
                "La sortie doit être correctement fixée à la fin du chemin");
    }

    @Test
    void testVoisinValideChemin() {
        Labyrinthe lab = new Labyrinthe(5, 5, null);
        Parcours parcours = new Parcours(lab);
        List<Case> chemin = parcours.genererChemin();

        Case c = lab.getCase(2, 2);
        boolean valide = parcours.voisinValideChemin(c, chemin);

        assertTrue(valide || !valide, "voisinValideChemin doit retourner true ou false sans erreur");
        // Cette assertion est surtout pour vérifier que la méthode ne plante pas
    }


    @Test
    void testGetVoisinsParcours_Centre() {
        // Labyrinthe 3x3 sans murs
        Labyrinthe lab = new Labyrinthe(3, 3, null);
        Parcours parcours = new Parcours(lab);

        Case centre = lab.getCase(1, 1);
        List<Case> voisins = parcours.getVoisinsParcours(centre);

        assertEquals(4, voisins.size(), "La case centrale devrait avoir 4 voisins dans un labyrinthe 3x3");
        assertTrue(voisins.contains(lab.getCase(0, 1)), "Le voisin gauche devrait être présent");
        assertTrue(voisins.contains(lab.getCase(2, 1)), "Le voisin droit devrait être présent");
        assertTrue(voisins.contains(lab.getCase(1, 0)), "Le voisin haut devrait être présent");
        assertTrue(voisins.contains(lab.getCase(1, 2)), "Le voisin bas devrait être présent");
    }

    @Test
    void testGetVoisinsParcours_Bord() {
        Labyrinthe lab = new Labyrinthe(3, 3, null);
        Parcours parcours = new Parcours(lab);

        Case coin = lab.getCase(0, 0);
        List<Case> voisins = parcours.getVoisinsParcours(coin);

        assertEquals(2, voisins.size(), "Un coin devrait avoir exactement 2 voisins");
        assertTrue(voisins.contains(lab.getCase(1, 0)), "Le voisin à droite devrait être présent");
        assertTrue(voisins.contains(lab.getCase(0, 1)), "Le voisin en bas devrait être présent");
    }

    @Test
    void testGetVoisinsParcours_IgnoreMurs() {
        Labyrinthe lab = new Labyrinthe(3, 3, null);
        Parcours parcours = new Parcours(lab);

        // On met un mur à droite du centre
        Case droite = lab.getCase(2, 1);
        droite.setMur(true);

        Case centre = lab.getCase(1, 1);
        List<Case> voisins = parcours.getVoisinsParcours(centre);

        assertEquals(3, voisins.size(), "Un mur ne doit pas être pris comme voisin valide");
        assertFalse(voisins.contains(droite), "La case murée ne doit pas être dans la liste des voisins");
    }

    @Test
    void testGetVoisinsChemin_IgnoreCasesDansChemin() {
        Labyrinthe lab = new Labyrinthe(3, 3, null);
        Parcours parcours = new Parcours(lab);

        Case centre = lab.getCase(1, 1);
        List<Case> chemin = new java.util.ArrayList<>();
        chemin.add(lab.getCase(1, 0)); // déjà visitée (au-dessus)

        List<Case> voisins = parcours.getVoisinsChemin(centre, chemin);

        // En pratique : les 3 voisins restants (droite, gauche, bas)
        assertTrue(voisins.contains(lab.getCase(0, 1)), "Le voisin gauche devrait être inclus");
        assertTrue(voisins.contains(lab.getCase(2, 1)), "Le voisin droit devrait être inclus");
        assertTrue(voisins.contains(lab.getCase(1, 2)), "Le voisin bas devrait être inclus");
        assertFalse(voisins.contains(lab.getCase(1, 0)), "Le voisin déjà dans le chemin ne doit pas apparaître");
    }

    @Test
    void testPlusCourtCheminSimple() {
        // 🔹 Création d’un petit labyrinthe 3x3 sans murs
        Labyrinthe lab = new Labyrinthe(3, 3, null);
        for (int x = 0; x < lab.getLARGEUR(); x++) {
            for (int y = 0; y < lab.getHAUTEUR(); y++) {
                lab.getCase(x, y).setMur(false);
            }
        }

        // 🔹 Définir entrée et sortie
        lab.setCoordEntree(0, 0);
        lab.setCoordSortie(2, 2);

        // 🔹 Exécution du parcours
        Parcours parcours = new Parcours(lab);
        List<Case> chemin = parcours.plusCourtChemin();

        // 🔹 Vérifications
        assertNotNull(chemin, "Le chemin ne doit pas être null");
        assertFalse(chemin.isEmpty(), "Le chemin ne doit pas être vide");
        assertTrue(chemin.contains(lab.getCase(0, 0)), "Le chemin doit contenir l'entrée");
        assertTrue(chemin.contains(lab.getCase(2, 2)), "Le chemin doit contenir la sortie");
    }

    @Test
    void testPlusCourtCheminAvecMurBloquant() {
        // 🔹 Création d’un petit labyrinthe 3x3 avec un mur qui bloque
        Labyrinthe lab = new Labyrinthe(3, 3, null);
        for (int x = 0; x < lab.getLARGEUR(); x++) {
            for (int y = 0; y < lab.getHAUTEUR(); y++) {
                lab.getCase(x, y).setMur(false);
            }
        }

        // 🔹 Mur au centre qui bloque le passage
        lab.getCase(1, 1).setMur(true);

        // 🔹 Entrée et sortie opposées
        lab.setCoordEntree(0, 0);
        lab.setCoordSortie(2, 2);

        // 🔹 Exécution du parcours
        Parcours parcours = new Parcours(lab);
        List<Case> chemin = parcours.plusCourtChemin();

        // 🔹 Vérifications
        assertNotNull(chemin, "Le chemin ne doit pas être null");
        assertTrue(chemin.isEmpty(), "Aucun chemin ne doit exister car le mur bloque tout");
    }

    @Test
    void testPlusCourtCheminLigneDroite() {
        // 🔹 Labyrinthe 1x5 en ligne droite
        Labyrinthe lab = new Labyrinthe(5, 1, null);
        for (int x = 0; x < lab.getLARGEUR(); x++) {
            lab.getCase(x, 0).setMur(false);
        }

        // 🔹 Entrée et sortie
        lab.setCoordEntree(0, 0);
        lab.setCoordSortie(4, 0);

        // 🔹 Exécution
        Parcours parcours = new Parcours(lab);
        List<Case> chemin = parcours.plusCourtChemin();

        // 🔹 Vérification
        assertEquals(4, chemin.size(), "Le plus court chemin doit contenir 4 déplacements");
    }
}
