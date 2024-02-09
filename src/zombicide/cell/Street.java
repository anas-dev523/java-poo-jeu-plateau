package zombicide.cell;



public class Street extends Cell {
	

	public Street(int x, int y) {
		super(x, y);
		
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
