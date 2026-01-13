import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import station.Thief;
import station.Time;
import station.vehicle.*;
import station.vehicle.state.StolenState;

public class ThiefTest{
    private Vehicle v;
    private Thief thief;

   @BeforeEach
   public void init() {
    this.v= new SimpleBike(new Time());
    this.thief= new Thief();
   } 

  @Test
  public void StealTest(){
    this.thief.steal(this.v);
    assertTrue(this.v.getState() instanceof StolenState);

  }  
    
} 