import station.Time;
import station.vehicle.*;
import station.visitor.*;
import station.vehicle.state.InMaintenanceState;


import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;


public abstract class  VisitorTest{

    protected Visitor visitor;
    protected Vehicle vehicle;

    public abstract Visitor createVisitor();

   @BeforeEach 
   public void init(){
    this.visitor = createVisitor();
    this.vehicle= new SimpleBike(new Time());
   } 

 @Test
public void visitVehicleTest() {
    this.visitor.visitVehicle(this.vehicle);
    assertTrue(this.vehicle.getState() instanceof InMaintenanceState);
    assertEquals(this.vehicle.getTime().getCurrentTime(), this.vehicle.getMaintenanceStart());
}
 


} 