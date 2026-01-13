import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import station.Time;
import station.vehicle.*;

/**
 * class for SimpleBikTest
 */
public class SimpleBikeTest extends VehicleTest {
    public Vehicle createVehicle(Time time){
        return new SimpleBike(time);
    } 

    @Test
    public void getTotalCost(){
        assertEquals(SimpleBike.BIKEPRICE ,this.vehicle.totalCost());
    }






}
