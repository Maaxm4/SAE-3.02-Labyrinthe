package modele.joueur;

import modele.labyrinthe.Difficulte;
import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Sauvegarde {
    private static final String PATH_FILE_CSV = "profil_joueur.csv";
    private static final String DATA_FOLDER = "data";
    private static final String FILE_SER = "profil_joueur.ser";

    public static void sauvegarderProfil(Joueur joueur, Progression progression) {
    try (PrintWriter writer = new PrintWriter(new FileWriter(PATH_FILE_CSV, true))) {
        // Construire la chaîne au format demandé
        StringBuilder sb = new StringBuilder();
        sb.append(joueur.getNom()).append(";")
          .append(joueur.getMotDePasse()).append(";")
          .append(joueur.getScore()).append(";");

        // Écrire l'état de validation pour chaque étape et difficulté
        Map<Integer, Map<Difficulte, Boolean>> validation = progression.getValidation();
        for (int i = 0; i < progression.getEtapes().size(); i++) {
            Map<Difficulte, Boolean> diffValidation = validation.get(i);
            sb.append("etape ").append(i + 1).append(" facile:")
              .append(diffValidation.get(Difficulte.FACILE)).append(";");
            sb.append("etape ").append(i + 1).append(" normal:")
              .append(diffValidation.get(Difficulte.NORMAL)).append(";");
            sb.append("etape ").append(i + 1).append(" difficile:")
              .append(diffValidation.get(Difficulte.DIFFICILE));
            if (i < progression.getEtapes().size() - 1) {
                sb.append(",");
            }
        }

        writer.println(sb.toString());
        System.out.println("Sauvegarde du profil et de l'avancement réussie dans " + PATH_FILE_CSV);
    } catch (IOException ioe) {
        System.err.println("Erreur lors de la sauvegarde du profil : " + ioe.getMessage());
    }
}

    public static Object[] chargerProfil(String nom, String motDePasse) {
        try (BufferedReader reader = new BufferedReader(new FileReader(PATH_FILE_CSV))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Parser la ligne
                String[] parts = line.split(";");
                if (parts.length < 3) {
                    System.err.println("Format de fichier CSV invalide pour une ligne.");
                    continue;
                }

                String savedNom = parts[0];
                String savedMotDePasse = parts[1];
                int score;
                try {
                    score = Integer.parseInt(parts[2]);
                } catch (NumberFormatException e) {
                    System.err.println("Erreur de format pour le score : " + e.getMessage());
                    continue;
                }

                // Vérification du nom et du mot de passe
                if (savedNom.equals(nom) && verifierMotDePasse(savedMotDePasse, motDePasse)) {
                    // Créer une nouvelle progression
                    Progression progression = new Progression();
                    Map<Integer, Map<Difficulte, Boolean>> validation = progression.getValidation();

                    // Les étapes et difficultés
                    if (parts.length > 3) {
                        String[] etapeParts = parts[3].split(",");
                        for (String etapePart : etapeParts) {
                            String[] keyValue = etapePart.split(":");
                            if (keyValue.length != 2) {
                                continue;
                            }
                            String key = keyValue[0].trim();
                            boolean value = Boolean.parseBoolean(keyValue[1].trim());

                            // Extraire numéro d'étape et difficulté
                            if (key.startsWith("etape ")) {
                                String[] keyParts = key.split(" ");
                                if (keyParts.length != 3) {
                                    continue;
                                }
                                int etapeNum = Integer.parseInt(keyParts[1]) - 1;
                                String diffStr = keyParts[2].toUpperCase();
                                Difficulte diff;
                                try {
                                    diff = Difficulte.valueOf(diffStr);
                                } catch (IllegalArgumentException e) {
                                    continue;
                                }

                                if (validation.containsKey(etapeNum)) {
                                    validation.get(etapeNum).put(diff, value);
                                    if (value) {
                                        progression.validerDefi(etapeNum, diff);
                                    }
                                }
                            }
                        }
                    }

                    // Créer le joueur avec les données chargées
                    Joueur joueur = new Joueur(nom, progression, score, motDePasse);
                    System.out.println("Chargement du profil et de l'avancement réussi pour " + nom);
                    return new Object[]{joueur, progression};
                }
            }
            System.out.println("Nom ou mot de passe incorrect.");
            return new Object[]{null, null};
        } catch (FileNotFoundException fnfe) {
            System.err.println("Fichier CSV non trouvé : " + fnfe.getMessage());
        } catch (IOException ioe) {
            System.err.println("Erreur lors du chargement du profil : " + ioe.getMessage());
        }

        return new Object[]{null, null};
    }

    public static void creerEtSauvegarderJoueur(String nom, String motDePasse) {
        // Création d'un nouveau joueur avec des valeurs par défaut
        Joueur joueur = new Joueur(nom, motDePasse);
        Progression progression = new Progression();
        // Sauvegarde du joueur et de sa progression
        sauvegarderProfil(joueur, progression);
    }

    public static boolean verifierMotDePasse(String savedMotDePasse, String motDePasse) {
        return savedMotDePasse.equals(motDePasse);
    }

    /* SERIALISATION */
    public static void sauvegardeSer(List<Joueur> joueurs){
        File dossier = new File(DATA_FOLDER);
        if(!dossier.exists()){
            dossier.mkdirs();
        }

        File fichier = new File(dossier,FILE_SER);

        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fichier))){
            oos.writeObject(joueurs);
            oos.flush();
        }catch (IOException ioe){
            System.err.println("Erreur lors de la sauvegarde : " + ioe);
        }
    }

    public static List<Joueur> chargerSer(){
        File fichier=new File(DATA_FOLDER,FILE_SER);
        if(!fichier.exists()){
            System.err.println("Aucun fichier existant.");
            return new ArrayList<>();
        }

        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fichier))){
            List<Joueur> listeJoueurs = (List<Joueur>) ois.readObject();
            return listeJoueurs;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erreur lors du chargement : " + e);
            return new ArrayList<>();
        }

    }

    private static void ajouterJoueurSer(Joueur joueur){
        List<Joueur> listeJoueurs = chargerSer();
        listeJoueurs.add(joueur);
        sauvegardeSer(listeJoueurs);
    }

    public static void majJoueurSer(Joueur joueur){ // fonction à utiliser pour enregistrer un joueur (car contrôle si déjà existant ou non!)
        List<Joueur> listeJoueurs= chargerSer();
        boolean trouve = false;
        int cpt=0;

        listeJoueurs.remove(joueur); // on supprime l'ancien profil

        listeJoueurs.add(joueur); // on rajoute celui actualisé

        sauvegardeSer(listeJoueurs);
    }


}