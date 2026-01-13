import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

//import javax.swing.UIDefaults.ActiveValue;

import station.vehicle.*;
import station.vehicle.state.*;
import station.visitor.Mechanic;
import station.*;

public class RentalStationTest {
    private RentalStation rental ;
    private Vehicle v1 ;
    private Vehicle v2 ;
    private ControlCenter center ;
    private User user;
    private Time time;



@BeforeEach
public void init(){
    this.time = new Time();
    this.rental= new RentalStation(this.time) ;
    this.center = ControlCenter.getInstance();
    this.rental.addObserver(this.center) ;
    this.v1=new ElectricBike(time);
    this.v2= new SimpleBike(time) ;
    this.user= new User("Toji","Fushiguro", 0);
    this.user.setMoney(this.v2.totalCost()+this.v1.totalCost()+20);


} 

@Test
public void needsDistributionReturnFalse(){
    assertFalse(this.rental.needsDistribution()) ;

    this.rental.setCapacity(1);
    this.rental.placeVehicle(this.v1);

    this.rental.getTime().setTime(2);
    assertFalse(this.rental.needsDistribution()) ;
} 

@Test
public void needsDistributionReturnTrue(){
    this.rental.getTime().setTime(17);
    assertTrue(this.rental.needsDistribution()) ;

    this.rental.setCapacity(1);
    this.rental.placeVehicle(this.v1);
    assertTrue(this.rental.needsDistribution()) ;
} 
@Test
public void canAddVehicleTest(){
    assertTrue(this.rental.canAddVehicle());

    
    this.rental.setCapacity(1);
    this.rental.placeVehicle(this.v1);
    assertFalse(this.rental.canAddVehicle());
} 

@Test
public void stealVehicleTest(){
    Thief t =new Thief() ;
    this.rental.placeVehicle(this.v1);
    this.rental.stealVehicle(t) ;
    assertSame(this.v1,t.getVehicle());
    assertFalse(this.rental.getVehicles().contains(v1));

} 
@Test
public void returnVehicleTestAddsVehicleToList(){
    try {
        this.rental.rentVehicle(this.user,this.v1) ;
        this.rental.returnVehicle(user);

        assertTrue(this.rental.getVehicles().contains(this.v1));
        assertFalse(this.user.isCurrentlyRenting());

    }
    catch (RentingVehicleException e) {
        
    }
   
} 

@Test
public void returnVehicleModifyLastVisitedTest(){
    try {
        this.rental.rentVehicle(this.user,this.v1) ;
        this.time.setTime(20);
        this.rental.returnVehicle(user);

        assertEquals(this.time.getCurrentTime(),this.rental.getLastVisited());
       

    }
    catch (RentingVehicleException e) {
        
    }

     
} 
    @Test
    public void putInMaintenanceTest(){

        assertTrue(this.v1.getState() instanceof AvailableState );
        this.v1.setNbUses(this.v1.getNbUsesMax());
        this.rental.placeVehicle(v1);
        this.rental.placeVehicle(v2);

        Mechanic m =new Mechanic();
        this.rental.putInMaintenance(m);
        assertTrue(this.v1.getState() instanceof InMaintenanceState);

    } 

     @Test
    public void fixMaintenanceNotFinishedTest(){

        
        this.v1.setState(new InMaintenanceState(v1));
        this.v2.setState(new InMaintenanceState(v2));        

        this.rental.placeVehicle(v1);
        this.rental.placeVehicle(v2);

        
        this.rental.fix();
        assertFalse(this.v1.getState() instanceof AvailableState );
        assertFalse(this.v2.getState() instanceof AvailableState );
    } 

     @Test
    public void fixMaintenanceFinishedTest(){

        
        this.v1.setState(new InMaintenanceState(v1));
        this.v2.setState(new InMaintenanceState(v2));        

        this.rental.placeVehicle(v1);
        this.rental.placeVehicle(v2);
        
        this.time.setTime(3000);
        
        this.rental.fix();
        assertTrue(this.v1.getState() instanceof AvailableState );
        assertTrue(this.v2.getState() instanceof AvailableState );

    } 

   @Test
   public void rentVehicleTest(){
    this.rental.placeVehicle(v1);
    this.rental.placeVehicle(v2);

    try {
        this.rental.rentVehicle(this.user,this.v1) ;
        assertSame(this.v1,this.user.getVehicle()) ;
        assertFalse(this.rental.getVehicles().contains(this.v1));
    } catch (RentingVehicleException e) {
        
    }


   } 
   
   @Test
   public void rentVehicleModifyLastVisitedTest(){
    try {
        this.user.rent(this.v1) ;
        this.time.setTime(20);
        this.rental.rentVehicle(user,this.v1);

        assertEquals(this.time.getCurrentTime(),this.rental.getLastVisited());
       

    }
    catch (RentingVehicleException e) {
        
    }

     
} 
@Test
public void aloneVehicleTest(){
    this.rental.placeVehicle(v1);

    assertFalse(this.rental.aloneVehicle());

    for(int i=0;i<Vehicle.MAX_WITHOUT_RENT;i++){
        this.time.incrementTime();;
    } 
    assertTrue(this.rental.aloneVehicle());

} 










}


