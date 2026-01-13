package station.visitor;
import station.vehicle.*;

/** 
 * a class mock MechanicMock for the class Mechanic 
 */
public class MechanicMock extends Mechanic {

    private int nbVisits;

    public MechanicMock(){
        super();
        this.nbVisits =0;
    } 


    public void visitVehicle(Vehicle v){
        super.visitVehicle(v);
        this.nbVisits++;
    } 

    public int getNbVisits(){
        return this.nbVisits;
    } 

    
} 