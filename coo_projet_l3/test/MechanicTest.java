import station.visitor.*;

public class MechanicTest extends VisitorTest{

public Visitor createVisitor(){
    return new Mechanic();
} 

} 