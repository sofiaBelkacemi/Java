import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import station.vehicle.*;

import station.*;

public class UserTest {
    protected Vehicle vehicle;
    private User user;

    @BeforeEach
    public void init() {
        this.vehicle = new SimpleBike(new Time());
        this.user= new User("Toji","Fushiguro", 0);
        this.user.setMoney(2*this.vehicle.totalCost()+1);
       
    }

    @Test
    public void rentingVehicleIsCorrectTest() {
        
        double moneyBefore = this.user.getMoney();

        try{ 
             this.user.rent(vehicle);
             assertEquals(vehicle, user.getVehicle());
             assertEquals(moneyBefore-this.vehicle.totalCost(),this.user.getMoney());
        }
        catch (RentingVehicleException e){

        }   

    }

   @Test
   public void rentingVehicleNotEnoughMoneyTest(){
    this.user.setMoney(this.vehicle.totalCost()-2);
    assertThrows(RentingVehicleException.class,()->{this.user.rent(this.vehicle);} );
   } 

  @Test 
  public void rentingVehicleNotAlreadyRentingAVehicleTest(){
    try{
        this.user.rent(this.vehicle);  
    } 
    catch (RentingVehicleException e){}  

    assertThrows(RentingVehicleException.class,()->{this.user.rent(this.vehicle);} );
    
   }

  @Test
  public void returnVehicleIsCorrectTest(){
    try{
        this.user.rent(this.vehicle);
        assertSame(this.vehicle,this.user.returnVehicle());
        assertNull(this.user.getVehicle());

    } 
    catch (RentingVehicleException e){

    } 
  }  
  
  @Test 
  public void returnVehicleNOVehicleToReturnTest(){
    assertThrows(RentingVehicleException.class,()->{this.user.returnVehicle();} );
  } 
  
@Test 
public void canRentReturnFalseTest(){
    this.user.setMoney(0.0);
    assertFalse(this.user.canRent(this.vehicle));

    try{
        this.user.rent(this.vehicle);
        Vehicle v = new SimpleBike(new Time());

        assertFalse(this.user.canRent(v));

    } 
    catch (RentingVehicleException e){

    } 

} 

@Test 
public void canRentReturnTrueTest(){
    this.user.setMoney(this.vehicle.totalCost()+2);
    assertTrue(this.user.canRent(this.vehicle));



}
}



