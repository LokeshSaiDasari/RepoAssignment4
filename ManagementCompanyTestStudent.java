package application;
/*
* Class: CMSC203
* Instructor: Ahmed Tarek
* Description: Tests the ManagementCompany class created by the student in terms of constructors, accessors, 
* mutators, and methods for rent calculations and property management.
* Due: 10/29/2025
* Platform/compiler: Javac
* I pledge that I have completed the programming
* assignment independently. I have not copied the code
* from a student or any source. I have not given my code
* to any student.
Print your Name here: Lokesh Sai Dasari
*/
import static org.junit.Assert.*;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

/**
 * Tests the ManagementCompany class created by the student in terms of constructors, accessors, 
 * mutators, and methods for rent calculations and property management.
 * @author Lokesh Sai Dasari
 * @version 1.0.0
 */
public class ManagementCompanyTestStudent {

    private ManagementCompany mc;

    @Before
    /**
     * Initializes a ManagementCompany object for performing tests
     */
    public void setUp() {
        mc = new ManagementCompany("Mgr", "123456789", 10.0);
    }

    @After
    /**
     * Clears the object after each run
     */
    public void tearDown() {
        mc = null;
    }

    @Test
    /**
     * Tests whether the constructor and accessor methods work properly
     */
    public void testConstructorsAndAccessors() {
        assertEquals("Mgr", mc.getName());
        assertEquals("123456789", mc.getTaxID());
        assertEquals(10.0, mc.getMgmFeePer(), 1e-9);
        assertEquals(0, mc.getPropertiesCount());
        assertFalse(mc.isPropertiesFull());
        assertTrue(mc.isManagementFeeValid());
        
        // plot returned should be a copy
        Plot p = mc.getPlot();
        assertNotNull(p);
        assertNotSame(p, mc.getPlot());
    }

    @Test
    /**
     * Tests addProperty() and verifies return values for success and failures for many test cases.
     */
    public void testAddPropertyOverloadsAndReturnCodes() {
        // Add valid property inside (0,0,10,10)
        Property a = new Property("A", "C1", 1000.0, "O1", 1, 1, 2, 2);
        assertEquals(0, mc.addProperty(a));

        // Add overlap with A. so expect -4
        Property aOverlap = new Property("A2", "C1", 1100.0, "O2", 2, 2, 3, 3);
        assertEquals(-4, mc.addProperty(aOverlap));

        // Add property outside bounds, so expect -3
        Property outside = new Property("B", "C2", 900.0, "O3", 20, 20, 2, 2);
        assertEquals(-3, mc.addProperty(outside));

        // Null property, so expect -2
        assertEquals(-2, mc.addProperty((Property) null));

        // Fill up to capacity (MAX_PROPERTY = 5)
        assertEquals(1, mc.addProperty("C", "C3", 800.0, "O4", 4, 1, 2, 2));
        assertEquals(2, mc.addProperty("D", "C4", 1200.0, "O5", 7, 1, 2, 2));
        assertEquals(3, mc.addProperty("E", "C5", 600.0, "O6", 1, 4, 2, 2));
        assertEquals(4, mc.addProperty("F", "C6", 500.0, "O7", 4, 4, 2, 2));

        assertTrue(mc.isPropertiesFull());
        assertEquals(5, mc.getPropertiesCount());

        // Array is full, so expect -1
        assertEquals(-1, mc.addProperty("G", "C7", 700.0, "O8", 7, 4, 2, 2));
    }

    /**
     * Tests calculation of total rent from all properties to see if it adds up
     */
    @Test
    public void testTotalRentCalculation() {
        ManagementCompany m2 = new ManagementCompany("Mgr2", "999999999", 12.5);
        m2.addProperty(new Property("P1", "X", 1500.0, "O1", 0, 0, 2, 2));
        m2.addProperty(new Property("P2", "X", 750.0, "O2", 3, 0, 2, 2));
        m2.addProperty(new Property("P3", "X", 2000.0, "O3", 6, 0, 2, 2));

        double expectedTotal = 1500.0 + 750.0 + 2000.0;
        assertEquals(expectedTotal, m2.getTotalRent(), 1e-9);
    }

    /**
     * Tests identification of the property with the highest rent
     */
    @Test
    public void testHighestRentProperty() {
        ManagementCompany m2 = new ManagementCompany("Mgr2", "999999999", 12.5);
        m2.addProperty(new Property("P1", "X", 1500.0, "O1", 0, 0, 2, 2));
        m2.addProperty(new Property("P2", "X", 750.0, "O2", 3, 0, 2, 2));
        m2.addProperty(new Property("P3", "X", 2000.0, "O3", 6, 0, 2, 2));

        Property highest = m2.getHighestRentProperty();
        assertNotNull(highest);
        assertEquals("P3", highest.getPropertyName());
        assertEquals(2000.0, highest.getRentAmount(), 1e-9);
    }

    /**
     * Tests if removing the last property in the array produces correct count and total rent afterwards
     */
    @Test
    public void testRemoveLastProperty() {
        ManagementCompany m2 = new ManagementCompany("Mgr2", "999999999", 12.5);
        m2.addProperty(new Property("P1", "X", 1500.0, "O1", 0, 0, 2, 2));
        m2.addProperty(new Property("P2", "X", 750.0, "O2", 3, 0, 2, 2));
        m2.addProperty(new Property("P3", "X", 2000.0, "O3", 6, 0, 2, 2));

        assertEquals(3, m2.getPropertiesCount());
        assertEquals(4250.0, m2.getTotalRent(), 1e-9);

        m2.removeLastProperty();
        assertEquals(2, m2.getPropertiesCount());
        assertEquals(2250.0, m2.getTotalRent(), 1e-9);
    }
    
    /**
     * Tests the toString method of the ManagementCompany class to see if it matches the correct format
     */
    @Test
    public void testToString() {
        ManagementCompany m2 = new ManagementCompany("BlueSky", "222222222", 10.0);

        // Add two properties for report generation
        m2.addProperty(new Property("Oak Ridge", "Rockville", 1500.0, "Alice", 1, 1, 2, 2));
        m2.addProperty(new Property("Sunrise", "Bethesda", 2500.0, "Bob", 4, 1, 3, 3));

        String report = m2.toString();

        // Validation
        assertTrue(report.contains("List of the properties for BlueSky"));
        assertTrue(report.contains("taxID: 222222222"));
        assertTrue(report.contains("Oak Ridge,Rockville,Alice,1500.0"));
        assertTrue(report.contains("Sunrise,Bethesda,Bob,2500.0"));

        assertTrue(report.contains("Total Management Fee: 400.00"));
    }
}
