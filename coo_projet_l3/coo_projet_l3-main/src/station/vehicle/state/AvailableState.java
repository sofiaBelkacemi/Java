package station.vehicle.state;

import station.vehicle.Vehicle;

/**
 * a class for an available state
 */

public class AvailableState extends State {
    /**
     * creates an available state to a goven vehicle
     * @param vehicle the given vehicle associated with the available state
     */
    public AvailableState(Vehicle vehicle) {
        super(vehicle);
        
    }

    /**
     *  changes the vehicle's state to stolen
     */
    public void steal() {
        changeState(new StolenState(this.vehicle));
        
    }

    /**
     *  changes the vehicle's state to rented
     */
    public void rent() {
        changeState(new RentedState(this.vehicle));
        
    }


    /**
     *  changes the vehicle's state to in maintenance 
     */
    public void inMaintenance() {
        changeState(new InMaintenanceState(this.vehicle));
    }

    /**
     *  attempts to change the vehicle's state to available
     * @throws IllegalStateException because the vehicle is already available
     */
    @Override
    public void returnV() {
        throw new IllegalStateException("Impossible : vehicle is available");
    } 

    /**
     *  attempts to change the vehicle's state to available
     * @throws IllegalStateException because the vehicle is already
     */
    @Override
    public void fix() {
        throw new IllegalStateException("Impossible : vehicle is  available");
         }


    /**
     *  return a description of the vehicle's state
     *@return a string representing the vehicle as available
     */
    @Override
    public String toString() {
        return " is available";
    }

}