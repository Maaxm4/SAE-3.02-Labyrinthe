package modele.joueur;

import modele.labyrinthe.Difficulte;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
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
    private static final String PATH_FILE_CSV = "profil_joueur.csv";

    /*---Constructeurs---*/
    public Progression(List<Etape> etapes, int etapeActuelle) {
        if(etapes==null){
            this.etapes= new ArrayList<>();
            this.etapeActuelle = 0;
        }else{
            this.etapes = etapes;
            this.etapeActuelle = etapeActuelle;
        }

        this.validation = new HashMap<>();
        // Initialiser le tableau de validation pour chaque étape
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
        // Ajouter des étapes avec dimensions prédéfinies
        this.addEtape(new Etape(10, 10)); // Étape 1 : 10x10
        this.addEtape(new Etape(20, 20)); // Étape 2 : 20x20
        this.addEtape(new Etape(40, 40)); // Étape 2 : 40x40
        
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

    public void addEtape(Etape e) {
        this.etapes.add(e);
       
        Map<Difficulte, Boolean> diffValidation = new HashMap<>();
        diffValidation.put(Difficulte.FACILE, false);
        diffValidation.put(Difficulte.NORMAL, false);
        diffValidation.put(Difficulte.DIFFICILE, false);
        this.validation.put(etapes.size() - 1, diffValidation);
    }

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

    public int afficherEtape(){

        Etape etape = getEtapeActuelle();
        if(etape==null){
            return -1;

        }else {
            return this.etapeActuelle;
        }
    }

    public String afficherDifficulte(){

        Etape etape = getEtapeActuelle();
        if(etape == null){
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

    public boolean[] recupererBooleens() {
    try (BufferedReader reader = new BufferedReader(new FileReader(PATH_FILE_CSV))) {
        String line;
        while ((line = reader.readLine()) != null) {
            // Séparer la ligne en parties (nom;motdepasse;score;etapes)
            String[] parts = line.split(";");
            if (parts.length < 4) {
                System.err.println("Format de fichier CSV invalide : pas assez de champs.");
                continue;
            }

            // Extraire la partie des étapes
            String[] etapeGroups = parts[3].split(","); // Séparer les groupes d'étapes par ,
            int totalBooleens = etapeGroups.length * 3; // Chaque groupe contient 3 booléens (facile, normal, difficile)
            boolean[] booleens = new boolean[totalBooleens];
            int index = 0;

            // Parcourir chaque groupe d'étapes
            for (String etapeGroup : etapeGroups) {
                String[] etapeParts = etapeGroup.split(";"); // Séparer les booléens dans un groupe par ;
                if (etapeParts.length != 3) {
                    System.err.println("Format invalide pour le groupe d'étapes : " + etapeGroup);
                    continue;
                }

                // Extraire les booléens pour facile, normal, difficile
                for (String etapePart : etapeParts) {
                    String[] keyValue = etapePart.split(":");
                    if (keyValue.length != 2) {
                        System.err.println("Format invalide pour l'entrée : " + etapePart);
                        continue;
                    }

                    try {
                        boolean value = Boolean.parseBoolean(keyValue[1].trim());
                        booleens[index] = value;
                        index++;
                    } catch (Exception e) {
                        System.err.println("Erreur lors du parsing du booléen pour : " + etapePart);
                    }
                }
            }

            return booleens;
        }
        System.err.println("Aucune ligne valide trouvée dans le fichier CSV.");
        return new boolean[0];
    } catch (IOException ioe) {
        System.err.println("Erreur lors de la lecture du fichier CSV : " + ioe.getMessage());
        return new boolean[0];
    }
}

   public boolean[] recupererEtapeValider(boolean[] booleens) {
        // Vérifier si le nombre de booléens est divisible par 3
        if (booleens.length == 0 || booleens.length % 3 != 0) {
            System.err.println("Le nombre de booléens n'est pas divisible par 3 ou le tableau est vide.");
            return new boolean[0];
        }

        // Calculer le nombre d'étapes
        int nombreEtapes = booleens.length / 3;
        boolean[] resultat = new boolean[nombreEtapes];

        // Parcourir chaque groupe de 3 booléens
        for (int i = 0; i < nombreEtapes; i++) {
            int index = i * 3;
            // Une étape est validée si facile, normal et difficile sont tous true
            resultat[i] = booleens[index] && booleens[index + 1] && booleens[index + 2];
        }

        return resultat;
    }


}