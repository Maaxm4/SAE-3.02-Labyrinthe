package modele.joueur;

import java.io.Serializable;

public class Joueur implements Serializable {
    /*---Attributs---*/
    private String nom;
    private Progression progression;
    private int score;

    /*---Constructeurs---*/
    public Joueur(String nom, Progression prog, int score) {
        this.nom = nom.trim();
        this.progression = prog;
        this.score = score;
    }

    public Joueur(String nom) {
        this(nom, new Progression(), 0);
    }

    /*---Getters---*/
    public String getNom() {
        return this.nom;
    }

    public Progression getProgression() {
        return this.progression;
    }

    public int getScore() {
        return this.score;
    }

    /*---Setters---*/
    public void ajouterScore(int points) {
        this.score += points;
    }
}