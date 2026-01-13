package station.vehicle;

import station.Time;

/**
 * abstract class for a Simple bike
 */
public class SimpleBike extends Bike {
    /**
     * creates a simple bike
     */
    public SimpleBike(Time time) {
        super(time);
    
    }
 
    /**
     * return a string representation of this simple bike
     *@return this simple bike's string repesentation 
     */
    public String toString() {
        return  super.toString()+ " Simple Bike";
    }

}
