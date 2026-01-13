package station.vehicle.state ;

import station.vehicle.Vehicle;
/**
 *  an abstract class for state 
 */
public abstract class State {
    protected Vehicle vehicle;
    /**
     * create a state with a given vehicle
     * @param vehicle the given vehicle
     */
    public State(Vehicle vehicle) {
        this.vehicle = vehicle;

    }
    /**
     * changes the vehicle's state to stolen
     */
    public abstract void steal();

    /**
     * changes the vehicle's state to rented
     */
    public abstract void rent();

    /**
     * changes the vehicle's state to available
     */
    public abstract void returnV();

    /**
     * changes the vehicle's state to inMaintenance
     */
    public abstract void inMaintenance();

    /**
     * changes the vehicle's state to available
     */
    public abstract void fix();
     
    /**
     * change the vehicle's actual state to a new given one
     * @param newState the new vehicle's state
     */
    protected void changeState(State newState) {
        this.vehicle.setState(newState);
    }

    /**
     * returns true if the vehicle is available and hasn't be rented for MAX_WITHOUT_RENT or more and false otherwise
     * @return true if the vehicle hasn't be rented for too long
     */
    public abstract boolean tooLongWithoutRent();

    /**
     * description of the vehicle's state
     * @return a string representing the vehicle's state
     */
    public abstract String toString();

}