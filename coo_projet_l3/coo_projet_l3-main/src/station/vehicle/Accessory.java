package station.vehicle ;
//import java.util.*;

/**
 * an abstract class for accessory
 */


public abstract class Accessory extends Vehicle {

    public static final float ACCESSORYPRICE = 2;
    protected Vehicle vehicle ;
    protected String name ;
      
    
    /**
     * creates a new accessory with an id, a price , and a given vehicle 
     * @param vehicle the given vehicle 
     */
    public Accessory(Vehicle vehicle) {
        super(vehicle.getTime());
        this.vehicle = vehicle;
        this.price = ACCESSORYPRICE ;
    } 

    /**
     * return the accessory's name
     * @return this accessory's name
     */
    public String getName(){
        return this.name;
    } 

    /**
     * return the accessory's vehicle
     * @return this accessory's vehicle
     */
    public Vehicle getVehicle() {
        return this.vehicle ;
    }

    

    /**
     * return the total cost of the vehicle with the accessory
     * @return this accessory's price plus the vehicle's price
     */
    public float totalCost() {
        return this.price+this.vehicle.totalCost();
    }
    
    /**
     * return the maximum number of use of the accessory's vehicle
     *@return  the maximum number of use of this accessory's vehicle
     */
    public int getNbUsesMax() {
        return this.vehicle.getNbUsesMax();
    }

    /**
     * return a string representation of the accessory and its vehicle
     *@return  a string representation of the accessory and its vehicle
     * 
     */
    public String toString() {
        return  this.vehicle.toString()+" with "+this.getName();
    }
}
