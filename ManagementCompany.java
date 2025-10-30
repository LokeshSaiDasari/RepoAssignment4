package application;
/*
* Class: CMSC203
* Instructor: Ahmed Tarek
* Description: ManagementCompany uses instances of the Property and Plot classes to add property objects to
* a company, ensure that they do not overlap and exist within the correct bounds, and it provides methods to
* display the total rent, the highest rent and the list of information for each property provided by the user.
* At the same time, it performs input validation for the fee percentage entered for each company.
* Due: 10/29/2025
* Platform/compiler: Javac
* I pledge that I have completed the programming
* assignment independently. I have not copied the code
* from a student or any source. I have not given my code
* to any student.
Print your Name here: Lokesh Sai Dasari
*/

/**ManagementCompany uses instances of the Property and Plot classes to add property objects to
* a company, ensure that they do not overlap and exist within the correct bounds, and it provides methods to
* display the total rent, the highest rent and the list of information for each property provided by the user.
* At the same time, it performs input validation for the fee percentage entered for each company.
 * @author Lokesh Sai Dasari
 * @version 1.0.0
 */
public class ManagementCompany {
    public static final int MAX_PROPERTY = 5;
    public static final int MGMT_WIDTH = 10;
    public static final int MGMT_DEPTH = 10;

    private static final int DISPLAY_X = 12;
    private static final int DISPLAY_Y = 12;
    private static final int DISPLAY_W = 6;
    private static final int DISPLAY_D = 6;
    
    private String name, taxID;
    private double mgmFeePer;
    private Property[] properties;
    private Plot plot;
    private Plot displayPlot;
    private int numberOfProperties;

    /** The no-args constructor initializes the private fields of the class
     */
    public ManagementCompany() {
        this.name = "";
        this.taxID = "";
        this.mgmFeePer = 0;
        this.plot = new Plot(0, 0, MGMT_WIDTH, MGMT_DEPTH);
        this.properties = new Property[MAX_PROPERTY];
        this.numberOfProperties = 0;
    }

    /** This overloaded constructor initializes the name, taxID, fee percentage fields with arguments 
     * @param name Company Name
     * @param taxID Tax ID
     * @param mgmFeePer Fee Percentage
     */
    public ManagementCompany(String name, String taxID, double mgmFeePer) {
        this.name = name;
        this.taxID = taxID;
        this.mgmFeePer = mgmFeePer;
        this.plot = new Plot(0, 0, MGMT_WIDTH, MGMT_DEPTH);
        // displayPlot is the Plot object that is used when a property has not been given a location or size
        this.displayPlot = new Plot(DISPLAY_X, DISPLAY_Y, DISPLAY_W, DISPLAY_D);
        this.properties = new Property[MAX_PROPERTY];
        this.numberOfProperties = 0;
    }

    /** This overloaded constructor initializes the name, taxID, fee percentage, coordinate and size fields 
     * with arguments.
     * @param name Company Name
     * @param taxID Tax ID
     * @param mgmFeePer Fee Percentage
     * @param x X-coordinate
     * @param y Y-coordinate
     * @param width Property Width
     * @param depth Property Depth
     */
    public ManagementCompany(String name, String taxID, double mgmFeePer, int x, int y, int width, int depth) {
        this.name = name;
        this.taxID = taxID;
        this.mgmFeePer = mgmFeePer;
        this.plot = new Plot(x, y, width, depth);
        this.properties = new Property[MAX_PROPERTY];
        // displayPlot is the Plot object that is used when a property has not been given a location or size
        this.displayPlot = new Plot(x, y, width, depth);
        this.numberOfProperties = 0;
    }

    /** This copy constructor creates a new object as a copy of an instance of the ManagementCompany class
     * @param otherCompany copy of an object of the ManagementCompany class
     */
    public ManagementCompany(ManagementCompany otherCompany) {
        this.name = otherCompany.name;
        this.taxID = otherCompany.taxID;
        this.mgmFeePer = otherCompany.mgmFeePer;
        this.plot = new Plot(otherCompany.plot);
        this.displayPlot = new Plot(otherCompany.displayPlot); 
        this.properties = new Property[MAX_PROPERTY];
        for (int i = 0; i < otherCompany.numberOfProperties; i++) {
            this.properties[i] = new Property(otherCompany.properties[i]);
        }
        this.numberOfProperties = otherCompany.numberOfProperties;
    }

    /**addProperty passes values entered by the user to a Property Object
     * @param name Property Name
     * @param city City
     * @param rent Rent Amount
     * @param owner Owner Name
     * @return integer code based on results
     */
    public int addProperty(String name, String city, double rent, String owner) {
        return addProperty(new Property(name, city, rent, owner));
    }

