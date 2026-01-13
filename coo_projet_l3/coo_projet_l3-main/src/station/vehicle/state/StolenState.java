package station.vehicle.state ;

import station.vehicle.Vehicle;

public class StolenState extends State {

    
    public StolenState(Vehicle vehicle) {
        super(vehicle);
    }
    
   @Override 
    public void steal() throws IllegalStateException {
        throw new IllegalStateException("Impossible : vehicle is already  stolen");

        
    }

    @Override
    public void rent() throws IllegalStateException  {
        throw new IllegalStateException("Impossible : vehicle is stolen");
        
    }

    @Override
    public void returnV() throws IllegalStateException {
        throw new IllegalStateException("Impossible : vehicle is stolen");
 }

    @Override
    public void inMaintenance()throws IllegalStateException  {
        throw new IllegalStateException("Impossible : vehicle is stolen"); 
}

    @Override
    public void fix() throws IllegalStateException {
        throw new IllegalStateException("Impossible : vehicle is stolen");
 }

    @Override
    public String toString() {
        return this.vehicle.toString()+ " is stolen" ;
    }


    
}