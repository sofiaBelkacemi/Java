package station;
/**
 * class for   RentingVehicleException
 * Thrown to indicate that a user attempted to return a vehicle
 * while not currently renting any.
 */
public class RentingVehicleException extends Exception {
    
    /**
     * creates a  NoVehicleRentingException with a given message 
     * @param message the given message 
     */
    public RentingVehicleException(String message) {
        super(message);
    } 

}
