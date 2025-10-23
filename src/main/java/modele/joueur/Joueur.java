package modele.joueur;

import java.io.Serializable;

public class Joueur implements Serializable {
    /*---Attributs---*/
    private String nom;
    private Progression progression;
    private int score;
    private String motDePasse;

    /*---Constructeurs---*/
    public Joueur(String nom, Progression prog, int score, String motDePasse) {
        this.nom = nom.trim();
        this.progression = prog;
        this.score = score;
        this.motDePasse = motDePasse;
    }

    public Joueur(String nom, String motDePasse) {
        this(nom, new Progression(), 0, motDePasse);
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

    public String getMotDePasse() {
        return this.motDePasse;
    }

    /*---Setters---*/
    public void ajouterScore(int points) {
        this.score += points;
    }

    @Override
    public boolean equals(Object obj) {
        if(this==obj) return true;
        if(obj==null) return false;
        if(obj.getClass() != this.getClass()) return false;
        Joueur other = (Joueur) obj;
        return nom.equalsIgnoreCase(other.nom);
    }
}