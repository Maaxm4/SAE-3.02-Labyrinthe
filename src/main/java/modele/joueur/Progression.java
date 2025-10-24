package modele.joueur;

import modele.labyrinthe.Difficulte;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Progression implements Serializable {
    /*---Attributs---*/
    private List<Etape> etapes;
    private int etapeActuelle;
    private Map<Integer, Map<Difficulte, Boolean>> validation;
    private static final String PATH_FILE_CSV = "profil_joueur.csv";

    /*---Constructeurs---*/
    public Progression(List<Etape> etapes, int etapeActuelle) {
        if (etapes == null) {
            this.etapes = new ArrayList<>();
            this.etapeActuelle = 0;
        } else {
            this.etapes = etapes;
            this.etapeActuelle = etapeActuelle;
        }

        this.validation = new HashMap<>();
        for (int i = 0; i < this.etapes.size(); i++) {
            Map<Difficulte, Boolean> diffValidation = new HashMap<>();
            diffValidation.put(Difficulte.FACILE, false);
            diffValidation.put(Difficulte.NORMAL, false);
            diffValidation.put(Difficulte.DIFFICILE, false);
            this.validation.put(i, diffValidation);
        }
    }

    public Progression() {
        this(new ArrayList<>(), 1);
        this.addEtape(new Etape(10, 10));
        this.addEtape(new Etape(20, 20));
        this.addEtape(new Etape(40, 40));
    }

    /*---Getters---*/
    public Etape getEtapeActuelle() {
        if (etapes.isEmpty()) {
            return null;
        }
        return this.etapes.get(this.etapeActuelle);
    }

    public List<Etape> getEtapes() {
        return this.etapes;
    }

    public int getIntEtapeActuelle() {
        return this.etapeActuelle;
    }

    public Map<Integer, Map<Difficulte, Boolean>> getValidation() {
        return validation;
    }

    /*---Méthodes---*/
    public boolean avancerEtape() {
        if (etapes.isEmpty() || etapeActuelle >= etapes.size() - 1) {
            return false;
        }
        if (getEtapeActuelle().isEtapeTerminee()) {
            this.etapeActuelle++;
            return true;
        }
        return false;
    }

    // Ajoute les boolean diff à une étape
    public void addEtape(Etape e) {
        this.etapes.add(e);
        Map<Difficulte, Boolean> diffValidation = new HashMap<>();
        diffValidation.put(Difficulte.FACILE, false);
        diffValidation.put(Difficulte.NORMAL, false);
        diffValidation.put(Difficulte.DIFFICILE, false);
        this.validation.put(etapes.size() - 1, diffValidation);
    }

    // Valide un défi met un boolean d'un défi à true
    public void validerDefi(int numEtape, Difficulte difficulte) {
        if (validation.containsKey(numEtape)) {
            validation.get(numEtape).put(difficulte, true);
            Etape etape = etapes.get(numEtape);
            Defi defi = etape.getDefi(difficulte);
            if (defi != null) {
                defi.defiTermine();
            }
        }
    }

    // Affiche une étape
    public int afficherEtape() {
        Etape etape = getEtapeActuelle();
        if (etape == null) {
            return -1;
        } else {
            return this.etapeActuelle;
        }
    }

    // Affiche une difficulté
    public String afficherDifficulte() {
        Etape etape = getEtapeActuelle();
        if (etape == null) {
            return "Pas d'étape disponible";
        }
        Difficulte[] ordreDifficultes = {Difficulte.FACILE, Difficulte.NORMAL, Difficulte.DIFFICILE};
        for (Difficulte diff : ordreDifficultes) {
            boolean complete = validation.get(this.etapeActuelle).get(diff);
            if (!complete) {
                return diff.toString();
            }
        }
        return "Aucune difficulté en cours";
    }

    // Récupère tous les boolean de chaque étape
    public boolean[] recupererBooleens() {
        int totalBooleens = etapes.size() * 3;
        boolean[] booleens = new boolean[totalBooleens];
        int index = 0;

        for (int i = 0; i < etapes.size(); i++) {
            Map<Difficulte, Boolean> diffValidation = validation.get(i);
            booleens[index++] = diffValidation.get(Difficulte.FACILE);
            booleens[index++] = diffValidation.get(Difficulte.NORMAL);
            booleens[index++] = diffValidation.get(Difficulte.DIFFICILE);
        }

        return booleens;
    }
    // Récupère les boolean des étapes 
    public boolean[] recupererEtapeValider(boolean[] booleens) {
        if (booleens.length == 0 || booleens.length % 3 != 0) {
            System.err.println("Le nombre de booléens n'est pas divisible par 3 ou le tableau est vide.");
            return new boolean[0];
        }

        int nombreEtapes = booleens.length / 3;
        boolean[] resultat = new boolean[nombreEtapes];

        for (int i = 0; i < nombreEtapes; i++) {
            int index = i * 3;
            resultat[i] = booleens[index] && booleens[index + 1] && booleens[index + 2];
        }

        return resultat;
    }
}