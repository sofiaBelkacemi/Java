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
        int checkedStations;

        for (Vehicle vehicle : vehicles) {
            checkedStations = 0;
            while (!stations.get(index).canAddVehicle()) {
                index = (index + 1) % stations.size();
                checkedStations++;

           
                if (checkedStations == stations.size()) {
                    return; // stop the distribution 
                }
            }

        stations.get(index).placeVehicle(vehicle);
        index = (index + 1) % stations.size();
        }
    }
}

