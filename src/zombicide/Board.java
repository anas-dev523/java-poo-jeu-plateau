package zombicide;

import java.util.Random;

import zombicide.cell.*;


public  abstract  class Board {
	protected int max_X; //maximum value for the x-coordinate
	protected int max_Y; //Maximum value for the y-coordinate
	protected Cell [][] tab; // 2D array representing the board
	protected int nbDrugstore ; // Number of drugstore on  the board
	protected int nbContinental; // Number of continental stores on the board
	private Random random;
	
	
	/**
	 * Constructor for creating a Board object with specified dimensions.
	 * @param max_X the maximum value for the x-coordinate of the board .
	 * @param max_Y the maximum value for the y-coordinate of the board .
	 */
	public Board (int max_X , int max_Y) {
		this.max_X=max_X;
		this.max_Y=max_Y;
		this.tab= new Cell [max_X][max_Y];
		initBoard();
	}
	/*
	 * Check if a cell is on the border of the board.
	 * @param cell the cell to check.
	 * @return true if the cell is on the border, false otherwise.
	 */
	
	public boolean isInBorder(Cell cell) {
		return cell.getX()==0 || cell.getX()==this.max_X || cell.getY()==0 || cell.getY()==this.max_Y ;
	}
	/*
	 *Get the number of drungstores on the board.
	 *@return the number of drungstores on the board. 
	 */
	
	public int getDrugStore() {
		return this.nbDrugstore;
	}
	/*
	 *Get the number of continental stores  on the board.
	 *@return the number of continental stores on the board. 
	 */
	
	
	public int getContinental () {
		return this.nbContinental ;
	}
	/*
	 * Initialize the  board .
	 */
	protected  abstract void initBoard() ;
	
	/*
	 * Get the cell at the specified coordinates.
	 * @param x the x-coodinate of the cell.
	 * @param y the y-coodinate of the cell.
	 * @return the cell at the specified coordinates.
	 */
	public Cell getCell( int x, int y) {
		return this.tab[x][y];
	}
	/*
	 * Add a cell to the board at the specified coordinates.
	 * @param cell the cell to add.
	 * @param x the x-coodinate of the cell.
	 * @param y the y-coodinate of the cell. 
	 */
	public void addCell(Cell cell, int x,int y) {
		 this.tab[x][y]=cell;
	}
	/*
	 * Get the total number of cells on the board.
	 * @return the total number of cells on the board.
	 */
	public int getNbOfCells() {
		return this.max_X*this.max_Y;
	}
	/*
	 * Verify if we can put another Continental cell on the board.
	 * @return True if we can't put another Continental
	 */
	public boolean isDrungstoreOnTheBoard () {
		return this.nbDrugstore==0;
	}
	
	public int  getRandomInRange(int min ,int max) {
		if(min >= max) {
			return min;
		}
		return random.nextInt((max - min )+1) + min ;
	}
	
	
	
	
	// Recursive method to generate additional streets
	public void generateStreets(int startX,int startY,int endX,int endY) {
	// Base case: if the area is too small, return without adding streets
	if((endX - startX +1 <5) || (endY - startY +1 < 5)){
		return;
		
	}else {
		// Randomly decide to generate horizontal or vertical streets
		boolean isHorizontal= new Random().nextBoolean();
		if(isHorizontal) {
			int yPosition= getRandomInRange(startY +2, endY - 2);
			for(int i=startX; i< endX; i++) {
				this.tab[i][yPosition]= new Street(i, yPosition);
				
			}
			generateStreets(startX,startY, endX,yPosition -1);
			generateStreets(startX,yPosition -1,endX,endY);
		}else {
			int xPosition= getRandomInRange(startY +2, endY - 2);
			for(int i=startY; i< endY; i++) {
				this.tab[xPosition][i]= new Street(xPosition,i);
				
			}
			generateStreets(startX,startY,xPosition -1, endY);
			generateStreets(xPosition -1,startY,endX,endY);
		}
	}
	
}
	
	
	
	
	
	/*
	 * Display the board.
	 * This method prints the current state of the board to the console.
	 */
	public void display () {
		System.out.println();
		for(int i=0;i<this.max_X;i++) {
			for(int j=0; j<this.max_Y; j++) {
				System.out.print("+---");
			}
			System.out.println("+");
			for(int j=0;j<this.max_Y ; j++) {
				System.out.print("| " + this.tab[i][j].toString() + " ");
			}
			System.out.println("|");
			
		}
		for(int j=0;j<this.max_Y ; j++) {
			System.out.print("+--- ");
		}
		System.out.println("+");
		System.out.println();
		
	}
	
	
	
	
}
