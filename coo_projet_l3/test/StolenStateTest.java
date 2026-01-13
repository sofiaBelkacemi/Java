import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;


import station.vehicle.*;
import station.vehicle.state.*;

public class StolenStateTest extends StateTest {


    public State createState(Vehicle v) {
        return  new StolenState(v);
        
    }
    
    @Test
    public void rentTest() {
        assertThrows(IllegalStateException.class,
                     () -> this.vehicle.getState().rent());
    }

    @Test
    public void stealTest() {
        assertThrows(IllegalStateException.class,
                     () -> this.vehicle.getState().steal());
    }

    @Test
    public void returnTest() {
        assertThrows(IllegalStateException.class,
                     () -> this.vehicle.getState().returnV());
    }

    @Test
    public void inMaintenanceTest() {
        assertThrows(IllegalStateException.class,
                     () -> this.vehicle.getState().inMaintenance());
    }

    @Test
    public void fixTest() {
        assertThrows(IllegalStateException.class,
                     () -> this.vehicle.getState().fix());
    }

   

    
}
