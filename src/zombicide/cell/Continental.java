package zombicide.cell;

public class Continental extends Room {
	public Continental(int x,int y) {
		super(x,y);
	}
	
	public boolean CanBeSearched() {
		return false;
	}
	public String toSring() {
		return "C";
	}

}
