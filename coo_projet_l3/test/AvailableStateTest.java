import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import station.vehicle.*;
import station.vehicle.state.*;

public class AvailableStateTest extends StateTest {



    public State createState(Vehicle v) {
        return  new AvailableState(v);
        
    }
    

    @Test
    public void returnTest() {
        assertThrows(IllegalStateException.class,
                     () -> this.vehicle.getState().returnV());
    }


    @Test
    public void fixTest() {
        assertThrows(IllegalStateException.class,
                     () -> this.vehicle.getState().fix());
    } 

    @Test
    public void tooLongWithoutRentTest(){
    assertFalse(this.state.tooLongWithoutRent());
    for(int i=0;i< Vehicle.MAX_WITHOUT_RENT; i++){
        this.time.incrementTime();
    }  
    assertTrue(this.state.tooLongWithoutRent());
   } 
}
