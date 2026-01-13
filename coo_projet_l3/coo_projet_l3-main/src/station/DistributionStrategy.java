package station;
import station.vehicle.*;

import java.util.*;
/**
 * a class for a distribution strategy
 */

public interface DistributionStrategy {
    /**
     * distribute the vehicles to the stations 
     */
    public void distribute(List<RentalStation> stations,List<Vehicle> vehicles);

}
