import org.junit.Test;
import static org.junit.Assert.*;

public class ZombicideTests {
    
    @Test
    public void testCellCreation() {
        Cell cell = new Cell(1, 1);
        assertEquals(1, cell.getX());
        assertEquals(1, cell.getY());
    }
    
    @Test
    public void testRoomCreation() {
        Room room = new Room(1, 1);
        assertEquals(1, room.getX());
        assertEquals(1, room.getY());
    }
    
    @Test
    public void testStreetCreation() {
        Street street = new Street(1, 1);
        assertEquals(1, street.getX());
        assertEquals(1, street.getY());
    }
    
    @Test
    public void testPharmacyCreation() {
        Pharmacy pharmacy = new Pharmacy(1, 1);
        assertEquals(1, pharmacy.getX());
        assertEquals(1, pharmacy.getY());
    }
    
    @Test
    public void testContinentalCreation() {
        Continental continental = new Continental(1, 1);
        assertEquals(1, continental.getX());
        assertEquals(1, continental.getY());
    }
    
    @Test
    public void testDoorCreation() {
        Door door = new Door(1, 1);
        assertEquals(1, door.getX());
        assertEquals(1, door.getY());
    }
}
