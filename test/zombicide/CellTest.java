package zombicide;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;



public class CellTest {
	
	@Test
	public void testgetNoise() {
		Cell cell= new Cell(1,0);
		assertEquals(cell.getNoise(),0);
	}
	
	
	
	@Test
	
	public void testIncrementNoise () {
		Cell cell= new Cell(1,1);
		assertEquals(cell.getNoise(),0);
		cell.IncrementNoise();
		assertEquals(cell.getNoise(),1);
	}
	
	@Test
	public void testgetX() {
		Cell cell= new Cell(1,0);
		assertEquals(cell.getX(),1);
	}
	
	
	@Test
	public void testgetY() {
		Cell cell= new Cell(1,0);
		assertEquals(cell.getY(),0);
	}
	
}
