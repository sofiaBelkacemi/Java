package station.vehicle;

import station.Time;

/**
 * Class for bike
 */

public abstract class Bike extends Vehicle {
    public static final double BIKEPRICE = 1.70;
    /**
     * create a bike with a given time
     *@param time the given time
     */
    public Bike(Time time) {
        super(time);
        this.price =BIKEPRICE;
       
    } 

    
}