package modele.joueur;

import java.time.LocalDate;

public class Joueur {
    /*--Attributs :---*/
    private String nom;
    private Progression progression;
    private LocalDate derniereSauvergarde; //jsp si on garde

    /*---Contructeurs :---*/
    public Joueur(String nom, Progression prog, LocalDate date){
        this.nom=nom;
        this.progression=prog;
        this.derniereSauvergarde=date;
    }

    /*---Getters :---*/
    public String getNom() {return this.nom;}
    public Progression getProgression() {return this.progression;}

}
