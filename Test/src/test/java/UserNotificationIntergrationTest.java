/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */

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
public class UserNotificationIntergrationTest {

    public UserNotificationIntergrationTest() {
    }

    @Test
    public void testRegisteredUserRecivesNotification() {
        //Arranage
        Repository repository = new Repository();
        NotificationService notificationService = new NotificationService();
        //Create a user
        User user = new User("Alex Smith", "alex@email.com");
        //Register user
        repository.addUser(user);
        //create an observer to represent the registered user
        class UserObserver implements Observer {
                private Notification receivedNotification;
                
                @Override
                public void update(Notification notification) {
                        receivedNotification = notification;
                }
        }

        UserObserver userObserver = new UserObserver();
        //Register the observer with the notification service
        notificationService.addObserver(userObserver);
        //Act
        notificationService.sendNotification("New concert announced: Summer Music Night");
        //Assert
        assertEquals(repository.getAllUsers().size(), 1);
        assertEquals(repository.getAllUsers().get(0).getName(),"Alex Smith");
        assertNotNull(userObserver.receivedNotification);
        assertEquals(userObserver.receivedNotification.getMessage(),"New concert announced: Summer Music Night");
        
        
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
