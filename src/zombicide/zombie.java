package zombicide;

public class zombie {
	class Zombie extends Acteur {
	    private TypeZombie type;

	    public Zombie(String nom, int pointsDeVie, Zone emplacementActuel, TypeZombie type) {
	        super(nom, pointsDeVie, emplacementActuel);
	        this.type = type;
	    }

	    // Méthodes spécifiques aux zombies
	    // ...
	}

}
