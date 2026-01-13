import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import station.Time;
import station.vehicle.*;

/**
 * class for SimpleBikTest
 */
public class SimpleBikeTest extends VehicleTest {
    public Vehicle createVehicle(){
        return new SimpleBike(new Time());
    } 

    @Test
    public void getTotalCost(){
        assertEquals(SimpleBike.BIKEPRICE ,this.vehicle.totalCost());
    }






}
