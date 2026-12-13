package Testing;

import Customer.Customer;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

public class CustomerTests {
    @Test
    public void testSetIdBelow1() {
        assertThrows(IllegalArgumentException.class, () -> new Customer(0, null));
    }

    @Test
    public void testSetIdAt1() {
        Customer customer = new Customer(1, null);
        assertEquals(1, customer.getId());
    }

    @Test
    public void testSetIdAbove1() {
        Customer customer = new Customer(2, null);
        assertEquals(2, customer.getId());
    }

    @Test
    public void testNegId() {
        assertThrows(IllegalArgumentException.class, () -> new Customer(-1, null));
    }
}
