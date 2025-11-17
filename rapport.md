
# Rapport 

## 1.Investissement dans le projet

Le groupe J1 est composé de **CHEN Eva**, **MANGIN Maxence**, **VIGNERON Loïse**, **USAL Antoine**. Pour ce qui est de l'investissement de chaque membre, respectivement *24%* pour CHEN Eva, *27%* pour MANGIN Maxence, *26%* pour VIGNERON Loïse et *23%* pour USAL Antoine.

## 2.Structures de données pour les labyrinthes

Pour ce qui est des labyrinthes aléatoirs, nous avons utilisé **un tableau bidimensionnel** `Case[][] grille` d'objets `Case`, où chaque case représente une cellule avec des attributs de coordonnées, si c'est un mur ou un chemin. Cette structure est implémentée dans la classe `Labyrinthe`. Pour les labyrinthes parfaits, nous avons utilisé **deux tableaux bidimensionnels** de booléens : 
- `boolean[][] mursVerticaux`
- `boolean[][] mursHorizontaux`
Cette structure est implémentée dans la classe `LabyrintheParfait`. Nous avons décidé de ne pas utiliser d'autres stuctures, car celle du TP étaient plus **efficace**, cela nous a permit de nous concentrer sur d'autres points.

## 3.Algorithmes de génération

- Pseudo-code de l'algorithme **Labyrinthes Aléatoires** : 

GénérerCheminGaranti(coordEntree) → liste<Case> chemin
    courant ← case à coordEntree
    ajouter courant au chemin
    tant que y < HAUTEUR-2
        voisinsValides ← voisins (bas, droite, gauche) internes, non présents dans chemin
        si voisinsValides non vide
            suivant ← choix aléatoire parmi voisinsValides
            ajouter suivant au chemin
            courant ← suivant
        sinon
            backtrack : retirer dernier élément du chemin
    fixer coordSortie juste sous la dernière case du chemin
    retourner chemin

Ensuite dans `genererAlea(largeur, hauteur, pourcentageMurs)` :

Toutes les cases du chemin garanti → `setMur(false)`
Bordures extérieures → murs
Cases internes non chemin → mur avec probabilité = pourcentageMurs

Structures utilisées : `ArrayList<Case>` pour le chemin, `Case[][]` pour la grille.
Implémentation : méthode `genererAlea` dans `GenererLabyrinthe.java` qui appelle` Parcours.genererChemin()`.

- Pseudo-code de l'algorithme **Labyrinthes Parfaits** :

GénérerLabyrintheParfait(largeur, hauteur)
    tous les murs verticaux et horizontaux ← true
    choisir coordEntree aléatoire sur ligne du haut
    visite[coordEntree] ← true
    pile.empiler(coordEntree)
    tant que pile non vide
        courant ← pile.sommet()
        voisins ← liste des 4 voisins non visités et dans les limites
        si voisins non vide
            voisin ← choix aléatoire parmi voisins
            enleverMur(courant, voisin)
            visite[voisin] ← true
            pile.empiler(voisin)
        sinon
            pile.dépiler()
    choisir coordSortie aléatoire sur ligne du bas

Structures utilisées : deux tableaux booléens pour les murs, `boolean[][] visite`, `Stack<int[]>` pour la pile.
Justification : les tableaux booléens sont extrêmement **compacts** et **rapides**.
Implémentation : méthode statique `genererParfait(largeur, hauteur, distanceMin)` dans `GenererLabyrinthe.java`.

## 4.Efficacité

#### 4.1 Labyrinthes aléatoires – influence du pourcentage de murs 

| n    | Taille (n × 2n)  | 20 % de murs (ms) | 30 % de murs (ms) | 50 % de murs (ms) |
|------|------------------|-------------------|-------------------|-------------------|
| 20   | 20 × 40          |                   |                   |                   |
| 50   | 50 × 100         |                   |                   |                   |
| 100  | 100 × 200        |                   |                   |                   |
| 200  | 200 × 400        |                   |                   |                   |
| 400  | 400 × 800        |                   |                   |                   |

**Observation** : 

#### 4.2 Labyrinthes parfaits – comparaison des structures de données (3pt)

| n    | Taille (n × 2n)  | Structure TP2<br>2 tableaux booléens (ms)  | Structure Case[][] (ms)  | Gain |
|------|------------------|--------------------------------------------|--------------------------|------|
| 20   | 20 × 40          |                                            |                          |      |
| 50   | 50 × 100         |                                            |                          |      |
| 100  | 100 × 200        |                                            |                          |      |
| 200  | 200 × 400        |                                            |                          |      |
| 400  | 400 × 800        |                                            |                          |      |

**Conclusion** :  

## 5.Complément et Bilan
