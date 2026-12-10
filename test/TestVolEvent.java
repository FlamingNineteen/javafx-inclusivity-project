import static org.junit.Assert.*;

import java.time.LocalDateTime;
import java.util.ArrayList;

import org.junit.Before;
import org.junit.Test;

import data.VolEvent;
import data.Volunteer;

public class TestVolEvent {
    private static VolEvent v;
    private LocalDateTime st;
    private LocalDateTime et;

    /**
     * Reset the instance variable for every test
     */
    @Before
    public void reset() {
        st = LocalDateTime.parse("2007-12-03T10:15:30");
        et = LocalDateTime.parse("2007-12-03T10:15:30");
        v = new VolEvent("Name", st, et);
    }

    @Test
    public void testGetName() {
        assertEquals("Name", v.getName());
    }

    @Test
    public void testGetStartTime() {
        assertEquals(st, v.getStartTime());
    }

    @Test
    public void testGetEndTime() {
        assertEquals(et, v.getEndTime());
    }

    @Test
    public void testGetVolunteers() {
        assertEquals(new ArrayList<Volunteer>(), v.getVolunteers());
    }

    @Test
    public void testGetVolunteer() {
        Volunteer e = new Volunteer("First", "Last");
        v.addVolunteers(e);
        assertEquals(e, v.getVolunteer(0));
    }

    @Test
    public void testSetName() {
        v.setName("New");
        assertEquals("New", v.getName());
    }

    @Test
    public void testSetStartTime() {
        v.setStartTime(et);
        assertEquals(et, v.getStartTime());
    }

    @Test
    public void testSetEndTime() {
        v.setEndTime(st);
        assertEquals(st, v.getEndTime());
    }

    @Test
    public void testAddVolunteers() {
        Volunteer e = new Volunteer("First", "Last");
        v.addVolunteers(e);
        assertEquals(e, v.getVolunteer(0));
    }

    @Test
    public void testSetVolunteer() {
        v.addVolunteers(new Volunteer("First", "Last"));
        Volunteer e = new Volunteer("First", "Last");
        v.setVolunteer(0, e);
        assertEquals(e, v.getVolunteer(0));
    }
}
