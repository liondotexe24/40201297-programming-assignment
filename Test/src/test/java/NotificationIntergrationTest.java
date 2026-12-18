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
public class NotificationIntergrationTest {

    public NotificationIntergrationTest() {
    }

    @Test
    public void testNotifactionIsStoredAndSentToObserver() {
        //Arrange
        Repository repository = new Repository();
        NotificationService notificationService = new NotificationService();
        //Create an observer to simulate a user receiving notifications
        class TestObserver implements Observer {

            private Notification receivedNotification;

            @Override
            public void update(Notification notification) {
                receivedNotification = notification;

            }
        }
        TestObserver observer = new TestObserver();
        notificationService.addObserver(observer);
        //act
        notificationService.sendNotification("Summer Music Night is taking place at O2 Arena.");
        //assert
        assertEquals(notificationService.getAllNotifications().size(), 1);
        assertNotNull(observer.receivedNotification);
        assertEquals(observer.receivedNotification.getMessage(), "Summer Music Night is taking place at O2 Arena.");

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
