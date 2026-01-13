package station.vehicle;



/**
 * a class for a bell accessory
 */

public class Bell extends Accessory{
    public static final double BELLPRICE = 0.30;
    /**
     * creates a Bell with a given vehicle
     * @param vehicle the given vehicle
     */
    public Bell(Vehicle vehicle) {
        super(vehicle);
        this.price = BELLPRICE ;
        this.name = "bell";   
    }

}
