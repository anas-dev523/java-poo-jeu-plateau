package zombicide.cell;
import zombicide.Item;
import zombicide.util.StateDoor;
import java.util.*;


public class Room  extends Cell{
	
	protected List<StateDoor> doors; // List of doors in the room
	protected List<Item> items; // List of items in the room
	
	/*
	 * Constructor for creating a Room object with specified coordinates .
	 * @param x  the x coordinate of the room.
	 * @param y  the y coordinate of the room.
	 */
	public Room(int x,int y) {
		super(x,y);
		this.doors= new ArrayList <> (); 
		for(int i=0 ; i<4;i++) {
			this.doors.add(StateDoor.CLOSED); // Don't forget StadeDoor and the class of CLOSED
			
		}
		this.items= new ArrayList<> ();
		
	}
	/*
	 * Get the state of the door at the specified position.
	 * @param position   the position of the door (0,1,2,or 3)
	 * @return the state of the door at the the specified position.
	 */
	
	public StateDoor getDoor(int pos) {
		return this.doors.get(pos);
		
	}
	/*
	 * Set the state of the door at the specified position.
	 * @param position   the position of the door (0,1,2,or 3)
	 * @param  door   the State of the door to set
	 */
	public void setDoor(int pos, StateDoor door) {
		this.doors.set(pos,door);
	}
	/*
	 * Check if the door at the specified for position is open.
	 * @param position   the position of the door (0,1,2,or 3)
	 * @return true if the door at the specified position is open, false otherwise
	 * 
	 */
	
	public  boolean isOpen(int pos) {
		return this.doors.get(pos)== StateDoor.OPENED;
		
	}
	/*
	 * Check if the room can be searched for items.
	 * @return true if the room can be searched, false is not;
	 */
	public boolean CanBeSearched () {
		return true;
		
	}
	/*
	 * Add an items to the room.
	 * @param items the item to add to the room.
	 */
	public void addItem(Item item) {
		this.items.add(item);
	}
	/*
	 * Remove  an items to the room.
	 * @param items the item to remove from  the room.
	 */
	public void  removeItem(Item item) { 
		this.items.remove(item);
		
	}
	/*
	 * Get a string representation of the room.
	 * @return R string representation of the room
	 */
	public  String tostring() {
		return "R";
	}
		
}
