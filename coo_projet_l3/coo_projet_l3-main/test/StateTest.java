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

    // protected int nbuse = 0;

    public abstract State createState(Vehicle v);
    /* 
    protected abstract void assertExpectedAfterRent();
    protected abstract void assertExpectedAfterReturn();
    protected abstract void assertExpectedAfterSteal();
    protected abstract void assertExpectedAfterInMaintenance();
    protected abstract void assertExpectedAfterFix();

*/
    @BeforeEach
    public void init(){
        this.vehicle= new SimpleBike(new Time());
        this.state= createState(this.vehicle) ;
        this.vehicle.setState(this.state);
    }

    @Test
    public void rentTest(){
       // this.nbuse = this.vehicle.getNbUses();
        this.vehicle.getState().rent();
        assertTrue(this.vehicle.getState() instanceof RentedState); 
       // assertEquals(this.nbuse+1, this.vehicle.getNbUses());     
    } 

    @Test
    public void returnVTest(){
        
        assertEquals(this.vehicle.getState(), state);     
    } 

    @Test
    public void inMaintenanceTest(){
        
        assertEquals(this.vehicle.getState(), state);     
    } 

    @Test
    public void stealTest(){
        
        assertEquals(this.vehicle.getState(), state);     
    } 

    @Test
    public void fixTest(){
        
        assertEquals(this.vehicle.getState(), state);     
    } 

}
