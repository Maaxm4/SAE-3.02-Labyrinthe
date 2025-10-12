---
title: SAE S3.02 - Rapport Analyse
subtitle: Groupe J1
author: Eva CHEN, Maxence MANGIN, Antoine USAL, Loïse VIGNERON
date: 07/10/2025
---

# *Equipe et organisation du travail* 

Le rapport ci-après décrira le travail réalisé par le **_Groupe J1_** lors de la réalisation de la SAE 3.02.
Celui est composé des membres suivants : 
- Eva CHEN : 
- Maxence MANGIN : 
- Antoine USAL : 
- Loïse VIGNERON : 

# *Cas d'utilisation* 

Dans le but de mener à bien cette SAE, nous avons dans un premier temps établit un diagramme de cas d'utilisation.  

![Diagramme de cas d'utilisation](./img/DiagCas.png "Diagramme de cas d'utilisation")

Suite à ce *diagramme de cas d'utilisation*, nous pouvons décrire, dans un second temps, les *fiches techniques* suivantes :
___
**Système :** Jeu de labyrinthe  
**Cas d'utilisation :** Charger un profil  
  
**Acteur principal :** Joueur  
**Déclencheur :** /  
**Autres acteurs :** /  
  
**Préconditions :** Le joueur a déjà créé un profil auparavant.  
**Garanties en cas de succès :** Chargement du profil du joueur.  
**Garanties minimales :** Le système ne change pas d'état.  
  
**Scénario nominal :** 
1. Le joueur sélectionne "Charger une partie".  
2. Le système affiche un champ de renseignement. 
3. Le joueur s'identifie en renseignant son pseudonyme dans le champ.  
4. Le système charge son profil et lui propose le "Mode Progression".  
  
**Scénario alternatif :**  
(A) Le profil n'est pas retrouvé. 
4. (A) Le système affiche une erreur et propose au joueur de se créer un nouveau profil.  
  
---
**Système :** Jeu de labyrinthe  
**Cas d'utilisation :** Afficher la progression

**Acteur principal :** Joueur  
**Déclencheur :** /  
**Autres acteurs :** /

**Préconditions :** Le joueur a créé ou chargé un profil.  
**Garanties en cas de succès :** La progression du joueur est affichée.  
**Garanties minimales :** Le système ne change pas d'état.

**Scénario nominal :**
1. Le joueur sélectionne "Mode Progression".
2. Le système affiche les différentes étapes validées et non validées. 
  
---
**Système :** Jeu de labyrinthe  
**Cas d'utilisation :** Lancer une partie en "Mode Progression"

**Acteur principal :** Joueur  
**Déclencheur :** /  
**Autres acteurs :** /

**Préconditions :** Le joueur a déjà créé un profil auparavant.  
**Garanties en cas de succès :** Une partie en "Mode Progression" est lancée.  
**Garanties minimales :** Le système ne change pas d'état.

**Scénario nominal :**
1. Le joueur sélectionne "Mode Progression".
2. Le système affiche les différentes étapes.
3. Le joueur choisit soit une ancienne étape, soit la prochaine étape à valider.
4. Le système affiche les 3 niveaux de l'étape.
5. Le joueur choisit un des 3 niveaux. 
6. Le système lance la partie.

**Scénario alternatif :**  
(A) Le mode progression ne charge pas.
2. (A) Le système affiche un message d'erreur et renvoie le joueur sur le menu d'accueil.  
  
--- 
**Système :** Jeu de labyrinthe  
**Cas d'utilisation :** Déplacer le joueur dans le labyrinthe

**Acteur principal :** Joueur  
**Déclencheur :** /  
**Autres acteurs :** /

**Préconditions :** Le joueur a lancé une partie (peu importe c'est en "Mode Libre" ou "Mode Progression").  
**Garanties en cas de succès :** Le joueur peut se déplacer dans la direction voulue.  
**Garanties minimales :** Le système ne change pas d'état.

**Scénario nominal :**
1. Le joueur sélectionne une direction (Haut/Bas/Droite/Gauche).
2. Le système affiche la nouvelle position en déplaçant le 'pion' du joueur dans la direction voulue.
  
**Scénario alternatif :**  
(A) Le pion ne se déplace pas dans la bonne direction.
--- 

Suite à ces fiches techniques, des prototypes de l'interface ont pu être réalisés :   
  
*INSERER IMG PROTOTYPES* 
  
# *Diagramme de classes* 

Enfin, grâce au *diagramme d'utilisation* et aux *fiches techniques*, un *diagramme de classes* a pu être établi 
afin qu'il puisse répondre aux besoins demandés lors du **Jalon 1** de cette SAE. 



  






