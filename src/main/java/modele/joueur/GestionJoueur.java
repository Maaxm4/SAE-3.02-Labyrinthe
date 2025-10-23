package modele.joueur;

import java.io.*;
import java.util.*;

public class GestionJoueur implements Serializable{
    private static final String PATH_FILE = "."+ File.separator+"data"+File.separator+"joueurs.csv";

    /* Sauvegarde des joueurs */
    public static void sauvegarderJoueurs(List<Joueur> joueurs) {

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(PATH_FILE))) {
            oos.writeObject(joueurs);
            System.out.println("Sauvergarde réussie");
        } catch (IOException ioe) {
            System.err.println("Erreur dans la sauvegarde des joueurs : " + ioe);
        }
    }

    /* Récupération des joueurs */
    public static List<Joueur> chargerJoueurs(){
        List<Joueur> joueurs = new ArrayList<>();
        File fichier = new File(PATH_FILE);

        if(!fichier.exists()){
            System.out.println("Le fichier est introuvable");
            return joueurs;
        }

        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fichier))){
            joueurs = (List<Joueur>) ois.readObject();
        }catch (IOException ioe){
            System.err.println("Erreur de chargement : "+ioe);
        }catch (ClassNotFoundException cnfe){
            System.err.println("Erreur dans la conversion des données : ");
        }
        return joueurs;
    }
}
