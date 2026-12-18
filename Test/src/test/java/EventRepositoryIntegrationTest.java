/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */

import java.time.LocalDate;
import static org.testng.Assert.*;
import org.testng.annotations.Test;

/**
 *
 * @author leohambly
 */
public class EventRepositoryIntegrationTest {
    
    public EventRepositoryIntegrationTest() {
    }
    
    @Test
    public void testCreateAnsStoreEvent () {
        //Arrange: Create repository
        Repository repository = new Repository();
        //Act: Create an event using EventFactory 
        Event event = EventFactory.createEvent("Concert","Summer Music Night",LocalDate.of(2027, 6, 15), "o2 Arena", "London",45.00,"Coldplay","Supporting Artist");
        // Store event in repository 
        repository.addEvent(event);
        //Assert: check the intergreation 
        assertEquals(repository.getAllEvents().size(), 1);
        Event storedEvent = repository.getAllEvents().get(0);
        assertNotNull(storedEvent);
        assertTrue(storedEvent instanceof Concert);
        assertEquals(storedEvent.getEventName(), "Summer Music Night");
        assertEquals(storedEvent.getVenue(), "o2 Arena");
    }
    
    
    

    @org.testng.annotations.BeforeClass
    public static void setUpClass() throws Exception {
    }

    @org.testng.annotations.AfterClass
    public static void tearDownClass() throws Exception {
    }

    @org.testng.annotations.BeforeMethod
    public void setUpMethod() throws Exception {
    }

    @org.testng.annotations.AfterMethod
    public void tearDownMethod() throws Exception {
    }
}
