package Testing;

import Equipment.Equipment;
import org.junit.Test;

import static org.junit.Assert.*;

public class EquipmentTests {

    // id setter
    @Test
    public void testSetIdBelow1() {
        Equipment equipment = new Equipment("Tent", 5);
        assertThrows(IllegalArgumentException.class, () -> equipment.setId(0));
    }

    @Test
    public void testSetIdAt1() {
        Equipment equipment = new Equipment("Tent", 5);
        equipment.setId(1);
        assertEquals(1, equipment.getId());
    }

    @Test
    public void testSetIdAbove1() {
        Equipment equipment = new Equipment("Tent", 5);
        equipment.setId(2);
        assertEquals(2, equipment.getId());
    }

    @Test
    public void testReassignId() {
        Equipment e = new Equipment("Tent", 5);
        e.setId(1);
        assertThrows(IllegalArgumentException.class, () -> e.setId(2));
    }

    // name setter
    @Test
    public void testEmptyName() {
        assertThrows(IllegalArgumentException.class, () -> new Equipment("", 5));
    }

    @Test
    public void testNullName() {
        assertThrows(IllegalArgumentException.class, () -> new Equipment(null, 5));
    }


    // Quantity availabe setter
    @Test
    public void testQuantityBelow0() {
        assertThrows(IllegalArgumentException.class, () -> new Equipment("Tent", -1));
    }

    @Test
    public void testQuantityAt0() {
        Equipment equipment = new Equipment("Tent", 0);
        assertEquals(0, equipment.getQuantityAvailable());
    }

    @Test
    public void testQuantityAbove0() {
        Equipment equipment = new Equipment("Tent", 1);
        assertEquals(1, equipment.getQuantityAvailable());
    }

    // availabe tests
    @Test
    public void testAvailableAt0() {
        Equipment equipment = new Equipment("Tent", 0);
        assertFalse(equipment.available());
    }

    @Test
    public void testAvailableAbove0() {
        Equipment equipment = new Equipment("Tent", 1);
        assertTrue(equipment.available());
    }

}
