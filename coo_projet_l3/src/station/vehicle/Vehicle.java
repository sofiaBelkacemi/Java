package station.vehicle ;
import station.vehicle.state.*;
import station.*;
import station.visitor.*;
import java.util.*;

/**
 * abstract class for vehicle
 */

public abstract class Vehicle {
    protected static int compteur= 0; // for initializing the id
    protected int id ;
    
    protected int nbUses ; 
    protected double price ;
    protected State state ;
    protected int nbUsesMax ;
    private Random random;

    protected Time time ;
    public static final int  MAINTENANCE_TIME = 1  ;
    protected int maintenanceStart;
    protected int lastUsed;
    public static final int MAX_WITHOUT_RENT = 2;




    /**
     * creates a new vehicle with an id , a number of uses and a given time
     *@param time the given time  
     */
    public Vehicle(Time time) {
        this.id = compteur ;
        this.nbUses=0;
        compteur++;
        this.state= new AvailableState(this);
        this.random = new Random() ;
        this.nbUsesMax= random.nextInt(10)+ 1;

        this.time = time;
        this.maintenanceStart=0;
        this.lastUsed= time.getCurrentTime();
    }
    
    /**
     * return this vehicle's id
     * @return the vehicle's id
     */
    public int getId() {
        return id;
    }
    
    /**
     * return this vehicle's number of uses
     * @return the vehicle's number of uses
     */
    public int getNbUses() {
        return nbUses;
    }
    
    /**
     * return the state of this vehicle
     * @return this vehicle's state 
     */
    public State getState(){
        return this.state;
    }  
    

    /**
     * gets the vehicle's time
     *@return the vehicle's time 
     */
    public Time getTime(){
        return this.time;
    } 

    /**
     * gets the starting time of the vehicle's maintenance
     *@return the starting time of the vehicle's maintenance
     */
    public int getMaintenanceStart(){
        return this.maintenanceStart;
    } 

    /**
     * gets the last time the vehicle was used
     *@return the last time the vehicle was used
     */
    public int getLastUsed(){
        return this.lastUsed;
    }

    /**
     * set the maximum number of uses to a random int between 0 and 10
     *@param nbmax  the maximum number of uses
     */
    public  void setNbUsesMax(int nbmax){
         this.nbUsesMax= nbmax;
   
    }


    /**
     * return the number max of uses for this vehicle
     * @return this vehicle's max number of uses
     */
    public  int getNbUsesMax(){
        return this.nbUsesMax ;
    }

   
    /**
     * changes this vehicles number of uses to the given value
     * @param nbUse the given value
     */
    public void setNbUses(int nbUse) {
        this.nbUses = nbUse;
    }

    
    /**
     * increments the number of uses of this vehicle by 1
     */
    public void getsUsed(){
        this.nbUses++;
        
    } 

    /**
     * return true if this vehicle needs maintenance , false if not
     * @return true if this vehicle is in need of maintenance, false if not
     */
    public boolean needsMaintenance(){
        return this.nbUses >= this.getNbUsesMax();
    } 
    
    /**
     * return the total cost of this vehicle
     * @return the total cost of this vehicle
     */
    public double totalCost(){
        return this.price;

    }

    /**
     * return true if the vehicle can be rented , false if not
     *@return true if this vehicle can be rented , false if not 
     */
    public boolean canBeRented(){
        return (this.nbUses<this.nbUsesMax && this.state instanceof AvailableState);
    } 


    /**
     * return true if the vehicle is in maintenance , false if not
     * @return  true if the vehicle is in maintenance , false if not
     */
    public boolean isInMaintenance(){
        return this.state instanceof InMaintenanceState ;
    } 
    
    /**
     * rents the vehicle if possible and changes its state to RentedState
     */
    public void rent() {
        this.state.rent();
        this.getsUsed();
        this.lastUsed= time.getCurrentTime();

    }

    /**
     * steals the vehicle if possible and changes its state to StolenState
     */
    public void steal() {
        this.state.steal();
       
    }

    /**
     * returns the vehicle if possible and changes its state to AvailableState
     */
    public void returnV() {
        this.state.returnV();
        this.lastUsed= time.getCurrentTime();
    }

    /**
     * fixes the vehicle if possible and changes its state to AvailableState
     */
    public void fix() {
        this.state.fix();
        this.maintenanceStart=0;
    }

    /**
     * returns True if the vehicle is done with the maintenance
     *@return  True if the vehicle is done with the maintenance, false if not
     */
    public boolean finishedMaintenance(){
        return this.maintenanceStart+MAINTENANCE_TIME <= this.time.getCurrentTime();
    } 


    /** 
     * set the state of a vehicle
     *@param s the state given to a vehicle 
     */
    public void setState(State s) {
        this.state = s;
    }

    /** 
     * puts the vehicle in maintenance if possible,changes its state to InMaintenanceState and set the maintenance's starting time of a vehicle to the current time
     *
     */
    public void startMaintenance() {
        this.maintenanceStart = this.time.getCurrentTime();
        this.state.inMaintenance();
        this.nbUses=0;

    }

    /**
     * returns true if the vehicle is available and hasn't be rented for MAX_WITHOUT_RENT or more and false otherwise
     * @return true if the vehicle hasn't be rented for too long
     */
    public boolean tooLongWithoutRent(){
        return this.state.tooLongWithoutRent();
    } 
    

    /**
     * accepts a visit from a visitor
     *@param visitor the visitor 
     */
    public void accept(Visitor visitor){
        visitor.visitVehicle(this);
    } 

    /**
     * return a string representation of this vehicle  and it's id
     *@return this vehicle's string representation  
     */
    public String toString(){
        return "Vehicle "+ this.id;
    } 


 
    
}