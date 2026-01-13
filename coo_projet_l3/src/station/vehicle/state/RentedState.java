package station.vehicle.state;

import station.vehicle.Vehicle;
/**
 * a class to RentedState
 */

public class RentedState extends State{
    /**
     * creates a Rentedstate to a given vehicle
     * @param vehicle the given vehicle associated with the rentedState 
     */
    public RentedState(Vehicle vehicle) {
        super(vehicle);
        
    }

    /**
     * attempts to steal the vehicle.
     *
     * @throws IllegalStateException because the vehicle is currently rented
     */
    public void steal() {
        throw new IllegalStateException("Impossible : vehicle is rented");
        
    }

    /**
     * attempts to rent the vehicle
     * @throws IllegalStateException because the vehicle is currently rented
     */
    public void rent() {
        throw new IllegalStateException("Impossible : vehicle is rented");
        
    }

    /**
     * changes the vehicle's state to available
     */
    public void returnV() {
        changeState(new AvailableState(this.vehicle));
    }


    /**
     *  attempts to change the vehicle's state to inMaintenance
     * @throws IllegalStateException because the vehicle is currently rented
     */
    public void inMaintenance() {
        throw new IllegalStateException("Impossible : vehicle is rented");         }

    /**
     *  attempts to fix the vehicle
     * @throws IllegalStateException because the vehicle is currently rented
     */
    public void fix(){
        throw new IllegalStateException("Impossible : vehicle is rented");
       
    }
    
    /**
     * returns true if the vehicle is available and hasn't be rented for MAX_WITHOUT_RENT or more and false otherwise
     * @return true if the vehicle hasn't be rented for too long
     */
    public boolean tooLongWithoutRent(){
        return false;

    } 


    @Override
    /**
     *  return a description of the vehicle's state
     *@return a string representing the vehicle as rented 
     */
    public String toString() {
        return " is rented" ;
    } 

}
