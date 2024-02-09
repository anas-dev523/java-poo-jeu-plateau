package zombicide.cell;

public class Cell {
	//Coordinate x of cell
	protected int x;
	//Coordinate y of cell
	protected int y;
	
	//The noise of the cell
	protected int Noise;
	/*
	 * build a cell with an initial noise at 0 and given coordinates
	 * @param  x the x-coodinate of the cell.
	 * @param y the y-coodinate of the cell.
	 */
	
	public Cell(int x,int y) {
		this.x=x;
		this.y=y;
		this.Noise=0;
	}
	/*
	 * Increase the noise of the cell
	 */
	public void IncrementNoise() {
		this.Noise +=1;
	}
	/*
	 * give the coordinate x of the cell
	 * @return the coordinate x of the cell	
	 */
		

	public int getX() {
		// TODO Auto-generated method stub
		return this.x;
	}
	/*
	 * give the coordinate y of the cell
	 * @return the coordinate y of the cell	
	 */

	public int getY() {
		// TODO Auto-generated method stub
		return this.y;
	}
	/*
	 * give the noise  of the cell
	 * @return the noise of the cell	
	 */
	
	public int getNoise() {
		return this.Noise;
	}
	/*
	 * Tell if this cell is equals to the other cell
	 * @return True if this is equals to the other cell and false if it's not true
	 */
	public boolean equals(Object o) {
		if(! (o instanceof Cell)) {
			return false;
		}
		Cell other=(Cell) o;
		return (this.x==other.x) && (this.y==other.y) && (this.Noise==other.Noise);
	}

}
