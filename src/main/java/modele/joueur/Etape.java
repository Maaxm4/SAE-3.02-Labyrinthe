package modele.joueur;

import modele.labyrinthe.Difficulte;
import java.io.Serializable;

public class Etape implements Serializable {
    /*---Attributs---*/
    private int largeur;
    private int hauteur;
    private Defi[] defis;

    /*---Constructeurs---*/
    public Etape(int largeur, int hauteur) {
        this.largeur = largeur;
        this.hauteur = hauteur;
        this.defis = new Defi[3];
        // Initialiser un Defi pour chaque difficulté avec les dimensions de l'étape
        this.defis[0] = new Defi(largeur, hauteur, Difficulte.FACILE);
        this.defis[1] = new Defi(largeur, hauteur, Difficulte.NORMAL);
        this.defis[2] = new Defi(largeur, hauteur, Difficulte.DIFFICILE);
    }

    /*---Getters---*/
    public int getLargeur() {
        return largeur;
    }

    public int getHauteur() {
        return hauteur;
    }

    public Defi[] getDefis() {
        return defis;
    }

    public Defi getDefi(Difficulte difficulte) {
        for (Defi defi : defis) {
            if (defi.getDifficulte() == difficulte) {
                return defi;
            }
        }
        return null; // Ou throw new IllegalArgumentException("Difficulté non trouvée");
    }

    /*---Méthodes---*/
    public boolean isEtapeTerminee() {
        for (Defi defi : defis) {
            if (defi.isTermine()) {
                return true; // L'étape est terminée si au moins un défi est complété
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return "Etape{largeur=" + largeur + ", hauteur=" + hauteur + ", defis=" + defis.length + "}";
    }
}