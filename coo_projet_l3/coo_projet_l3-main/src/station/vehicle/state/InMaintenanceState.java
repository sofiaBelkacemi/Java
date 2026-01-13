package station.vehicle.state;

import station.vehicle.Vehicle;
/**
 * a class for an in maintenance state
 */
public class InMaintenanceState extends State{
    /**
     * creates an in maintenance state to a given vehicle
     * @param vehicle the given vehicle associated with the in maintenance state
     */
    public InMaintenanceState(Vehicle vehicle) {
        super(vehicle);
        
    }
    
    /**
     *  attempts to change the vehicle's state to stolen
     * @throws IllegalStateException because the vehicle is currently in maintenance
     */
    @Override
    public void steal() {
        throw new IllegalStateException("Impossible : vehicle is in maintenance");
    }

    /**
     *  attempts to change the vehicle's state to rented
     * @throws IllegalStateException because the vehicle is currently in maintenance
     */
    @Override
    public void rent() {
       throw new IllegalStateException("Impossible : vehicle is in maintenance");
}
    /**
     *  attempts to change the vehicle's state to inMaintenance
     * @throws IllegalStateException because the vehicle is already in maintenance 
     */
    @Override
    public void inMaintenance() {
        throw new IllegalStateException("Impossible : vehicle is already in maintenance");
    }

    /**
     *  attempts to change the vehicle's state to available
     * @throws IllegalStateException because the vehicle is currently in maintenance
     */
    @Override
    public void returnV() {
        throw new IllegalStateException("Impossible : vehicle is in maintenance");
  }
    /**
     * change the vehicle's state to available
     */
    public void fix(){
        changeState(new AvailableState(this.vehicle));

    }

    /**
     *  return a description of the vehicle's state
     *@return a string representing the vehicle as in maintenance 
     */
    @Override
    public String toString() {
        return " is in maintenance";
    }

}
