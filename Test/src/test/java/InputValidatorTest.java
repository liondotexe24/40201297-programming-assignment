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

public class InputValidatorTest {
    
    public InputValidatorTest() {
    }

    @Test
    public void testIsNotEmpty() {
        //Valid Event
        assertTrue(InputValidator.isNotEmpty("Summer Festival"));
        //Invalid Event
        assertFalse(InputValidator.isNotEmpty(""));
        assertFalse(InputValidator.isNotEmpty(null));
    }

    @Test
    public void testIsValidDate() {
        // Valid date
        assertTrue(InputValidator.isValidDate("2027-06-15"));
        // Invalid date format
        assertFalse(InputValidator.isValidDate("15-06-2027"));
        // Invalid calendar date
        assertFalse(InputValidator.isValidDate("2027-02-30"));
        // Empty date
        assertFalse(InputValidator.isValidDate(""));
    }

    @Test
    public void testIsValidPrice() {
        // Valid prices
        assertTrue(InputValidator.isValidPrice("45.00"));
        assertTrue(InputValidator.isValidPrice("0"));
        // Invalid prices
        assertFalse(InputValidator.isValidPrice("-10"));
        assertFalse(InputValidator.isValidPrice("abc"));
        assertFalse(InputValidator.isValidPrice(""));
    }

    @Test
    public void testIsValidDuration() {
        // Valid durations
        assertTrue(InputValidator.isValidDuration("3"));
        assertTrue(InputValidator.isValidDuration("1"));
        // Invalid durations
        assertFalse(InputValidator.isValidDuration("0"));
        assertFalse(InputValidator.isValidDuration("-2"));
        assertFalse(InputValidator.isValidDuration("abc"));
        assertFalse(InputValidator.isValidDuration(""));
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
