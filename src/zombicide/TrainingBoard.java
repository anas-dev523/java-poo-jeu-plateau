package zombicide;
import zombicide.cell.*;



public class TrainingBoard extends Board {

    public TrainingBoard() {
        super(5, 5);

    }

    protected  void initBoard() {
        // Creation of streets
        for (int i = 0; i < this.max_X; i++) {
            for (int j = 0; j < super.max_Y; j++) {
                if (i == 2 || j == 2) {
                    this.addCell(new Street (i,j),i,j);
                } else  if (i==1 && j==0){
                	this.addCell(new Continental(i,j),i,j);
                }else if (i==4 && j==4) {
                	this.addCell(new DrugStore(i,j),i,j);
                }else {
                	this.addCell(new Room(i,j),i,j);
                }
            }
        }
    }
}

        // Placement 
        //this.tab[2][2] = new Sewer();

        // Placement des actors
       // Actor[] actors = new Actor[4]; // 4 actors
        //for (int i = 0; i < actors.length; i++) {
          //  actors[i] = new Actor(2, 2); // Placement
        //}}


