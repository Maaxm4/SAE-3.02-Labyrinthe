package test.TestJoueur;
import modele.joueur.Joueur;
import modele.joueur.Progression;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JoueurTest {

    private String nom;
    private Progression progression;

    public void setup(){
        nom = "Antoine";
        Progression progression = new Progression();
    }

//    @Test
//    public void testConstructeurValeurValide(){
//        Joueur joueur = new Joueur(nom);
//        assertEquals(nom, joueur.getNom(), "Le nom doit correspondre à la valeur fournie");
//        assertEquals(progression, joueur.getProgression(), "La progression doit correspondre à la valeur fournie");
//    }
//
//    @Test
//    void testGetNom() {
//        Joueur joueur = new Joueur(nom);
//        String nomResultat = joueur.getNom();
//        assertEquals(nom, nomResultat, "getNom() doit retourner le nom correct");
//    }
//
//    @Test
//    void testGetProgression() {
//        Joueur joueur = new Joueur(nom);
//        Progression progressionResultat = joueur.getProgression();
//        assertEquals(progression, progressionResultat, "getProgression() doit retourner la progression correcte");
//    }
}