package modele.joueur;

import modele.labyrinthe.Difficulte;

public class Main {
    public static void main(String[] args) {
        String nom = "Antoine";
        String motDePasse = "Antoine";

        // === ÉTAPE 1 : Créer un joueur et simuler une progression ===
        System.out.println("Création du joueur : " + nom);
        Sauvegarde.creerEtSauvegarderJoueur(nom, motDePasse);

        // Charger pour modifier
        Object[] resultat = Sauvegarde.chargerProfil(nom, motDePasse);
        Joueur joueur = (Joueur) resultat[0];
        Progression progression = (Progression) resultat[1];

        if (joueur == null || progression == null) {
            System.out.println("Échec du chargement initial.");
            return;
        }

        // Simuler la complétion de défis
        progression.validerDefi(0, Difficulte.FACILE);     // Étape 1 facile
        progression.validerDefi(0, Difficulte.NORMAL);     // Étape 1 normal
        progression.validerDefi(0, Difficulte.DIFFICILE);  // Étape 1 difficile (Étape 1 entièrement validée)
        progression.validerDefi(1, Difficulte.NORMAL);     // Étape 2 normal seulement
        joueur.ajouterScore(250);

        // Sauvegarder les modifications
        Sauvegarde.sauvegarderProfil(joueur, progression);
        System.out.println("Progression mise à jour et sauvegardée dans profil_joueur.csv\n");

        // === ÉTAPE 2 : Récupérer les booléens directement depuis le CSV via Progression ===
        System.out.println("Lecture des booléens depuis le fichier CSV...");
        boolean[] booleens = progression.recupererBooleens();

        if (booleens.length == 0) {
            System.out.println("Aucun booléen récupéré. Vérifiez le fichier CSV.");
            return;
        }

        // Afficher les booléens bruts
        System.out.println("Booléens lus depuis le CSV (facile, normal, difficile) :");
        for (int i = 0; i < booleens.length; i++) {
            int etape = (i / 3) + 1;
            String diff = switch (i % 3) {
                case 0 -> "facile";
                case 1 -> "normal";
                case 2 -> "difficile";
                default -> "";
            };
            System.out.printf("  Étape %d %s : %b%n", etape, diff, booleens[i]);
        }

        // === ÉTAPE 3 : Vérifier quelles étapes sont entièrement validées ===
        System.out.println("\nVérification des étapes entièrement validées...");
        boolean[] etapesValidees = progression.recupererEtapeValider(booleens);

        if (etapesValidees.length == 0) {
            System.out.println("Erreur : nombre de booléens non divisible par 3.");
        } else {
            System.out.println("Étapes entièrement validées (facile + normal + difficile) :");
            for (int i = 0; i < etapesValidees.length; i++) {
                String status = etapesValidees[i] ? "Validée" : "Non validée";
                System.out.printf("  Étape %d : %s%n", (i + 1), status);
            }
        }

        // === Résumé final ===
        System.out.println("\nRésumé :");
        System.out.println("Joueur : " + joueur.getNom());
        System.out.println("Score : " + joueur.getScore());
        System.out.println("Étape actuelle : " + progression.getIntEtapeActuelle());
        System.out.println("Prochaine difficulté : " + progression.afficherDifficulte());
        System.out.println(progression.recupererBooleens().length);
    }
}