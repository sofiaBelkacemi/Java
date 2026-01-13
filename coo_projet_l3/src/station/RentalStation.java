package station;
import java.util.*;
import station.vehicle.*;
import station.visitor.Mechanic;

/**
 * a class for a rental station
 */
public class RentalStation implements Observable {
    
    
    public static final int MAX_WITH_NO_INTERRACTION = 2;
    public static final int CAPACITYMIN = 10 ;
    //pour donner une capacité aléatoire entre 10 et 20
    private Random random;
    private static int compteur= 0;
    private int id ;
    private List<Vehicle> vehicles  ; // HashMap emplacements ?
    private int capacity ;
    private Time time;
    private int lastVisited ; //last time somethign happened in the station
    private StationObserver observer;

    /**
     * creates a rental station with an id , a random capacity and a given time
     *@param t the given time 
     */
    public RentalStation(Time t) {
        this.time=t;
        this.lastVisited=this.time.getCurrentTime();
        this.id = compteur ;
        compteur++;
        this.random=new Random() ;
        capacity= this.random.nextInt(11)+ CAPACITYMIN;

        this.vehicles= new ArrayList<>();


    }

    /**
     * return the rental station's id 
     * @return this rentl station's id 
     */
    public int getId() {
        return this.id;
    }

    /**
     * return the list of the rental station's vehicles 
     * @return this rental station's vehicles 
     */
    public List<Vehicle> getVehicles() {
        return this.vehicles;
    }

    /**
     * return the rental station max number of vehicles that it can contain
     * @return this rental station's capacity 
     */
    public int getCapacity() {
        return this.capacity;
    }

    /**
     * return the rental staion's time it was last visited 
     * @return this rental station's last visited time
     */
    public int getLastVisited(){
        return this.lastVisited;
    } 

    /**
     * return the rental station's time period
     * @return this rental station time period
     */
    public Time getTime(){
        return this.time;
    } 

    /**
     * changes the value of the rental station's capacity to a given one
     * @param i the given value 
     */
    public void setCapacity(int i){
        this.capacity=i;
    }

    /**
     * clears the station's list of vehicles 
     */
    public void clearStation(){
        this.vehicles.clear();
    } 
    

    /**
     * return true if the station reached its max capacity of vehicles, false if not 
     * @return true if the station is full , false if not
     */
    public boolean isFull(){
        return vehicles.size()==this.capacity;
    } 

    /**
     * return true if the station has no vehicle, false if not 
     * @return true if the station is empty , false if not
     */
    public boolean isEmpty(){
        return vehicles.size()==0;
    } 

    /**
     * sets the given observer as the observable's observer 
     * @param o the given observer 
     */
    public void addObserver(StationObserver o){ 
        this.observer=o; 

    } 
    
    /**
     * removes the observable's observer
     */
    public void removeObserver(){ 
        this.observer=null; 

    } 

    /**
     * return true if the rental station is full or empty more than two periodes of time
     * 
     * @return true if the rental station needs distribution
     */
    public boolean needsDistribution(){
        return (this.isEmpty()|| this.isFull() ) && (this.time.getCurrentTime() - this.lastVisited > MAX_WITH_NO_INTERRACTION); 
    } 



    /**
     * return true if the length of this rental station's list of vehicle is inferior than the capacity,false if not
     * @return true if there is still place in this rental station's list of vehicles , false if not
    */
    public boolean canAddVehicle(){
        return this.vehicles.size()<this.capacity;
    }

    /**
     * add given vehicle to the rental station's list of vehicles
     * @param v the given vehicle
     * 
     */
    public void placeVehicle(Vehicle v) {
        this.vehicles.add(v);

    }

    /**
     * returns true if the station has only one vehicle and the vahicle hasn't been rented for  MAX_WITHOUT_RENT or more
     *@return  true if the station has only one vehicle and the vahicle hasn't been rented for  MAX_WITHOUT_RENT or more, false if not
     */
    public boolean aloneVehicle(){
        return (this.vehicles.size()==1)&& this.vehicles.get(0).tooLongWithoutRent();
    } 

    /**
     * removes the vehicle stolen by the given thief from the list of the rental station 
     *@param t the given thief  
     */
    public void stealVehicle(Thief t){
        Vehicle stolenV = this.vehicles.get(0);
        this.vehicles.remove(stolenV);
        t.steal(stolenV);
        this.notifyObserver(t.descriptionTheft()+" from Station "+this.id);

    } 

    /**
     * adds a returned vehicle to the rental station's list of vehicles
     * @param u the user returning the previously rented vehicle 
     * @throws RentingVehicleException if the user hasn't previously rented a vehicle 
     */
    public void returnVehicle(User u) throws RentingVehicleException{
        Vehicle v = u.returnVehicle();
        v.returnV();
        this.lastVisited= this.time.getCurrentTime();
        this.notifyObserver(u.toString()+ " returned the previously rented vehicle "+v.getId()+" from Station "+this.id+" !");
        this.vehicles.add(v);

    } 

    /**
     * puts a vehicle in maintenaces if it needs it  and calls a given mechanic 
     * @param m the given mechanic
     */
    public void putInMaintenance(Mechanic m){
        for(Vehicle v : this.vehicles){
            if(v.needsMaintenance()){
                v.accept(m);
                this.notifyObserver(v.toString()+ " is put in maintenance");
            } 
        } 

    }  

    /**
     * fix the station's vehicles that've been in maintenance 1 cycle of time 
     */
    public void fix(){
        for(Vehicle v : this.vehicles){
            if(v.isInMaintenance() & v.finishedMaintenance()){
               v.fix();
               this.notifyObserver(v.toString()+ " finished maintenance , availlable again");
            } 
        }
    }
    
    /**
     * rents the station's given vehicle to a given user 
     * @param u the given user
     *@param v the given vehicle
     * @throws RentingVehicleException if the user can't rent the vehicle 
     */
    public void rentVehicle(User u, Vehicle v) throws RentingVehicleException{
        u.rent(v);
        v.rent();
        this.lastVisited= this.time.getCurrentTime();
        this.notifyObserver(u.toString()+ " rented vehicle "+v.getId()+" from Station "+this.id);
        this.vehicles.remove(v);
    } 
    /**
     * notify the station's control center of the latest updates
     *@param m message discribing the latest updates  
     */
    @Override
    public void notifyObserver(String m) {
        this.observer.update(m);
    }



    /**
     * a dscription for the rental station and its vehicles 
     * @return a dscription for the rental station and its vehicles 
     */
    public String description() {
        String res;
        res="Station "+this.id +" ["+ vehicles.size()+"/"+ this.capacity +" vehicles]\n";
        if (vehicles.isEmpty()) {
            res+="  No vehicles\n";
        } 
        else {
            for (Vehicle v : vehicles) {
                res+= "  - "+v.toString()+ "\n";
            }
        }
        return res;
    }


   

    
    

    



}
