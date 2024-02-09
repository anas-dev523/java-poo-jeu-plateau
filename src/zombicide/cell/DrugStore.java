package zombicide.cell;

public class DrugStore extends Room {
	protected int Phial ;
	
	public DrugStore (int x,int y) {
		super(x,y);
		this.Phial= 0;
	}
	
	public boolean CanBeSearched() {
		return true;
	}
	public void entreSurvivor() {
		/*
		 * Lorsque un survivor entre un fiole est cree
		 */
		this.Phial ++;
	}
	public void takePhial() {
		/*Prendre le fiole à faire*/
		this.Phial --; // Initialisation du nombre de fiole a Zero
		
	}
	public String toString () {
		return "D";
	}
}
