package Testing;

import Transaction.Transaction;
import org.junit.Test;

import java.time.LocalDate;

import static org.junit.Assert.*;

public class TransactionTests {
    // Expected return Date
    @Test
    public void testExpectedReturnDateBeforeToday(){
        assertThrows(IllegalArgumentException.class, () -> new Transaction(null, null, LocalDate.now().minusDays(1)));
    }
    @Test
    public void testExpectedReturnDateAtToday(){
        Transaction transaction = new Transaction(null, null, LocalDate.now());
        assertEquals(LocalDate.now(), transaction.getExpectedReturnDate());
    }
    @Test
    public void testExpectedReturnDateAfterToday(){
        Transaction transaction = new Transaction(null, null, LocalDate.now().plusDays(1));
        assertEquals(LocalDate.now().plusDays(1), transaction.getExpectedReturnDate());
    }

    @Test
    public void testNullExpectedReturnDate(){
        assertThrows(NullPointerException.class, () -> new Transaction(null, null, null));
    }

    // Return Date
    @Test
    public void testSetReturnDate(){
        Transaction transaction = new Transaction(null, null, LocalDate.now().plusDays(1));
        transaction.setReturnDate(LocalDate.now());
        assertEquals(LocalDate.now(), transaction.getReturnDate());
    }

    // Checkout Date
    @Test
    public void testNewCheckoutDate(){
        Transaction transaction = new Transaction(null, null, LocalDate.now().plusDays(1));
        assertEquals(LocalDate.now(), transaction.getCheckoutDate());
    }


}
