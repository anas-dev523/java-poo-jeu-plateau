import java.util.Random;

public class TrainingBoard extends Board {

    public TrainingBoard(int max_X, int max_Y) {
        super(max_X, max_Y);
    }

    public void generateTrainingBoard() {
        generateStreets(0, 0, max_X - 1, max_Y - 1);
        placePharmacyAndContinental();
    }

    public void display() {
    System.out.println();
    for (int i = 0; i < max_X; i++) {
        for (int j = 0; j < max_Y; j++) {
            if (i == 0 || i == max_X - 1 || j == 0 || j == max_Y - 1) {
                System.out.print("+---"); // Lignes des bords du plateau
            } else if (i == 2 || i == 4) {
                System.out.print("|   "); // Lignes horizontales des rues
            } else if (j == 2 || j == 4) {
                System.out.print(" R "); // Lignes verticales des rues
            } else if (i == 2 && j == 2) {
                System.out.print("| C "); // Emplacement de la bouche d'égout
            } else if ((i == 0 || i == max_X - 1) && (j == 0 || j == max_Y - 1)) {
                System.out.print("| S "); // Emplacement des acteurs
            } else {
                System.out.print("| P "); // Emplacement des pièces dans les immeubles
            }
        }
        System.out.println("|");
    }
    for (int k = 0; k < max_Y; k++) {
        System.out.print("+---");
    }
    System.out.println("+");
    System.out.println();
}
}