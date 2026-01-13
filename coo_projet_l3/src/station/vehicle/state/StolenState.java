package station.vehicle.state ;

import station.vehicle.Vehicle;

public class StolenState extends State {

    /**
     * creates a Stolen state to a given vehicle
     * @param vehicle the given vehicle associated with the available state
     */
    public StolenState(Vehicle vehicle) {
        super(vehicle);
    }
    
    /**
     * attempts to steal the vehicle.
     *
     * @throws IllegalStateException because the vehicle is currently stolen
     */
    public void steal() throws IllegalStateException {
        throw new IllegalStateException("Impossible : vehicle is already  stolen");

        
    }

    /**
     * attempts to rent the vehicle.
     *
     * @throws IllegalStateException because the vehicle is currently stolen
     */
    public void rent() throws IllegalStateException  {
        throw new IllegalStateException("Impossible : vehicle is stolen");
        
    }

    /**
     * attempts to return the vehicle.
     *
     * @throws IllegalStateException because the vehicle is currently stolen
     */
    public void returnV() throws IllegalStateException {
        throw new IllegalStateException("Impossible : vehicle is stolen");
 }

    /**
     * attempts to steal change the vehicle's state toinMaintenance
     *
     * @throws IllegalStateException because the vehicle is currently stolen
     */
    public void inMaintenance()throws IllegalStateException  {
        throw new IllegalStateException("Impossible : vehicle is stolen"); 
}

    /**
     * attempts to change the vehicle's state to available
     *
     * @throws IllegalStateException because the vehicle is currently stolen
     */
    public void fix() throws IllegalStateException {
        throw new IllegalStateException("Impossible : vehicle is stolen");
    }

    /**
     * returns true if the vehicle is available and hasn't be rented for MAX_WITHOUT_RENT or more and false otherwise
     * @return true if the vehicle hasn't be rented for too long
     */
    public boolean tooLongWithoutRent(){
        return false;

    } 

    /**
     *  return a description of the vehicle's state
     *@return a string representing the vehicle as stolen
     */
    public String toString() {
        return this.vehicle.toString()+ " is stolen" ;
    }


    
}