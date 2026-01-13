package station.visitor;
import station.vehicle.*;

/**
 * Class for Mechanic
 */

public class Mechanic implements Visitor {

    private static int cpt = 0;
    private int id; 

    /**
    * builds a mechanic
    */
    public Mechanic(){
        this.id = cpt;
        cpt++;
    } 

    /** visits a given vehicle
    *@param v the given vehicle 
    */
    public void visitVehicle(Vehicle v){
        v.startMaintenance();
    } 
    /**
     * a desription of the maintenance
     * @param v     the vehicle put in maintenance 
     * @return a string description of the maintenance 
     */
    public String description(Vehicle v){
        return "Mechanic "+this.id+" is fixing "+v.getId();
    } 

    
} 