package station.vehicle;

import station.Time;

/**
 * Class for bike
 */

public abstract class Bike extends Vehicle {
    public static final float BIKEPRICE = 0;
    /**
     * create a bike
     */
    public Bike(Time time) {
        super(time);
        this.price =BIKEPRICE;
       
    } 

    
}