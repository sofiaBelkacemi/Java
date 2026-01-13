import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import station.Time;
import station.vehicle.*;
import station.vehicle.state.*;

public class StolenStateTest {

    protected Vehicle vehicle;
    protected State state;

    @BeforeEach
    public void init() {
        this.vehicle = new SimpleBike(new Time());
        this.state = new StolenState(this.vehicle);
        this.vehicle.setState(this.state);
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
