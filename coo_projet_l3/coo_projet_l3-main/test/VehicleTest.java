import station.vehicle.*;
import station.vehicle.state.*;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * abstract class for vehicle tests
 */

public abstract class VehicleTest {
    protected Vehicle vehicle;

    public abstract Vehicle createVehicle();


    @BeforeEach
    public void init(){
        this.vehicle= createVehicle() ;
    } 



    @Test
    public void NbUsesMaxTest() {
        assertTrue(this.vehicle.getNbUsesMax()<= 10);
        assertTrue(this.vehicle.getNbUsesMax()>0);

    }

    @Test
    public void getsUsedTest(){
        int nbUsesBefore= this.vehicle.getNbUses();
        this.vehicle.getsUsed();
        assertEquals(nbUsesBefore+1,this.vehicle.getNbUses()) ;      
    } 

    @Test
    public void needsMaintenanceTest(){
        this.vehicle.setNbUses(0);
        assertFalse(this.vehicle.needsMaintenance());
        this.vehicle.setNbUses(this.vehicle.getNbUsesMax());
        assertTrue(this.vehicle.needsMaintenance());
    } 

   @Test
   public void rentIsCorrect(){
    this.vehicle.setNbUses(this.vehicle.getNbUsesMax() - 1);
    int currentNbUses = this.vehicle.getNbUses();
    this.vehicle.rent();

    assertEquals(currentNbUses + 1, this.vehicle.getNbUses());
    assertTrue(this.vehicle.getState() instanceof RentedState);

   }  

  @Test
  public void canBeRentedTestOk(){
    this.vehicle.setNbUses(10);
    this.vehicle.setNbUsesMax(11);
    assertTrue(this.vehicle.canBeRented());

  }  

 @Test
 public void canBeRentedTestNotOk(){
    // nbUses to grand
    this.vehicle.setNbUses(11);
    this.vehicle.setNbUsesMax(11);
    assertFalse(this.vehicle.canBeRented());

    // vehicle's state not available
    this.vehicle.startMaintenance();
    assertFalse(this.vehicle.canBeRented());
 }  


 @Test
public void maintenanceNotFinishedTest(){
    this.vehicle.startMaintenance();
    assertFalse(this.vehicle.finishedMaintenance());
}


@Test 
public void finishedMaintenanceTest(){
    this.vehicle.startMaintenance();
    for (int i=0; i < Vehicle.MAINTENANCE_TIME;i++){
        this.vehicle.getTime().incrementTime();

    } 
    assertTrue(this.vehicle.finishedMaintenance());
}  

@Test
public void fixTest(){
    this.vehicle.setNbUses(this.vehicle.getNbUsesMax());
    this.vehicle.startMaintenance();
    this.vehicle.fix();
    assertTrue(this.vehicle.getState() instanceof AvailableState);
    assertEquals(0,this.vehicle.getMaintenanceStart());
    assertEquals(0,this.vehicle.getNbUses());

} 
    
}
