import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import station.Time;
import station.vehicle.*;

/**
 * class for ElectricBikeTest
 */
public class ElectricBikeTest extends VehicleTest {
    public Vehicle createVehicle(Time time){
        return new ElectricBike(time);
    }

    @Test
    public void getTotalCostTest(){
        assertEquals(ElectricBike.ELECTRICBIKEPRICE ,this.vehicle.totalCost());
    }


}