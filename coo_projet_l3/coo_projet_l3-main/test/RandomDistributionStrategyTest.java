import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import station.*;
import station.vehicle.*;

/**
 * 
 */
public class RandomDistributionStrategyTest extends DistributionStrategyTest {

    @Override
    protected DistributionStrategy createDistributionStrategy() {
        return new RandomDistributionStrategy();
    }

    
    @Test
    public void testRandomDistributionTotalCount() {
        
        strat.distribute(stations, vehicles);  

       
        int total = station1.getVehicles().size() + station2.getVehicles().size();
        assertEquals(3, total);
    }

    
    @Test
    public void testRandomDistributionNoStationEmptyIfManyVehicles() {
        Time time =new Time();
        List<Vehicle> vehicles = List.of(v1, v2, v3, new SimpleBike(time), new SimpleBike(time));
    
        strat.distribute(this.stations, vehicles);  

        
        assertTrue(station1.getVehicles().size() > 0);
        assertTrue(station2.getVehicles().size() > 0);
    }

  
}
