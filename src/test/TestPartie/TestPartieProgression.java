package test.TestPartie;

import modele.labyrinthe.Difficulte;
import modele.labyrinthe.Labyrinthe;
import modele.partie.PartieProgression;
import modele.joueur.Joueur;
import modele.joueur.Progression;
import modele.joueur.Etape;
import modele.joueur.Defi;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestPartieProgression {
    private Labyrinthe laby;
    private Joueur joueur;
    private PartieProgression partie;
    private Progression progression;
    private Difficulte difficulte;

    @BeforeEach
    void setUp() {
        // 🔹 Création d’un labyrinthe 5x5
        laby = new Labyrinthe(5, 5, null);
        laby.setCoordEntree(0, 0);
        laby.setCoordSortie(4, 4);

        // 🔹 Création d’un joueur simple
//        joueur = new Joueur("T");

        // 🔹 Création d’une progression et difficulté factices
        progression = new Progression();
        difficulte = Difficulte.FACILE;

        // 🔹 Création de la partie
        partie = new PartieProgression(laby, joueur);
    }

}