    /** This overloaded addProperty method passes values entered by the user to a Property Object
     * @param name Property Name
     * @param city City
     * @param rent Rent Amount
     * @param owner Owner Name
     * @param x X-coordinate
     * @param y Y-coordinate 
     * @param width Property Width
     * @param depth Property Depth
     * @return integer code based on results
     */
    public int addProperty(String name, String city, double rent, String owner, int x, int y, int width, int depth) {
        return addProperty(new Property(name, city, rent, owner, x, y, width, depth));
    }
    
    /**This overloaded method is called by the other addProperty methods to send a result value based on the
     * following criteria: -1 if the maximum number of properties has already been reached, -2 if the 
     * property does not exist, -3 if the property crosses the boundaries of acceptability, -4 if it
     * overlaps with an existing property, and a number from 0 to 4 to indicate successful results.
     * @param property Property object passed by the other overloaded addProperty methods
     * @return integer code based on results
     */
    public int addProperty(Property property) {
        if (property == null) 
        	return -2;
        if (numberOfProperties >= MAX_PROPERTY) 
        	return -1;
        if (!(plot.encompasses(property.getPlot()))) 
        	return -3;
        for (int i = 0; i < numberOfProperties; i++) {
            if (properties[i].getPlot().overlaps(property.getPlot())) 
            	return -4;
        }
        // Adds the property to the properties array
        properties[numberOfProperties] = new Property(property);
        numberOfProperties++;
        return numberOfProperties - 1;
    }

    /**getTotalRent calculates the total rent by adding the rent of each property in the properties array
     * @return total rent of all the properties of the company
     */
    public double getTotalRent() {
        double totalRent = 0;
        for (int i = 0; i < numberOfProperties; i++) {
            totalRent += properties[i].getRentAmount();
        }
        return totalRent;
    }

    /** getHighestRentProperty performs a search that identifies the highest rent in the properties array
     * @return the highest rent value amongst all the properties in the properties array 
     */
    public Property getHighestRentProperty() {
        if (numberOfProperties == 0) 
        	return null;
        
        Property highestValue = properties[0];
        for (int i = 1; i < numberOfProperties; i++) {
            if (properties[i].getRentAmount() > highestValue.getRentAmount()) {
                highestValue = properties[i];
            }
        }
        
        return new Property(highestValue);
    }

    /** removeLastProperty removes the last Property object in the properties array, and then reduces
     * the value of the number of properties being held by the company by 1. 
     */
    public void removeLastProperty() {
        if (numberOfProperties > 0) {
            properties[numberOfProperties - 1] = null;
            numberOfProperties--;
        }
    }

    /** isPropertiesFull indicates whether the properties array is full
     * @return true, if the number of properties is greater than or equal to 5 & false if it is less than 5
     */
    public boolean isPropertiesFull() {
    	if (numberOfProperties >= MAX_PROPERTY)
    		return true;
    	else
    		return false;
        // return numberOfProperties >= MAX_PROPERTY;
    }

    /** getPropertiesCount sends the value of the number of properties held by the company
     * @return the number of properties being held by the company
     */
    public int getPropertiesCount() {
        return numberOfProperties;
    }

    /** isManagementFeeValid checks to see if the Fee Percentage is within the valid range of 0 to 100 inclusive
     * @return true, if mgmFeePer is between 0 and 100 inclusive & false, if mgmFeePer is outside this range
     */
    public boolean isManagementFeeValid() {
    	if (mgmFeePer >= 0 && mgmFeePer <= 100)
    		return true;
    	else
    		return false;
        //return mgmFeePer >= 0 && mgmFeePer <= 100;
    }

    /**getName
     * @return Company Name
     */
    public String getName() { 
    	return name; 
    }
    /**getTaxID
     * @return Tax ID
     */
    public String getTaxID() { 
    	return taxID; 
    }
    /**getMgmFeePer
     * @return Management Fee Percentage
     */
    public double getMgmFeePer() { 
    	return mgmFeePer; 
    }
    /**getPlot
     * @return Plot object
     */
    public Plot getPlot() { 
    	return new Plot(plot); 
    }
    /**getProperties 
     * @return array which is an instance of the Properties class
     */
    public Property[] getProperties() { 
    	return properties.clone(); 
    }

    /** toString displays the company and all the information of its properties
     * @return the default fields of the Plot object if there are no properties in the properties array, or
     * the company's information along with details about its properties 
     */
    @Override
    public String toString() {
    	if (numberOfProperties == 0) {
            return displayPlot.toString();
        }
    	
        StringBuilder sb = new StringBuilder();
        sb.append("List of the properties for ").append(name).append(", taxID: ").append(taxID).append("\n");
        
        sb.append("______________________________________________________\n");
        for (int i = 0; i < numberOfProperties; i++) {
            sb.append(properties[i].toString()).append("\n");
        }
        sb.append("______________________________________________________\n");
        
        double totalFee = getTotalRent() * (mgmFeePer / 100);
        sb.append("Total Management Fee: ").append(String.format("%.2f", totalFee));
        return sb.toString();
    }
}
