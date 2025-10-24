package modele.labyrinthe;

import java.util.*;

/**
Classe Labyrinthe
 */
public class Labyrinthe extends Observable {
    /** Largeur du labyrinthe (nombre de colonnes). */
    private final int LARGEUR;
    /** Hauteur du labyrinthe (nombre de lignes). */
    private final int HAUTEUR;
    /** Grille de cases représentant le labyrinthe. */
    private Case[][] grille;
    /** Coordonnées de l'entrée du labyrinthe [x, y]. */
    private int[] coordEntree;
    /** Coordonnées de la sortie du labyrinthe [x, y]. */
    private int[] coordSortie = new int[2];
    /** Coordonnées actuelles du joueur [x, y]. */
    private int[] coordJoueur = new int[2];
    /** Indique si les mouvements du joueur sont bloqués. */
    private boolean mouvementBloque = false;

    /**
     * Construit un nouveau labyrinthe avec les dimensions spécifiées et une difficulté.
     * Initialise la grille et génère une entrée aléatoire
     *
     * @param l Largeur du labyrinthe.
     * @param h Hauteur du labyrinthe.
     * @param d Difficulté du labyrinthe (non utilisée dans ce constructeur).
     */
    public Labyrinthe(int l, int h, Difficulte d) {
        this.LARGEUR = l;
        this.HAUTEUR = h;
        this.grille = new Case[LARGEUR][HAUTEUR];
        for (int x = 0; x < LARGEUR; x++) {
            for (int y = 0; y < HAUTEUR; y++) {
                grille[x][y] = new Case(x, y); // création de l'objet Case
            }
        }
        Random rand = new Random();
        int colEntree = rand.nextInt(LARGEUR - 2) + 2;
        this.coordEntree = new int[]{colEntree, 0};
    }

    /**
     * Définit les coordonnées de l'e ntrée du labyrinthe.
     *
     * @param x Coordonnée x de l'entrée.
     * @param y Coordonnée y de l'entrée.
     */
    public void setCoordEntree(int x, int y) {
        coordEntree[0] = x;
        coordEntree[1] = y;
        if (grille[x][y] != null) {
            grille[x][y].setMur(false);
        }
    }

    /**
     * Définit les coordonnées de la sortie du labyrinthe.
     *
     * @param x Coordonnée x de la sortie.
     * @param y Coordonnée y de la sortie.
     */
    public void setCoordSortie(int x, int y) {
        coordSortie[0] = x;
        coordSortie[1] = y;
        if (grille[x][y] != null) {
            grille[x][y].setMur(false);
        }
    }

    /**
     * Définit les coordonnées actuelles du joueur.
     *
     * @param x Coordonnée x du joueur.
     * @param y Coordonnée y du joueur.
     */
    public void setCoordJoueur(int x, int y) {
        this.coordJoueur[0] = x;
        this.coordJoueur[1] = y;
    }

    /**
     * Retourne les coordonnées de l'entrée du labyrinthe.
     *
     * @return Un tableau [x, y] des coordonnées de l'entrée.
     */
    public int[] getCoordEntree() {
        return this.coordEntree;
    }

    /**
     * Retourne les coordonnées de la sortie du labyrinthe.
     *
     * @return Un tableau [x, y] des coordonnées de la sortie.
     */
    public int[] getCoordSortie() {
        return this.coordSortie;
    }

    /**
     * Retourne la case aux coordonnées spécifiées.
     *
     * @param x Coordonnée x de la case.
     * @param y Coordonnée y de la case.
     * @return La case aux coordonnées [x, y].
     */
    public Case getCase(int x, int y) {
        return grille[x][y];
    }

    /**
     * Retourne la grille complète du labyrinthe.
     *
     * @return La grille de cases du labyrinthe.
     */
    public Case[][] getGrille() {
        return grille;
    }

    /**
     * Retourne la largeur du labyrinthe.
     *
     * @return La largeur du labyrinthe.
     */
    public int getLARGEUR() {
        return this.LARGEUR;
    }

    /**
     * Retourne la hauteur du labyrinthe.
     *
     * @return La hauteur du labyrinthe.
     */
    public int getHAUTEUR() {
        return this.HAUTEUR;
    }

    /**
     * Retourne les coordonnées actuelles du joueur.
     *
     * @return Un tableau [x, y] des coordonnées du joueur.
     */
    public int[] getCoordJoueur() {
        return this.coordJoueur;
    }

    /**
     * Déplace le joueur dans la direction spécifiée si possible.
     * Notifie les observateurs après le déplacement.
     *
     * @param d Direction du déplacement (HAUT, BAS, GAUCHE, DROITE).
     */
    public void deplacerJoueur(Direction d) {
        int[] posJoueur = getCoordJoueur();
        int nx = posJoueur[0];
        int ny = posJoueur[1];
        int[] entree = this.getCoordEntree();
        int[] sortie = this.getCoordSortie();

        switch (d) {
            case HAUT:
                ny--;
                break;
            case BAS:
                ny++;
                break;
            case DROITE:
                nx++;
                break;
            case GAUCHE:
                nx--;
        }

        if (nx < 0 || ny < 0 || nx >= getLARGEUR() || ny >= getHAUTEUR()) {
            return;
        }

        if (mouvementBloque) return;

        Case nouvelleCase = getCase(nx, ny);
        int[] nouvelleCaseCoord = nouvelleCase.getCoordonnees();
        boolean estEntree = (nouvelleCaseCoord[0] == entree[0] && nouvelleCaseCoord[1] == entree[1]);
        boolean estSortie = (nouvelleCaseCoord[0] == sortie[0] && nouvelleCaseCoord[1] == sortie[1]);

        if (!nouvelleCase.estMur() && !estEntree || estSortie) {
            setCoordJoueur(nx, ny);
        }
        notifierObservateurs();
    }

    /**
     * Bloque les mouvements du joueur.
     */
    public void bloquerMouvement() {
        this.mouvementBloque = true;
    }

    /**
     * Vérifie si les mouvements du joueur sont bloqués.
     *
     * @return true si les mouvements sont bloqués, false sinon.
     */
    public boolean isMouvementBloque() {
        return this.mouvementBloque;
    }
}