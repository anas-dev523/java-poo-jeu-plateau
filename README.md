# l2s4-projet-2024

Vous devez *forker* ce projet dans votre espace de travail Gitlab (bouton `Fork`) et vidéo sur le [portail](https://www.fil.univ-lille.fr/portail/index.php?dipl=L&sem=S4&ue=Projet&label=Documents)
Un unique fork doit être réalisé par équipe.

Une fois cela réalisé, supprimer ces premières lignes et remplissez les noms des membres de votre équipe.
N'oubliez pas d'ajouter les autres membres de votre équipe aux membres du projet, ainsi que votre enseignant·e (statut Maintainer).

# Equipe

- CHEBBI ANAS
- MOHAMED SALEH SALEH
- WASSIM AZAGAG
- Christian-Alexandre Amichia

# Sujet

[Le sujet 2024](https://www.fil.univ-lille.fr/~varre/portail/l2s4-projet/sujet2024.pdf)

# Livrables

## Livrable 1



### Atteinte des objectifs

### Difficultés restant à résoudre
Pour générer la Documentation,il falait executer le code:
>
`../l2s4-projet-2024$ javac -d docs src/zombicide/*.java `

>

Compilation:
>
`../l2s4-projet-2024$ javac -d classes src/zombicide/*.java`
>
Compilation des Tests:
>
`../l2s4-projet-2024$ javac -classpath testprojet.jar test/zombicide/*.java`
>

Exécuter des Tests:

>
`../l2s4-projet-2024$ java -jar testprojet.jar  zombicide.CellTest `
>

Exécuter du programme :
>
`../l2s4-projet-2024$ java  zombicide.zombicideMain int int  `
>
 Création  d'un jar executable 
 >
`../l2s4-projet-2024$ jar cvfe zombicide.jar  zombicide.zombicideMain  -C classes zombicide `
>

Exécuter du fichier jar:

>
`../l2s4-projet-2024$ java -jar   zombicide.jar`
>

## Livrable 2

### Atteinte des objectifs

### Difficultés restant à résoudre

## Livrable 3

### Atteinte des objectifs

### Difficultés restant à résoudre

## Livrable 4

### Atteinte des objectifs

### Difficultés restant à résoudre

# Journal de bord

Nous avons discuter sur l'algo de la carte ainsi que le UML .

Algorithme GenererCarte(largeur: entier, longueur: entier) -> tableau de caractères
    Déclarer carte: tableau de caractères
    Pour chaque case dans carte
        carte[case] ← 'P'  // Initialisation avec des pièces
    Fin Pour


Algorithme Diviser(carte: tableau de caractères, x: entier, y: entier, largeur: entier, longueur: entier)
    Si largeur < 5 OU longueur < 5
        Retourner  // Condition d'arrêt : on ne peut plus diviser
    Fin Si
    Appeler DiviserVerticalement(carte, x, y, largeur, longueur)  // Division verticale
    Appeler DiviserHorizontalement(carte, x, y, largeur, longueur)  // Division horizontale
    Appeler Diviser(carte, x, y, largeur/2, longueur/2)  // Division récursive (partie supérieure gauche)
    Appeler Diviser(carte, x + largeur/2, y, largeur/2, longueur/2)  // Division récursive (partie supérieure droite)
    Appeler Diviser(carte, x, y + longueur/2, largeur/2, longueur/2)  // Division récursive (partie inférieure gauche)
    Appeler Diviser(carte, x + largeur/2, y + longueur/2, largeur/2, longueur/2)  // Division récursive (partie inférieure droite)

Algorithme DiviserVerticalement(carte: tableau de caractères, x: entier, y: entier, largeur: entier, longueur: entier)
    // Division verticale aléatoire
    // (Implémentation de la division verticale)

Algorithme DiviserHorizontalement(carte: tableau de caractères, x: entier, y: entier, largeur: entier, longueur: entier)
    // Division horizontale aléatoire
    // (Implémentation de la division horizontale)

Algorithme ConstruireImmeubles(carte: tableau de caractères, x: entier, y: entier, largeur: entier, longueur: entier)
    // Construction des immeubles (remplissage des cases avec 'P')
    // (Implémentation de la construction des immeubles)

// Méthode PlacerPharmacieEtContinental pour le placement aléatoire de la pharmacie et du continental
// (Implémentation du placement aléatoire)

// Méthode AfficherCarte pour afficher la carte
// (Implémentation de l'affichage de la carte)




## Semaine 1
Nous avons commencé par reflechir sur l'elaboration du diagramme uml , reflexion sur l'aglo de la carte.

## Semaine 2
Les diagrammes UML ont été complétés et un premier essai a été réalisé concernant l'élaboration de l'algorithme. Nous avons pu commencer à créer certains classes telles ques Cell, Room, Board,Street avec les methodes associées. ainsi que classes utiles à la conception  des methodes(pour ne pas avoir trop d'erreurs) comme la classe Item.

## Semaine 3
L'algorithme a été découvert après un processus d'analyse approfondie, ce qui a été suivi par la création méthodique des différentes classes nécessaires dans l'environnement de développement Eclipse. Ensuite nous avons finis les classes qui vont permettre de générer le plateau.
## Semaine 4
"Des avancements notables ont été accomplis dans le codage des différentes classes, incluant le développement de la classe  main et de la classe de test. On a tester mais nous avons un problème sur l'Eclipse qui nous dit(Cette erreur se produit généralement lorsque nous essayons d'exécuter un programme Java compilé avec une version plus récente de Java que celle installée sur notre système.)

## Semaine 5

## Semaine 6

## Semaine 7

## Semaine 8

## Semaine 9

## Semaine 10

## Semaine 11

## Semaine 12
