/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */

import java.time.LocalDate;
import static org.testng.Assert.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 *
 * @author leohambly
 */

public class EventFactoryTest {
    
    public EventFactoryTest() {
    }

    
    @Test
    public void testCreateConcert() {

        Event event = EventFactory.createEvent("Concert", "Summer Music Night", LocalDate.of(2027, 6, 15), "O2 Arena", "London", 45.00, "Coldplay", "Supporting Artist");
        assertNotNull(event);
        assertTrue(event instanceof Concert);
        assertEquals("Summer Music Night", event.getEventName());
        assertEquals(45.00, event.getTicketPrice(), 0.001);
        assertEquals("Coldplay", ((Concert) event).getArtistName());
    }

    @Test
    public void testCreateMusicFestival() {

        Event event = EventFactory.createEvent("Music Festival", "Summer Festival", LocalDate.of(2027, 7, 20), "Hyde Park", "London", 80.00, "Multiple Artists", "3");

        assertNotNull(event);
        assertTrue(event instanceof MusicFestival);
        MusicFestival festival = (MusicFestival) event;
        assertEquals("Summer Festival", festival.getEventName());
        assertEquals("Multiple Artists", festival.getLineUp());
        assertEquals(3, festival.getDuration());
    }

    @Test
    public void testCreateMusical() {

        Event event = EventFactory.createEvent("Musical", "The Lion King", LocalDate.of(2027, 8, 10), "Lyceum Theatre", "London", 65.00, "Elton John", "Main Cast");
        assertNotNull(event);
        assertTrue(event instanceof Musical);
        Musical musical = (Musical) event;
        assertEquals("The Lion King", musical.getEventName());
        assertEquals("Elton John", musical.getComposer());
        assertEquals("Main Cast", musical.getLeadCast());
}

    // TODO add test methods here.
    // The methods must be annotated with annotation @Test. For example:
    //
    // @Test
    // public void hello() {}

    @BeforeClass
    public static void setUpClass() throws Exception {
    }

    @AfterClass
    public static void tearDownClass() throws Exception {
    }

    @BeforeMethod
    public void setUpMethod() throws Exception {
    }

    @AfterMethod
    public void tearDownMethod() throws Exception {
    }
}
