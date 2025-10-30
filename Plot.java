package application;
/*
* Class: CMSC203
* Instructor: Ahmed Tarek
* Description: The Plot class helps a user assign a rectangular area to a property by defining 
* coordinates and size dimensions for each property. It also provides methods to ensure the properties 
* do not overlap or cross the borders of validity.
* Due: 10/29/2025
* Platform/compiler: Javac
* I pledge that I have completed the programming
* assignment independently. I have not copied the code
* from a student or any source. I have not given my code
* to any student.
Print your Name here: Lokesh Sai Dasari
*/

/** The Plot class helps a user assign a rectangular area to a property by defining 
* coordinates and size dimensions for each property. It also provides methods to ensure the properties 
* do not overlap or cross the borders of validity.
 * @author Lokesh Sai Dasari
 * @version 1.0.0
 */
public class Plot {
    private int x, y, width, depth;

    /**The no-args constructor assigns initial values to the private fields of the class
     */
    public Plot() {
        this.x = 0;
        this.y = 0;
        this.width = 1;
        this.depth = 1;
    }

   /**The parametrized constructor assigns argument values to the private fields of the class
    * @param x X-coordinate
    * @param y Y-coordinate
    * @param width Property Width
    * @param depth Property Depth
    */
    public Plot(int x, int y, int width, int depth) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.depth = depth;
    }

    /**The copy constructor creates a copy of an existing Plot object
     * @param otherPlot copy of an instance of the Plot class
     */
    public Plot(Plot otherPlot) {
        this.x = otherPlot.x;
        this.y = otherPlot.y;
        this.width = otherPlot.width;
        this.depth = otherPlot.depth;
    }

    /**encompasses checks whether the current plot crosses another plot
     * @param plot true, if this plot completely contains the given plot & false if it does not
     */
    public boolean encompasses(Plot plot) {
        if (plot == null) return false;
        if (plot.x >= this.x && plot.y >= this.y && (plot.x + plot.width) <= (this.x + this.width) &&
           (plot.y + plot.depth) <= (this.y + this.depth)) {
        	return true;
        }
        else 
        	return false;
    }

    /** overlaps checks whether this plot overlaps another plot
     * @param plot The Plot to compare with
     * @return true, if the plots overlap & false, if they do not
     */
    public boolean overlaps(Plot plot) {
        if (plot == null) return false;

        // No overlap if one is completely to the left, right, above, or below the other
        if (plot.x + plot.width <= this.x || plot.x >= this.x + this.width ||
            plot.y + plot.depth <= this.y || plot.y >= this.y + this.depth) {
            return false;
        }
        return true;
    }

    /**sets value of x
     * @param x
     */
    public void setX(int x) {
    	this.x = x; 
    }
    /**sets value of y
     * @param y
     */
    public void setY(int y) {
    	this.y = y;
    }
    /**sets value of width
     * @param width
     */
    public void setWidth(int width) {
    	this.width = width;
    }
    /**sets value of depth
     * @param depth
     */
    public void setDepth(int depth) {
    	this.depth = depth;
    }
    
    /**getX
     * @return value of x
     */
    public int getX() { 
    	return x;
    }
    /**getY 
     * @return value of Y
     */
    public int getY() { 
    	return y;
    }
    /**getWidth
     * @return value of width
     */
    public int getWidth() {
    	return width;
    }
    /**getDepth
     * @return value of depth
     */
    public int getDepth() { 
    	return depth;
    }

    /**toString returns a string that contains the property's coordinates and size dimensions
     * @return string containing coordinates and dimensions
     */
    @Override
    public String toString() {
        return (x + "," + y + "," + width + "," + depth);
    }
}