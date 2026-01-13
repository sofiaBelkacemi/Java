import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import station.Time;
import station.vehicle.*;

/**
 * class for ElectricBikeTest
 */
public class ElectricBikeTest extends VehicleTest {
    public Vehicle createVehicle(){
        return new ElectricBike(new Time());
    }

    @Test
    public void getTotalCostTest(){
        assertEquals(ElectricBike.BIKEPRICE ,this.vehicle.totalCost());
    }


}