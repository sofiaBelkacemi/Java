package station;

import java.util.List;

import station.vehicle.Vehicle;

/**
 * a class for a roud robin distribution strategy
 */

public class RoundRobinDistributionStrategy implements DistributionStrategy {

    @Override
    public void distribute(List<RentalStation> stations, List<Vehicle> vehicles) {
        if (stations == null || stations.isEmpty()) {
            throw new IllegalArgumentException(" no station disponible");
        }

        int index = 0;

        for (Vehicle vehicle : vehicles) {
            RentalStation station = stations.get(index);
            station.placeVehicle(vehicle);

            index = (index + 1) % stations.size();
        }
    }

} 
