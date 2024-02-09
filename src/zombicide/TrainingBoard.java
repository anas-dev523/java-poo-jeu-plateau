package zombicide;

import java.util.ArrayList;
import java.util.List;

public class TrainingBoard extends Board {

    public TrainingBoard() {
        super(5, 5);
        initTrainingBoard();
    }

    private void initTrainingBoard() {
        // Creation of streets
        for (int x = 0; x < 5; x++) {
            for (int y = 0; y < 5; y++) {
                if (x == 2 || y == 2) {
                    this.tab[x][y] = new Street(x, y);
                } else {
                    this.tab[x][y] = new Room(x, y);
                }
            }
        }

        // Placement 
        this.tab[2][2] = new Sewer();

        // Placement des actors
        Actor[] actors = new Actor[4]; // 4 actors
        for (int i = 0; i < actors.length; i++) {
            actors[i] = new Actor(2, 2); // Placement
        }
    }
}
