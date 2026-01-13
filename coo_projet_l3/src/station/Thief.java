package station;
import station.vehicle.Vehicle;

/**
 * a class for thief
 */
public class Thief {

    private static int cpt = 0; // Used to generate unique thief IDs

    private int id;

    private Vehicle vehicle;

    /**
     * Creates a thief 
     */
    public Thief() {
        this.id = cpt++;
    }


    /**
     * return the thief's id.
     * @return the user id
     */
    public int getId(){
        return this.id;
    }



    /**
     * return the thief's stolen vehicle 
     * @return the thief's stolen 
     */
    public Vehicle getVehicle(){
        return this.vehicle;
    }

    /**
     * Assigns a given vehicle to the thief and changes its state
     * @param vehicle the stolen vehicle
     */
    public void steal(Vehicle vehicle) {
        vehicle.steal();
        this.vehicle = vehicle;
    }

    /**
     * a string to desrcribe the theft 
     *@return a description of the theft 
     */
    public String descriptionTheft(){
        return ("Vehicle "+this.vehicle.getId()+" has been stolen");
    }  
}