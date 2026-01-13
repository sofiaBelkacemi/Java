import station.Time;
import station.vehicle.*;


/**
 * class for basketTest
 */
public class BasketTest extends VehicleTest {

    
    public Vehicle createVehicle() {
        
        Vehicle v = new SimpleBike(new Time()) ;
        return new Basket(v);
    }

}

    




