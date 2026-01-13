import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import station.*;
import station.vehicle.*;


public abstract class DistributionStrategyTest {

    protected DistributionStrategy strat ;
    protected RentalStation station1 ;
    protected RentalStation station2 ;
    protected Vehicle v1 ;
    protected Vehicle v2 ;
    protected Vehicle v3 ;

    protected List<Vehicle> vehicles;
    protected List<RentalStation> stations;



    protected abstract DistributionStrategy createDistributionStrategy();


   @BeforeEach
   public void init(){
    Time t =new Time() ;
    this.station1 = new RentalStation(t);
    this.station2= new RentalStation(t);

    this.v1= new ElectricBike(new Time());
    this.v2= new SimpleBike(new Time());
    this.v3 = new Basket(new SimpleBike(new Time()));

    this.vehicles = java.util.List.of(v1, v2, v3);
    this.stations = java.util.List.of(station1, station2);

    this.strat= this.createDistributionStrategy();
   }  


   @Test
    public void testEmptyStationsThrowsException() {
        var vehicles = java.util.List.of(v1, v2);

        assertThrows(IllegalArgumentException.class, () -> {strat.distribute(java.util.List.of(),vehicles);});
    }
  
   @Test
   public void testEmptyVehiclesDoesNothing() {
    strat.distribute(stations, List.of());

    assertTrue(station1.getVehicles().isEmpty());
    assertTrue(station2.getVehicles().isEmpty());
}


}
