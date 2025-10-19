package modele.joueur;

import modele.labyrinthe.Difficulte;

import java.io.Serializable;

public class Defi implements Serializable {
    /*---Attributs---*/
    private int largeur;
    private int hauteur;
    private Difficulte difficulte;
    private boolean termine = false;

    /*---Constructeurs---*/
    public Defi(int l, int h, Difficulte dif) {
        this.largeur = l;
        this.hauteur = h;
        this.difficulte = dif;
    }

    /*---Setters---*/
    public void defiTermine() {
        this.termine = true;
    }

    /*---Getters---*/
    public int getLargeur() {
        return this.largeur;
    }

    public int getHauteur() {
        return this.hauteur;
    }

    public Difficulte getDifficulte() {
        return this.difficulte;
    }

    public boolean isTermine() {
        return this.termine;
    }
}