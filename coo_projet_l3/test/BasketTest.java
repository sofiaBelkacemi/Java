import station.Time;
import station.vehicle.*;

public class BasketTest extends VehicleTest {

    
    public Vehicle createVehicle(Time time) {
        
        Vehicle v = new SimpleBike(time) ;
        return new Basket(v);
    }

}

    




