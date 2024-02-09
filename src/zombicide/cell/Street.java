package zombicide;

public class Street extends Cell {
	protected Sewer sewer;

	public Street(int x, int y) {
		super(x, y);
		sewer= new Sewer;
		// TODO Auto-generated constructor stub
	}
	
	public void isSewerStreet () {
		// on a besion de la methode issewer dans Sweer
		sewer.isSewer;
	}
	/*
	 * check if we can search in the place 
	 * @return false
	 */
	public boolean CanBeSearched() {
		return false;
	}
	
	/*
	 * @return the continental acronym
	 */
	public String toString (){
		return "S";
	}
	

}
