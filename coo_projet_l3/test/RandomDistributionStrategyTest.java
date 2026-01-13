import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import station.*;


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

    
    

  
}
