package application;
/*
* Class: CMSC203
* Instructor: Ahmed Tarek
* Description: Tests the Plot class created by the student in terms of constructors, accessors, mutators, and
 * methods such as overlaps and encompasses.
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
 * Tests the Plot class created by the student in terms of constructors, accessors, mutators, and
 * methods such as overlaps and encompasses.
 * @author Lokesh Sai Dasari
 * @version 1.0.0
 */
public class PlotTestStudent {

    private Plot def, par, copy, inner, outer, edgeTouchLeft, edgeTouchTop;

    @Before
    /**
     * Initializes the plot objects with different positions and dimensions.
     * @throws Exception
     */
    public void setUp() throws Exception {
        def = new Plot();                      
        par = new Plot(2, 2, 6, 6);            
        copy = new Plot(par);                  
        inner = new Plot(3, 4, 2, 1);          
        outer = new Plot(-1, -1, 2, 2);        
        edgeTouchLeft = new Plot(8, 3, 2, 2);  
        edgeTouchTop = new Plot(3, 8, 2, 2);   
    }

    @After
    /**
     * Clears Plot objects after each test run.
     * @throws Exception
     */
    public void tearDown() throws Exception {
        def = par = copy = inner = outer = edgeTouchLeft = edgeTouchTop = null;
    }

    @Test
    /**
     * Tests whether constructors and accessor methods are correct
     */
    public void testConstructorsAndAccessors() {
        assertEquals(0, def.getX());
        assertEquals(0, def.getY());
        assertEquals(1, def.getWidth());
        assertEquals(1, def.getDepth());

        assertEquals(2, par.getX());
        assertEquals(2, par.getY());
        assertEquals(6, par.getWidth());
        assertEquals(6, par.getDepth());

        assertEquals(par.toString(), copy.toString()); // copy identical
    }

    @Test
    /**
     * Tests whether mutator methods are correctly assigning and storing values.
     */
    public void testMutators() {
        def.setX(5);
        def.setY(6);
        def.setWidth(7);
        def.setDepth(8);
        assertEquals(5, def.getX());
        assertEquals(6, def.getY());
        assertEquals(7, def.getWidth());
        assertEquals(8, def.getDepth());
    }

    @Test
    /**
     * Checks whether the toString method return value is in correct format
     */
    public void testToString() {
        assertEquals("2,2,6,6", par.toString());
        assertEquals("0,0,1,1", new Plot().toString());
    }

    @Test
    /**
     * Checks whether encompasses method uses proper inclusive methodology
     */
    public void testEncompassesInclusive() {
        // tests inner
        assertTrue(par.encompasses(inner));

        // tests inclusive edges
        assertTrue(par.encompasses(new Plot(2, 2, 6, 6)));

        // touching edges but outside area should be false
        assertFalse(par.encompasses(edgeTouchLeft)); 
        assertFalse(par.encompasses(edgeTouchTop));  
        assertFalse(par.encompasses(outer));
    }

    @Test
    /**
     * Checks if overlaps method uses proper overlap identification
     */
    public void testOverlaps() {
        // overlap with close, inside point
        assertTrue(par.overlaps(inner));

        // edge-touching does not overlap
        assertFalse(par.overlaps(edgeTouchLeft));
        assertFalse(par.overlaps(edgeTouchTop)); 

        // no overlap with far points
        assertFalse(par.overlaps(outer));
    }

    @Test
    /**
     * Checks for handling null values
     */
    public void testNullSafety() {
        assertFalse(par.overlaps(null));
        assertFalse(par.encompasses(null));
    }
}
