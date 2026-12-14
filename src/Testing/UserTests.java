package Testing;

import User.User;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

public class UserTests {
    // Id
    @Test
    public void testSetIdBelow1(){
        assertThrows(IllegalArgumentException.class, () -> new User(0, "john", "pass", User.Role.REGULAR));
    }
    @Test
    public void testSetIdAt1(){
        User user = new User(1, "john", "pass", User.Role.REGULAR);
        assertEquals(1, user.getId());
    }
    @Test
    public void testSetIdAbove1(){
        User user = new User(2, "john", "pass", User.Role.REGULAR);
        assertEquals(2, user.getId());
    }


    // Username
    @Test
    public void testEmptyUsername(){
        assertThrows(IllegalArgumentException.class, () -> new User("", "pass", User.Role.REGULAR));
    }
    @Test
    public void testNullUsername(){
        assertThrows(IllegalArgumentException.class, () -> new User(null, "pass", User.Role.REGULAR));
    }

    // Hashed Password
    @Test
    public void testEmptyPassword(){
        assertThrows(IllegalArgumentException.class, () -> new User("john", "", User.Role.REGULAR));
    }
    @Test
    public void testNullPassword(){
        assertThrows(IllegalArgumentException.class, () -> new User("john", null, User.Role.REGULAR));
    }

}
