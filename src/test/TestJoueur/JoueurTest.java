package modele.joueur;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class JoueurTest {

    private String nom;
    private Progression progression;
    private LocalDate date;

    public void setup(){
        nom = "Antoine";
        Progression progression = new Progression();
        date = LocalDate.of(2025, 10, 14);
    }

    @Test
    public void testConstructeurValeurValide(){
        Joueur joueur = new Joueur(nom, progression, date);
        assertEquals(nom, joueur.getNom(), "Le nom doit correspondre à la valeur fournie");
        assertEquals(progression, joueur.getProgression(), "La progression doit correspondre à la valeur fournie");
    }

    @Test
    void testGetNom() {

        Joueur joueur = new Joueur(nom, progression, date);
        String nomResultat = joueur.getNom();
        assertEquals(nom, nomResultat, "getNom() doit retourner le nom correct");
    }

    @Test
    void testGetProgression() {
        Joueur joueur = new Joueur(nom, progression, date);
        Progression progressionResultat = joueur.getProgression();
        assertEquals(progression, progressionResultat, "getProgression() doit retourner la progression correcte");
    }
}