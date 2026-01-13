package station.vehicle ;
//import station.vehicle.*;

/**
 * a class for a basket accessory
 */

public class Basket extends Accessory {
    public static final double BASKETPRICE = 0.20;
    /**
     * create a basket with a given vehicle
     * @param vehicle the given vehicle 
     */
    public Basket(Vehicle vehicle) {
        super(vehicle);
        this.price = BASKETPRICE ;
        this.name = "basket";   
    }

   
}
