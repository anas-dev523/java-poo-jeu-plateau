package zombicide;

import javax.swing.JList;

import zombicide.acteur.Acteur;

public class survivants {
	class Survivant extends Acteur {
	    private int niveauExpertise;
	    private Equipement equipementEnMain;
	    private JList<Equipement> sacADos;

	    public Survivant(String nom, int pointsDeVie, Zone emplacementActuel) {
	        super(nom, pointsDeVie, emplacementActuel);
	        // Initialisation des autres attributs spécifiques aux survivants
	    }

	    // Méthodes spécifiques aux survivants
	    // ...

}
