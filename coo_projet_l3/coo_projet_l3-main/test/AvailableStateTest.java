import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import station.Time;
import station.vehicle.*;
import station.vehicle.state.*;

public class AvailableStateTest {

    protected Vehicle vehicle;
    protected State state;

    @BeforeEach
    public void init() {
        this.vehicle = new SimpleBike(new Time());
        this.state = new AvailableState(this.vehicle);
        this.vehicle.setState(this.state);
    }

    @Test
    public void rentTest() {
        this.vehicle.getState().rent();
        assertTrue(this.vehicle.getState() instanceof RentedState);
    }

    @Test
    public void stealTest() {
        this.vehicle.getState().steal();
        assertTrue(this.vehicle.getState() instanceof StolenState);
    }

    @Test
    public void returnTest() {
        assertThrows(IllegalStateException.class,
                     () -> this.vehicle.getState().returnV());
    }

    @Test
    public void inMaintenanceTest() {
        this.vehicle.getState().inMaintenance();
        assertTrue(this.vehicle.getState() instanceof InMaintenanceState);
    }

    @Test
    public void fixTest() {
        assertThrows(IllegalStateException.class,
                     () -> this.vehicle.getState().fix());
    } 
}
