public class Door {
    private int x;
    private int y;
    private boolean isOpen;

    public Door(int x, int y) {
        this.x = x;
        this.y = y;
        this.isOpen = false; // Par défaut, la porte est fermée
    }

    // Getters et Setters
    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public boolean isOpen() {
        return isOpen;
    }

    public void setOpen(boolean open) {
        isOpen = open;
    }
}
