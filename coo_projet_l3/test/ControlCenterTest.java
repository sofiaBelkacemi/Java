import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import station.vehicle.*;
import station.*;
import java.util.*;


public class ControlCenterTest{
    private ControlCenter controlCenter;
    private Time time;
    private Vehicle v1;
    private Vehicle v2;
    private Vehicle v3;
    private RentalStation station1 ;
    private RentalStation station2 ;

   @BeforeEach
   public void init(){
    this.time = new Time();

    this.controlCenter= ControlCenter.getInstance();
    this.controlCenter.getStations().clear();
  

    this.station1 =new RentalStation(this.time);
    this.station2 =new RentalStation(this.time);

    this.v1= new SimpleBike(time);
    this.v2= new SimpleBike(time);
    this.v3= new ElectricBike(time);

    this.station1.placeVehicle(v1);
    this.station1.placeVehicle(v2);
    this.station2.placeVehicle(v3);

    this.controlCenter.addStation(station1);
    this.controlCenter.addStation(station2);



   }  

  @Test 
  public void gatherVehiclesTest(){
    List<Vehicle> vehicleListe=this.controlCenter.gatherVehicles() ;
    List<RentalStation> stationsListe= controlCenter.getStations();

    for(RentalStation station : stationsListe){

        assertTrue(station.isEmpty());
    } 
    assertTrue(vehicleListe.contains(v1));
    assertTrue(vehicleListe.contains(v2));
    assertTrue(vehicleListe.contains(v3));

  } 
  
  @Test
  public void needsDistributionEmptyStationTest(){
    station2.clearStation();
    assertFalse(this.controlCenter.needsDistribution());
    for(int i=0; i<RentalStation.MAX_WITH_NO_INTERRACTION+1;i++){
        this.time.incrementTime();
    } 
    assertTrue(this.controlCenter.needsDistribution());

  }
  
 @Test 
  public void needsDistributionFullStationTest(){
    
    for(int i=0; i<RentalStation.MAX_WITH_NO_INTERRACTION+1;i++){
        this.time.incrementTime();
    }
    assertFalse(this.controlCenter.needsDistribution());

    station2.setCapacity(1);
    assertTrue(this.controlCenter.needsDistribution());

  } 
 

} 