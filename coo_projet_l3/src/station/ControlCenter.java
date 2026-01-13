package station;

import java.util.*;

import station.vehicle.Vehicle;
public class ControlCenter implements StationObserver {
    private static ControlCenter uniqueInstance;
    private List<RentalStation> stations;
    private DistributionStrategy distribution ;
    

    /**
     * builds a control station
     */
    private ControlCenter() {
        this.stations = new ArrayList<>();
        this.distribution= null;

    }

    /**
     * return the instance of control station
     * @return the instance of this controlCenter
     */
    public static ControlCenter getInstance() {
        if(uniqueInstance==null) {
            uniqueInstance= new ControlCenter();
        }
        return uniqueInstance;
    }


    /**
     * returns the control center's list of station
     * @return the control center's list of station
     */
    public List<RentalStation> getStations(){
        return this.stations;
    } 

    


    /**
     * displays a given message
     * @param message the given message
     */
    public void update(String message) {

        System.out.println(message);
        System.out.println();
    
    }


    /**
     * sets the control center's  distribution strategy to a given  strategy
     * @param strat the given strategy
     */
    public void setDistributionStrategy(DistributionStrategy strat){
        this.distribution =strat ;

    } 
    /**
     * adds a given station to its list of stations
     * @param station the given station
     */
    public void addStation(RentalStation station){
        this.stations.add(station);

    } 

    /**
     * removes a given station to its list of stations
     * @param station the given station
     */
    public void removeStation(RentalStation station){
        this.stations.remove(station);
    } 

     
    /**
     * return the list of all of the stations's vehicles 
     * @return the list of all of the stations's vehicles
     */
    public List<Vehicle> gatherVehicles(){
        List<Vehicle> vehicles = new ArrayList<>();
        for(RentalStation station : stations){
            if(!( station.isEmpty())){
                vehicles.addAll(station.getVehicles());
                station.clearStation();
            } 
        } 

    return vehicles ;
    } 

    /** 
     * returns true if there is at least  one station that needs redistribution , false if not
     *@return  true if there is at least  one station that needs redistribution , false if not
     */
    public boolean needsDistribution(){
        for (RentalStation rentalStation : stations) {
            if (rentalStation.needsDistribution()){
                return true;
            } 
        }
        return false;

    } 

    /**
     * distributes all the gathered vehicles to the all control center's rental staions 
     */
    public void distribute(){

        this.distribution.distribute(this.stations, this.gatherVehicles());


    } 


    /**
     * returns a description for all the control center's stattions and their vehicles
     * @return a description for all the control center's stattions and their vehicles
     */
    public String stationsDescription(){
        String res ="";
        for(RentalStation r : this.stations){
            res += r.description()+("\n");
        } 

        return res;

    } 



    


}
    