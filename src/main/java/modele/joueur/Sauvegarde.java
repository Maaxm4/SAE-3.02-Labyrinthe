package modele.joueur;

import modele.labyrinthe.Difficulte;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Sauvegarde {
    private static final String PATH_FILE_CSV = "profil_joueur.csv";
    private static final String DATA_FOLDER = "data";
    private static final String FILE_SER = "profil_joueur.ser";

    public static void sauvegarderProfil(Joueur joueur, Progression progression) {
        File csvFile = new File(PATH_FILE_CSV);
        List<String> lines = new ArrayList<>();
        boolean updated = false;

        // Lire les lignes existantes
        if (csvFile.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(csvFile))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split(";");
                    if (parts.length > 0 && parts[0].equals(joueur.getNom())) {
                        // Remplacer la ligne pour ce joueur
                        lines.add(buildCsvLine(joueur, progression));
                        updated = true;
                    } else {
                        lines.add(line);
                    }
                }
            } catch (IOException ioe) {
                System.err.println("Erreur lors de la lecture du fichier CSV : " + ioe.getMessage());
            }
        }

        // Si le joueur n'existait pas, ajouter une nouvelle ligne
        if (!updated) {
            lines.add(buildCsvLine(joueur, progression));
        }

        // Réécrire le fichier CSV
        try (PrintWriter writer = new PrintWriter(new FileWriter(PATH_FILE_CSV))) {
            for (String line : lines) {
                writer.println(line);
            }
            System.out.println("Sauvegarde du profil et de l'avancement réussie dans " + PATH_FILE_CSV);
        } catch (IOException ioe) {
            System.err.println("Erreur lors de la sauvegarde du profil : " + ioe.getMessage());
        }
    }

    // Méthode utilitaire pour construire la ligne CSV
    private static String buildCsvLine(Joueur joueur, Progression progression) {
        StringBuilder sb = new StringBuilder();
        sb.append(joueur.getNom()).append(";")
          .append(joueur.getMotDePasse()).append(";")
          .append(joueur.getScore()).append(";");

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
        return sb.toString();
    }
    
    // charge un profil à partir d'un fichier .csv
    public static Object[] chargerProfil(String nom, String motDePasse) {
        try (BufferedReader reader = new BufferedReader(new FileReader(PATH_FILE_CSV))) {
            String line;
            while ((line = reader.readLine()) != null) {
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

                if (savedNom.equals(nom) && verifierMotDePasse(savedMotDePasse, motDePasse)) {
                    Progression progression = new Progression();
                    Map<Integer, Map<Difficulte, Boolean>> validation = progression.getValidation();

                    if (parts.length > 3) {
                        String[] etapeParts = parts[3].split(",");
                        for (String etapePart : etapeParts) {
                            String[] keyValue = etapePart.split(":");
                            if (keyValue.length != 2) {
                                continue;
                            }
                            String key = keyValue[0].trim();
                            boolean value = Boolean.parseBoolean(keyValue[1].trim());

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

    // Creer et sauvegarde un nouverau joueur dans le .csv
    public static void creerEtSauvegarderJoueur(String nom, String motDePasse) {
        Joueur joueur = new Joueur(nom, motDePasse);
        Progression progression = new Progression();
        sauvegarderProfil(joueur, progression);
    }

    // Vérifie que le mot de passe est correcte 
    public static boolean verifierMotDePasse(String savedMotDePasse, String motDePasse) {
        return savedMotDePasse.equals(motDePasse);
    }

    // Sauvegarde le profil dans un fichier .ser
    public static void sauvegardeSer(List<Joueur> joueurs) {
        File dossier = new File(DATA_FOLDER);
        if (!dossier.exists()) {
            dossier.mkdirs();
        }

        File fichier = new File(dossier, FILE_SER);

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fichier))) {
            oos.writeObject(joueurs);
            oos.flush();
        } catch (IOException ioe) {
            System.err.println("Erreur lors de la sauvegarde : " + ioe);
        }
    }

    // Charge un profil à partir d'un fichier .ser
    public static List<Joueur> chargerSer() {
        File fichier = new File(DATA_FOLDER, FILE_SER);
        if (!fichier.exists()) {
            System.err.println("Aucun fichier existant.");
            return new ArrayList<>();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fichier))) {
            List<Joueur> listeJoueurs = (List<Joueur>) ois.readObject();
            return listeJoueurs;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erreur lors du chargement : " + e);
            return new ArrayList<>();
        }
    }

    // Ajoute un profil dans un fichier .ser
    private static void ajouterJoueurSer(Joueur joueur) {
        List<Joueur> listeJoueurs = chargerSer();
        listeJoueurs.add(joueur);
        sauvegardeSer(listeJoueurs);
    }

    // Met à jour un profil joueur dans un fichier .Ser
    public static void majJoueurSer(Joueur joueur) {
        List<Joueur> listeJoueurs = chargerSer();
        listeJoueurs.remove(joueur);
        listeJoueurs.add(joueur);
        sauvegardeSer(listeJoueurs);
    }

    public static void main(String[] args) {
        Joueur victor = new Joueur("Victor", "mdp123");
        victor.ajouterScore(500);

        Progression progression = victor.getProgression();

        for (Difficulte d : Difficulte.values()) {
            progression.validerDefi(0, d);
        }

        Sauvegarde.majJoueurSer(victor);

        List<Joueur> joueurs = Sauvegarde.chargerSer();
        System.out.println("✅ Joueurs enregistrés :");
        for (Joueur j : joueurs) {
            System.out.println(" - " + j.getNom() + " (score: " + j.getScore() + ")");
            afficherProgression(j);
        }
    }

    private static void afficherProgression(Joueur joueur) {
        Progression prog = joueur.getProgression();
        List<Etape> etapes = prog.getEtapes();
        for (int i = 0; i < etapes.size(); i++) {
            Etape e = etapes.get(i);
            System.out.print("   Étape " + (i + 1) + " : ");
            for (Difficulte d : Difficulte.values()) {
                Defi defi = e.getDefi(d);
                System.out.print(d + "=" + (defi.isTermine() ? "✔" : "✖") + " ");
            }
            System.out.println();
        }
    }

}