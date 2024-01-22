Fonction construire_plateau(largeur, longueur):
    Si largeur < 5 ou longueur < 5:
        Retourner "Impossible de construire un plateau de jeu de cette taille."
    Sinon:
        Retourner construire_plateau_recursif(largeur, longueur)

Fonction construire_plateau_recursif(largeur, longueur):
    Si largeur == 5 et longueur == 5:
        Retourner plateau_entrainement()
    Sinon:
        Si largeur > longueur:
            Diviser le plateau en deux parties de largeur aléatoire
        Sinon:
            Diviser le plateau en deux parties de longueur aléatoire
        Pour chaque partie:
            Si la largeur ou la longueur est inférieure à 5:
                Ajouter une rue au bord de la partie
            Sinon:
                Appeler construire_plateau_recursif() sur la partie
        Placer les portes aléatoirement dans les pièces
        Placer les survivants sur le carrefour principal
        Placer les bouches d'égout aux extrémités des deux rues principales
        Placer la pharmacie et le continental aléatoirement
        Retourner le plateau de jeu
