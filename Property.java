package application;
/*
* Class: CMSC203
* Instructor: Ahmed Tarek
* Description: The Property class allows a user to create a rental property with details such as
* property name, city, rent amount, owner, and its plot.
* Due: 10/29/2025
* Platform/compiler: Javac
* I pledge that I have completed the programming
* assignment independently. I have not copied the code
* from a student or any source. I have not given my code
* to any student.
Print your Name here: Lokesh Sai Dasari
*/

/** The Property class allows a user to create a rental property with details such as
 * property name, city, rent amount, owner, and its plot.
 * @author Lokesh Sai Dasari
 * @version 1.0.0
 */
public class Property {
    private String propertyName, city, owner;
    private double rentAmount;
    private Plot plot;

    /**
     * The no-arg constructor assigns initial values to the private fields of the class.
     */
    public Property() {
        this.propertyName = "";
        this.city = "";
        this.owner = "";
        this.rentAmount = 0.0;
        this.plot = new Plot();
    }

    /** The parametrized constructor assigns argument values to the private fields of the class.
     * @param propertyName Property Name
     * @param city City
     * @param rentAmount Rent Amount
     * @param owner Owner Name
     */
    public Property(String propertyName, String city, double rentAmount, String owner) {
        this.propertyName = propertyName;
        this.city = city;
        this.owner = owner;
        this.rentAmount = rentAmount;
        this.plot = new Plot();
    }

    /** The parametrized constructor assigns argument values to the private fields of the class.
     * @param propertyName Property Name
     * @param city City 
     * @param rentAmount Rent Amount
     * @param owner Owner Name
     * @param x X-coordinate
     * @param y Y-coordinate
     * @param width Property Width
     * @param depth Property Depth
     */
    public Property(String propertyName, String city, double rentAmount, String owner, int x, int y, int width, int depth) {
        this.propertyName = propertyName;
        this.city = city;
        this.owner = owner;
        this.rentAmount = rentAmount;
        this.plot = new Plot(x, y, width, depth);
    }

    /** This copy constructor creates a copy of an object of the Property class
     * @param otherProperty copy of an instance of the Property class
     */
    public Property(Property otherProperty) {
        this.propertyName = otherProperty.propertyName;
        this.city = otherProperty.city;
        this.owner = otherProperty.owner;
        this.rentAmount = otherProperty.rentAmount;
        this.plot = new Plot(otherProperty.plot);
    }

    /**sets value of propertyName
     * @param propertyName Property Name
     */
    public void setPropertyName(String propertyName) { 
    	this.propertyName = propertyName; 
    }
    /**
     * sets value of city
     * @param city City
     */
    public void setCity(String city) {
    	this.city = city; 
    }
    /**
     * sets value of owner
     * @param owner Owner Name
     */
    public void setOwner(String owner) { 
    	this.owner = owner;
    }
    /**
     * sets value of rentAmount
     * @param rentAmount Rent Amount
     */
    public void setRentAmount(double rentAmount) { 
    	this.rentAmount = rentAmount;
    }
    
    /**
     * getPropertyName
     * @return Property Name
     */
    public String getPropertyName() { 
    	return propertyName;
    }
    /**
     * getCity
     * @return City
     */
    public String getCity() { 
    	return city; 
    }
    /**
     * getOwner
     * @return Owner Name
     */
    public String getOwner() { 
    	return owner;
    }
    /**
     * getRentAmount
     * @return Rent Amount
     */
    public double getRentAmount() {
    	return rentAmount; 
    }
    /**
     * getPlot
     * @return new Plot object
     */
    public Plot getPlot() { 
    	return new Plot(plot); }

    @Override
    /**
     * toString returns a string containing the property's name, city, owner's name and its rent amount  
     */
    public String toString() {
        return (propertyName + "," + city + "," + owner + "," + rentAmount);
    }
}
