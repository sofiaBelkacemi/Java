package station.visitor;
import station.vehicle.*;
public class Mechanic implements Visitor {

    private static int cpt = 0;
    private int id; 

    public Mechanic(){
        this.id = cpt;
        cpt++;
    } 


    public void visitVehicle(Vehicle v){
        v.startMaintenance();
    } 

    public String description(Vehicle v){
        return "Mechanic "+this.id+" is fixing "+v.getId();
    } 

    
} 