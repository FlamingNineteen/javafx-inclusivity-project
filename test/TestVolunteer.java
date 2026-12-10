import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import data.Volunteer;

public class TestVolunteer {
    private static Volunteer v;

    /**
     * Reset the instance variable for every test
     */
    @Before
    public void reset() {
        v = new Volunteer("First", "Last", 60);
        v.setRole("Role");
    }

    /**
     * By testing methods inherited by Volunteer, we also test the Person class
     */
    @Test
    public void testGetFirstName() {
        assertEquals("First", v.getFirstName());
    }

    @Test
    public void testGetLastName() {
        assertEquals("Last", v.getLastName());
    }

    @Test
    public void testGetName() {
        assertEquals("First Last", v.getName());
    }

    @Test
    public void testGetMinutes() {
        assertEquals(60, v.getMinutes());
    }

    @Test
    public void testGetHours() {
        assertEquals(1, v.getHours(), 0.000001);
    }

    @Test
    public void testGetRole() {
        assertEquals("Role", v.getRole());
    }

    @Test
    public void testSetFirstName() {
        v.setFirstName("New");
        assertEquals("New", v.getFirstName());
    }

    @Test
    public void testSetLastName() {
        v.setLastName("New");
        assertEquals("New", v.getLastName());
    }

    @Test
    public void testSetMinutes() {
        v.setMinutes(120);
        assertEquals(120, v.getMinutes());
    }

    @Test
    public void testSetHours() {
        v.setHours(2);
        assertEquals(2, v.getHours(), 0.000001);
    }

    @Test
    public void testSetRole() {
        v.setRole("New");
        assertEquals("New", v.getRole());
    }

    @Test
    public void testToString() {
        assertEquals("First Last\nHours: 1.0\nRole: Role", v.toString());
    }
}
