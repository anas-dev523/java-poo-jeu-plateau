package zombicide;

public class Sewer {
    private boolean open; 

    public Sewer(boolean open) {
        this.open = open;
    }

    public boolean isOpen() {
        return open;
    }

    public void setOpen(boolean open) {
        this.open = open;
    }

    @Override
    public String toString() {
        return open ? "O" : "X"; 
    }
}
