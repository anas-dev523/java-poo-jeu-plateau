package zombicide;
import zombicide.cell.*;
import java.util.Random;


public class Board {
    protected int max_X; //maximum value for the x-coordinate
    protected int max_Y; //Maximum value for the y-coordinate
    protected Cell[][] tab; // 2D array representing the board
    protected int nbDrugstore; // Number of drugstore on the board
    protected int nbContinental; // Number of continental stores on the board
    private Random random;

    /**
     * Constructor for creating a Board object with specified dimensions.
     *
     * @param max_X the maximum value for the x-coordinate of the board .
     * @param max_Y the maximum value for the y-coordinate of the board .
     */
    public Board(int max_X, int max_Y) {
        this.max_X = max_X;
        this.max_Y = max_Y;
        this.tab = new Cell[max_X][max_Y];
        initBoard();
    }

    /*
     * Check if a cell is on the border of the board.
     * @param cell the cell to check.
     * @return true if the cell is on the border, false otherwise.
     */
    public boolean isInBorder(Cell cell) {
        return cell.getX() == 0 || cell.getX() == this.max_X - 1 || cell.getY() == 0 || cell.getY() == this.max_Y - 1;
    }

    /*
     * Get the number of drugstores on the board.
     * @return the number of drugstores on the board.
     */
    public int getDrugStore() {
        return this.nbDrugstore;
    }

    /*
     * Get the number of continental stores on the board.
     * @return the number of continental stores on the board.
     */
    public int getContinental() {
        return this.nbContinental;
    }

    /*
     * Initialize the  board .
     */
    protected void initBoard() {
        for (int i = 0; i < max_X; i++) {
            for (int j = 0; j < max_Y; j++) {
                tab[i][j] = new Room(i, j);
            }
        }
    }

    /*
     * Get the cell at the specified coordinates.
     * @param x the x-coordinate of the cell.
     * @param y the y-coordinate of the cell.
     * @return the cell at the specified coordinates.
     */
    public Cell getCell(int x, int y) {
        return this.tab[x][y];
    }

    /*
     * Add a cell to the board at the specified coordinates.
     * @param cell the cell to add.
     * @param x the x-coordinate of the cell.
     * @param y the y-coordinate of the cell.
     */
    public void addCell(Cell cell, int x, int y) {
        this.tab[x][y] = cell;
    }

    /*
     * Get the total number of cells on the board.
     * @return the total number of cells on the board.
     */
    public int getNbOfCells() {
        return this.max_X * this.max_Y;
    }

    /*
     * Verify if we can put another Continental cell on the board.
     * @return True if we can't put another Continental
     */
    public boolean isDrugstoreOnTheBoard() {
        return this.nbDrugstore == 0;
    }

    public int getRandomInRange(int min, int max) {
        if (min >= max) {
            return min;
        }
        return random.nextInt((max - min) + 1) + min;
    }

    // Recursive method to generate additional streets
    public void generateStreets(int startX, int startY, int endX, int endY) {
        // Base case: if the area is too small, return without adding streets
        if ((endX - startX + 1 < 5) || (endY - startY + 1 < 5)) {
            return;
        } else {
            // Randomly decide to generate horizontal or vertical streets
            boolean isHorizontal = new Random().nextBoolean();
            if (isHorizontal) {
                int yPosition = getRandomInRange(startY + 2, endY - 2);
                for (int i = startX; i < endX; i++) {
                    this.tab[i][yPosition] = new Street(i, yPosition);
                }
                generateStreets(startX, startY, endX, yPosition - 1);
                generateStreets(startX, yPosition - 1, endX, endY);
            } else {
                int xPosition = getRandomInRange(startY + 2, endY - 2);
                for (int i = startY; i < endY; i++) {
                    this.tab[xPosition][i] = new Street(xPosition, i);
                }
                generateStreets(startX, startY, xPosition - 1, endY);
                generateStreets(xPosition - 1, startY, endX, endY);
            }
        }
    }

    // Method to place the pharmacy and continental randomly
    public void placePharmacyAndContinental() {
        int pharmacyX = getRandomInRange(1, max_X - 2);
        int pharmacyY = getRandomInRange(1, max_Y - 2);
        tab[pharmacyX][pharmacyY] = new DrugStore(pharmacyX, pharmacyY);
        nbDrugstore++;

        int continentalX = getRandomInRange(1, max_X - 2);
        int continentalY = getRandomInRange(1, max_Y - 2);
        tab[continentalX][continentalY] = new Continental(continentalX, continentalY);
        nbContinental++;
    }

 public void display() {
    System.out.println();
    for (int i = 0; i < this.max_X; i++) {
        for (int j = 0; j < this.max_Y; j++) {
            if (i == 0 || i == this.max_X - 1 || j == 0 || j == this.max_Y - 1) {
                System.out.print("+---"); 
            } else if (i == 2 || j == 2) {
                System.out.print("| R "); 
            } else if (i == 2 && j == 2) {
                System.out.print("| C ");
            } else if ((i == 0 || i == 4) && (j == 0 || j == 4)) {
                System.out.print("| S "); 
            } else {
                System.out.print("| P "); 
            }
        }
        System.out.println("|");
    }
    for (int k = 0; k < this.max_Y; k++) {
        System.out.print("+---");
    }
    System.out.println("+");
    System.out.println();
}

}
