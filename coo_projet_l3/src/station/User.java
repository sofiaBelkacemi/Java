package station;

import station.vehicle.Vehicle;

/**
 * a class for a user of a rental station 
 */
public class User {

    private static int cpt = 0; // Used to generate unique user IDs

    private int id;
    private String name;
    private String surname;
    private double money;
    private Vehicle vehicle;

    /**
     * Creates a user with the given name and initial amount of money.
     *
     * @param name the user's name
     *@param surname the user's surname 
     * @param money the initial amount of money
     */
    public User(String name, String surname ,double money) {
        this.name = name;
        this.money = money;
        this.id = cpt++;
        this.surname=surname;
    }

    /**
     * Returns the user's name.
     *
     * @return the user's name
     */
    public String getName() {
        return this.name;
    }
    /**
     * Returns the user's surname.
     *
     * @return the user's surname
     */
    public String getSurname() {
        return this.surname;
    }

    /**
     * return the user's id.
     *
     * @return the user id
     */
    public int getId(){
        return this.id;
    }

    /**
     * Returns the amount of money owned by the user.
     *
     * @return the user's money
     */
    public double getMoney() {
        return this.money;
    }

    /**
     * return the user's rented vehicle 
     * @return the user's vehicle
     */
    public Vehicle getVehicle(){
        return this.vehicle;
    } 


    /**
     * set this user's money to a given amount
     *@param money the given amount of money 
     */
    public void setMoney(double money){
        this.money=money;
    } 


    /**
     * Decreases the user's money by the given amount.
     *
     * @param money the amount to subtract from the user's earnings
     */
    public void pay(double money) {
        this.money -= money;
    }

    /**
     * Indicates whether the user is currently renting a vehicle.
     *
     * @return true if the user is renting a vehicle, false if not
     */
    public boolean isCurrentlyRenting() {
        return this.vehicle != null;
    }

    /**
     * Assigns a rented vehicle to the user.
     *
     * @param vehicle the rented vehicle
     *@throws RentingVehicleException if the user is already renting a vehicle or if he doesn't have enough money
     */
    public void rent(Vehicle vehicle) throws RentingVehicleException{
        if(this.isCurrentlyRenting()){
            throw new RentingVehicleException("User is already renting a vehicle");
        } 
        
        if (this.money <vehicle.totalCost()){
                throw new RentingVehicleException("User doesn't have enough money");
    
        }
        
        this.vehicle = vehicle;
        this.pay(vehicle.totalCost());
    }

    /**
     * Returns the rented vehicle.
     *
     * @return the vehicle  rented by the user
     * @throws RentingVehicleException if the user is not renting any vehicle
     */
    public Vehicle returnVehicle() throws RentingVehicleException {
        if (isCurrentlyRenting()) {
            Vehicle result = this.vehicle;
            this.vehicle = null;    
            return result;
        }
        throw new RentingVehicleException("User is not renting any vehicle");
    }

    /**
     * a string description of the user 
     *@return a string description of the user 
     */
    public String toString(){
        return "User{id= "+this.id + "," +this.name+ "," +this.surname+", money= "+this.money+'}';
    }

    /**
     * return true if the user can rent a given vehicle , false if not 
     *@param v the given vehicle
     *@return   true if the user can rent the given vehicle , false if not 
     */
    public boolean canRent(Vehicle v){
        return (!(this.isCurrentlyRenting()) && (this.money>=v.totalCost() ));
    } 


}