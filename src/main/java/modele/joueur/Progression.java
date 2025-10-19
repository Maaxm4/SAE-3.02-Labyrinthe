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
    private Map<Integer, Map<Difficulte, Boolean>> validation; // Tableau de validation

    /*---Constructeurs---*/
    public Progression(List<Etape> etapes, int etapeActuelle) {
        this.etapes = etapes;
        this.etapeActuelle = etapeActuelle;
        this.validation = new HashMap<>();
        // Initialiser le tableau de validation pour chaque étape
        for (int i = 0; i < etapes.size(); i++) {
            Map<Difficulte, Boolean> diffValidation = new HashMap<>();
            diffValidation.put(Difficulte.FACILE, false);
            diffValidation.put(Difficulte.NORMAL, false);
            diffValidation.put(Difficulte.DIFFICILE, false);
            this.validation.put(i, diffValidation);
        }
    }

    public Progression() {
        this(new ArrayList<>(), 0);
        // Ajouter des étapes avec dimensions prédéfinies
        this.addEtape(new Etape(10, 10)); // Étape 1 : 10x10
        this.addEtape(new Etape(15, 15)); // Étape 2 : 15x15
        // Ajouter d'autres étapes si nécessaire (par exemple, 20x20)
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
            return false; // Impossible d'avancer
        }
        if (getEtapeActuelle().isEtapeTerminee()) {
            this.etapeActuelle++;
            return true;
        }
        return false; // L'étape actuelle n'est pas terminée
    }

    public void addEtape(Etape e) {
        this.etapes.add(e);
        // Ajouter une entrée dans le tableau de validation
        Map<Difficulte, Boolean> diffValidation = new HashMap<>();
        diffValidation.put(Difficulte.FACILE, false);
        diffValidation.put(Difficulte.NORMAL, false);
        diffValidation.put(Difficulte.DIFFICILE, false);
        this.validation.put(etapes.size() - 1, diffValidation);
    }

    public void validerDefi(int numEtape, Difficulte difficulte) {
        if (validation.containsKey(numEtape)) {
            validation.get(numEtape).put(difficulte, true);
            // Mettre à jour l'état du Defi correspondant
            Etape etape = etapes.get(numEtape);
            Defi defi = etape.getDefi(difficulte);
            if (defi != null) {
                defi.defiTermine();
            }
        }
    }
}