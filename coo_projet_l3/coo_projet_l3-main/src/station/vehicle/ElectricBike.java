package station.vehicle;

import station.Time;

/**
 * class for ElectricBike
 */
public class ElectricBike extends Bike {
    private static float ELECTRICBIKEPRICE=0;

    /**
     * create an electric bike
    */
    public ElectricBike(Time time) {
        super(time);
        this.price+=ELECTRICBIKEPRICE;
        
    }


    /**
     * return a string representation of this electric bike
     *@return this electric bike's sring representation 
     */
    public String toString() {
        return  super.toString() +" Electric Bike";
    }

}
