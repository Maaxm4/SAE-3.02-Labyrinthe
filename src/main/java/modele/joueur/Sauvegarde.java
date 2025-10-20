package modele.joueur;

import modele.labyrinthe.Difficulte;
import java.io.*;
import java.util.*;

public class Sauvegarde {
    private static final String PATH_FILE = "." + File.separator + "data" + File.separator + "save.csv";

    /* Sauvegarde du profil et de l'avancement du joueur dans un fichier CSV */
    public static void sauvegarderProfil(Joueur joueur, Progression progression) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(PATH_FILE))) {
            // Sauvegarde des informations du joueur
            writer.write(joueur.getNom() + "," + joueur.getScore());
            writer.newLine();

            // Sauvegarde des étapes et des défis
            List<Etape> etapes = progression.getEtapes();
            Map<Integer, Map<Difficulte, Boolean>> validation = progression.getValidation();
            for (int i = 0; i < etapes.size(); i++) {
                Etape etape = etapes.get(i);
                Map<Difficulte, Boolean> diffValidation = validation.get(i);
                writer.write(i + "," + etape.getLargeur() + "," + 
                            etape.getHauteur() + "," + 
                            diffValidation.get(Difficulte.DIFFICILE) + "," + 
                            diffValidation.get(Difficulte.NORMAL) + "," + 
                            diffValidation.get(Difficulte.FACILE));
                writer.newLine();
            }
            System.out.println("Sauvegarde du profil et de l'avancement réussie dans " + PATH_FILE);
        } catch (IOException ioe) {
            System.err.println("Erreur lors de la sauvegarde du profil : " + ioe.getMessage());
        }
    }

}