Procédure GénérerCarte(longueur, largeur)
    Pour chaque case dans plateauDeJeu:
        case.type <- NORMAL // Initialiser toutes les cases comme des cases normales

    PlacerZonesSpeciales() // Placer aléatoirement les zones spéciales comme la pharmacie, le continental, etc.

    Pour chaque rue dans le plateauDeJeu:
        OuvrirPortes(rue) // Ouvrir les portes des rues


FinProcédure

Procédure PlacerZonesSpeciales()
    Placer aléatoirement la pharmacie sur la carte
    Placer aléatoirement le continental sur la carte
    Placer aléatoirement d'autres zones spéciales si nécessaire
FinProcédure

Procédure OuvrirPortes(rue)
    Pour chaque case dans la rue:
        Si case est à l'extrémité de la rue:
            Ouvrir la porte menant à la rue adjacente
FinProcédure
