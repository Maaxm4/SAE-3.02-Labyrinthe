package modele.joueur;

import modele.labyrinthe.Difficulte;
import java.io.*;
import java.util.*;

public class Sauvegarde {
    private static final String PATH_FILE = "." + File.separator + "data" + File.separator + "profil_joueur.ser";


        public static void sauvegarderProfil(Joueur joueur, Progression progression) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(PATH_FILE))) {
            // Sérialisation des objets Joueur et Progression
            oos.writeObject(joueur);
            oos.writeObject(progression);
            System.out.println("Sauvegarde du profil et de l'avancement réussie dans " + PATH_FILE);
        } catch (IOException ioe) {
            System.err.println("Erreur lors de la sauvegarde du profil : " + ioe.getMessage());
        }
    }
}

