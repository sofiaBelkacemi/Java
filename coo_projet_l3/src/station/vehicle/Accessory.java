package station.vehicle ;
import station.*;
//import java.util.*;

/**
 * an abstract class for accessory
 */


public abstract class Accessory extends Vehicle {

    protected Vehicle vehicle ;
    protected String name ;
      
    
    /**
     * creates a new accessory with an id, a price , and a given vehicle 
     * @param vehicle the given vehicle 
     */
    public Accessory(Vehicle vehicle) {
        super(vehicle.getTime());
        this.vehicle = vehicle;
        
    } 

    /**
     * return the accessory's name
     * @return this accessory's name
     */
    public String getName(){
        return this.name;
    } 

    /**
     * return the accessory's current time
     * @return the accessory's current time
     */
    public Time getTime(){
        return this.vehicle.getTime();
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
    public double totalCost() {
        return this.price+this.vehicle.totalCost();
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
