import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import station.*;
public class RoundRobinDistributionStrategyTest extends DistributionStrategyTest {

    @Override
    protected DistributionStrategy createDistributionStrategy() {
        return new RoundRobinDistributionStrategy();
    }

    @Test
    public void testRoundRobinDistribution() {
        
        strat.distribute(this.stations, this.vehicles);

    
        assertEquals(2, station1.getVehicles().size());
        assertEquals(1, station2.getVehicles().size());

        assertTrue(station1.getVehicles().contains(v1));
        assertTrue(station1.getVehicles().contains(v3));
        assertTrue(station2.getVehicles().contains(v2));
    }

    
}

