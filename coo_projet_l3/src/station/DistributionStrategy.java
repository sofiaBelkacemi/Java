package station;
import station.vehicle.*;

import java.util.*;
/**
 * a class for a distribution strategy
 */

public interface DistributionStrategy {
    /**
     * distribute the given vehicles to the given stations
     * @param stations the given  stations
     *@param vehicles the given vehicles 
     */
    public void distribute(List<RentalStation> stations,List<Vehicle> vehicles);

}