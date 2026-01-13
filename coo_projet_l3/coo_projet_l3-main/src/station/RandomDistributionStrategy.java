package station;
import station.vehicle.*;
import java.util.List;
import java.util.Random;

public class RandomDistributionStrategy implements DistributionStrategy {

    private final Random random = new Random();

    @Override
    public void distribute(List<RentalStation> stations,List<Vehicle> vehicles) {
        if (stations == null || stations.isEmpty()) {
            throw new IllegalArgumentException("no station disponible");
        }

        for (Vehicle vehicle : vehicles) {
            int index = random.nextInt(stations.size());
            RentalStation station = stations.get(index);
            station.placeVehicle(vehicle);
        }
    }
}
