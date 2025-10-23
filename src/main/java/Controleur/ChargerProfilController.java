package Controleur;

import modele.joueur.Joueur;
import modele.joueur.Progression;
import modele.joueur.Sauvegarde;

public class ChargerProfilController {

    public Object[] chargerProfil(String nom, String mdp) {
        Object[] resultat = Sauvegarde.chargerProfil(nom, mdp);
        Joueur joueur = (Joueur) resultat[0];
        Progression progression = (Progression) resultat[1];
        if (joueur != null && progression != null) {
            return new Object[]{joueur, progression};
        }
        return null;
    }
}
