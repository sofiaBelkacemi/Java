package station;

import java.util.*;

import station.vehicle.Vehicle;
public class ControlCenter implements StationObserver {
    private static ControlCenter uniqueInstance;
    private List<RentalStation> stations;
    private DistributionStrategy distribution ;
    private Time time;

    /**
     * 
     */
    private ControlCenter() {
        this.stations = new ArrayList<>();
        
       // this.distribution= new  ;

    }
    public static ControlCenter getInstance(Time time) {
        if(uniqueInstance==null) {
            uniqueInstance= new ControlCenter();
        }
        return uniqueInstance;
    }

    /**
     * sets the control centers time to a given time
     * @param time the a given time
     */
    public void setTime(Time time){
        this.time=time;
    } 


    @Override
    public void update(String message) {

        System.out.println("Latest updates :");
        System.out.println(message);
    
    }



    public void setDistributionStrategy(DistributionStrategy strat){
        this.distribution =strat ;

    } 


     
    /**
     * return the list of all of the stations's vehicles 
     * @return
     */
    public List<Vehicle> gatherVehicles(){
        List<Vehicle> vehicles = new ArrayList<>();
        for(RentalStation station : stations){
            if(!( station.isEmpty())){
                vehicles.addAll(station.getVehicles());
            } 
        } 

    return vehicles ;
    } 

    /**
     * distributes the gathered vehicles to the control center's rental staions 
     */
    public void distribute(){
        

    } 


    


}
    
