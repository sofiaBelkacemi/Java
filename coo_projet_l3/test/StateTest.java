import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import station.Time;
import station.vehicle.*;
import station.vehicle.state.*;
/**
 * abstract class for state tests
 */

public abstract class StateTest {
     protected Vehicle vehicle;
     protected State state ;
     protected Time time;


    public abstract State createState(Vehicle v);
    
    @BeforeEach
    public void init(){
        this.time= new Time();
        this.vehicle= new SimpleBike(this.time);
        this.state= createState(this.vehicle) ;
        this.vehicle.setState(this.state);
    }

    @Test
    public void rentTest() {
        this.vehicle.getState().rent();
        assertTrue(this.vehicle.getState() instanceof RentedState);
    } 

    @Test
    public void returnTest() {
        this.vehicle.getState().returnV();
        assertTrue(this.vehicle.getState() instanceof AvailableState);
    }

    @Test
    public void inMaintenanceTest() {
        this.vehicle.getState().inMaintenance();
        assertTrue(this.vehicle.getState() instanceof InMaintenanceState);
    }

    @Test
    public void stealTest() {
        this.vehicle.getState().steal();
        assertTrue(this.vehicle.getState() instanceof StolenState);
    } 

    @Test
    public void fixTest() {
        this.vehicle.getState().fix();
        assertTrue(vehicle.getState() instanceof AvailableState);    
    }

    @Test
    public void tooLongWithoutRentTest(){
    assertFalse(this.state.tooLongWithoutRent());
    for(int i=0;i< Vehicle.MAX_WITHOUT_RENT; i++){
        this.time.incrementTime();
    }  
    assertFalse(this.state.tooLongWithoutRent());
   } 

}
