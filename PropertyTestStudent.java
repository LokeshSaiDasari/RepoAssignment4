package application;
/*
* Class: CMSC203
* Instructor: Ahmed Tarek
* Description: Tests the Property class created by the student in terms of constructors, accessors, mutators, and
 * methods string representations.
* Due: 10/29/2025
* Platform/compiler: Javac
* I pledge that I have completed the programming
* assignment independently. I have not copied the code
* from a student or any source. I have not given my code
* to any student.
Print your Name here: Lokesh Sai Dasari
*/
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

class PropertyTestStudent {

    private Property def, base, withPlot, copy;

    @BeforeEach
    /*
     * Initializes Property objects for testing in the program
     */
    void setUp() {
        def = new Property();
        base = new Property("P1", "CityA", 2000.0, "OwnerA");
        withPlot = new Property("P2", "CityB", 1800.5, "OwnerB", 2, 3, 4, 5);
        copy = new Property(withPlot);
    }

    @AfterEach
    /**
     * Clears Property objects at the end of each run
     */
    void tearDown() {
        def = base = withPlot = copy = null;
    }

    @Test
    /**
     * Tests whether constructor and accessor methods work properly
     */
    void testConstructorsAndAccessors() {
        // no-args constructor
        assertEquals("", def.getPropertyName());
        assertEquals("", def.getCity());
        assertEquals("", def.getOwner());
        assertEquals(0.0, def.getRentAmount());
        assertEquals(0, def.getPlot().getX());
        assertEquals(0, def.getPlot().getY());
        assertEquals(1, def.getPlot().getWidth());
        assertEquals(1, def.getPlot().getDepth());

        // constructor without plot
        assertEquals("P1", base.getPropertyName());
        assertEquals("CityA", base.getCity());
        assertEquals("OwnerA", base.getOwner());
        assertEquals(2000.0, base.getRentAmount());

        // constructor with plot
        assertEquals("P2", withPlot.getPropertyName());
        assertEquals("CityB", withPlot.getCity());
        assertEquals("OwnerB", withPlot.getOwner());
        assertEquals(1800.5, withPlot.getRentAmount());
        assertEquals(2, withPlot.getPlot().getX());
        assertEquals(3, withPlot.getPlot().getY());
        assertEquals(4, withPlot.getPlot().getWidth());
        assertEquals(5, withPlot.getPlot().getDepth());

        // copy constructor
        assertEquals(withPlot.toString(), copy.toString());
        assertNotSame(withPlot.getPlot(), copy.getPlot());
        assertEquals(withPlot.getPlot().toString(), copy.getPlot().toString());
    }

    @Test
    /*
     * Tests whether mutator methods correctly assign and store values
     */
    void testMutators() {
        base.setPropertyName("PX");
        base.setCity("Metro");
        base.setOwner("OwnerX");
        base.setRentAmount(999.99);

        assertEquals("PX", base.getPropertyName());
        assertEquals("Metro", base.getCity());
        assertEquals("OwnerX", base.getOwner());
        assertEquals(999.99, base.getRentAmount());
    }

    @Test
    /**
     * Checks whether the toString method's return values use proper format
     */
    void testToString() {
        assertEquals("P1,CityA,OwnerA,2000.0", base.toString());
        assertEquals("P2,CityB,OwnerB,1800.5", withPlot.toString());
    }
}

