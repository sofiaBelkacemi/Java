package station;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import station.vehicle.*;
import station.visitor.*;

public class Rentmain {

    public static void main(String[] args) {

        Time time = new Time();
        Random random = new Random();

        // ControlCenter (singleton)
        ControlCenter controlCenter = ControlCenter.getInstance();

        // Mechanic
        Mechanic mechanic = new Mechanic();

        // Stations
        RentalStation s1 = new RentalStation(time);
        RentalStation s2 = new RentalStation(time);
        RentalStation s3 = new RentalStation(time);

        controlCenter.addStation(s1);
        controlCenter.addStation(s2);
        controlCenter.addStation(s3);

        controlCenter.setDistributionStrategy(new RoundRobinDistributionStrategy());
        
        s1.addObserver(controlCenter);
        s2.addObserver(controlCenter);
        s3.addObserver(controlCenter);


        // Bikes
        Vehicle v1 = new SimpleBike(time);
        Vehicle v2 = new ElectricBike(time);
        Vehicle v3 = new SimpleBike(time);
        Vehicle v4 = new Basket(new SimpleBike(time));
        Vehicle v5 = new Basket(new Bell(new ElectricBike(time)));
        Vehicle v6 = new SimpleBike(time);
        Vehicle v7 = new SimpleBike(time);

        s1.placeVehicle(v1);
        s1.placeVehicle(v2);
        s1.placeVehicle(v3);
        

        s2.placeVehicle(v4);
        s2.placeVehicle(v5);
        s2.placeVehicle(v6);

        s3.placeVehicle(v7);

        // Users
        double money1 = v1.totalCost()+ v2.totalCost()+ v4.totalCost();
        double money2 = v1.totalCost()+ v5.totalCost()+ v3.totalCost();
        User user1 = new User("Alice", "Dupont", money1);
        User user2 = new User("Toji", "Fushiguro", money2);



        System.out.println();
            System.out.println("INITIAL STATE OF THE STATIONS : \n");
            System.out.println(controlCenter.stationsDescription());

        
        // Simulation
        for (int i = 0; i < 10; i++) {

            System.out.println("=== Time " + time.getCurrentTime() + " ===");

            List<User> users = List.of(user1, user2);

            try {
                for (User user : users) {

                    int action = random.nextInt(3);

                    // 0 : rent
                    if (action == 0) {
                        boolean rented = false;
                        for (RentalStation s : controlCenter.getStations()) {
                            for (Vehicle v : new ArrayList<>(s.getVehicles())) {
                                if (user.canRent(v) && v.canBeRented()) {
                                    s.rentVehicle(user, v);
                                    rented = true;
                                    break;
                                }
                            }
                            if (rented) break;
                        }
                        if (!rented) {
                            System.out.println(user + " did nothing this turn");
                        }
                    }

                    // 1 : return
                    else if (action == 1) {
                        if (user.isCurrentlyRenting()) {
                            boolean returned = false;
                            for (RentalStation s : controlCenter.getStations()) {
                                if (!s.isFull()) {
                                    s.returnVehicle(user);
                                    returned = true;
                                    break;
                                }
                            }
                            if (!returned) {
                                System.out.println(user + " did nothing this turn");
                            }
                        } 
                        else {
                            System.out.println(user + " did nothing this turn");
                        }
                    }

                    // 2 : nothing
                    else if (action == 2) {
                        System.out.println(user + " did nothing this turn");
                    }

                    System.out.println();

                } 

            } catch (RentingVehicleException e) {
                System.out.println(e.getMessage());
            }

            // Maintenance
            for (RentalStation s : controlCenter.getStations()) {
                s.putInMaintenance(mechanic);
            }

            // Theft
            for (RentalStation s : controlCenter.getStations()) {
                if (s.aloneVehicle()) {
                    s.stealVehicle(new Thief());
                }
            }

            // Redistribution
            if (controlCenter.needsDistribution()) {
                System.out.println("Redistribution decided by the control center");
                controlCenter.distribute();
            }

            // State
            System.out.println("\nSTATE OF THE STATIONS :\n");
            System.out.println(controlCenter.stationsDescription());

            time.incrementTime();
            System.out.println();
        }

    }
}
