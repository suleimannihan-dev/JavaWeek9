//I used AI (Gemini) to help with errors and the source codes for support//
package main;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        ChampionshipManager manager = ChampionshipManager.getInstance(); 

        Driver ogier = new Driver("Sébastien Ogier", "France", new AsphaltCar("Toyota", "Yaris", 500)); 
        Driver rovanpera = new Driver("Kalle Rovanperä", "Finland", new GravelCar("Toyota", "Yaris", 500)); 
        
        manager.registerDriver(ogier); 
        manager.registerDriver(rovanpera); 

        Map<Driver, Integer> race1Standings = new LinkedHashMap<>();
        race1Standings.put(ogier, 25);
        ogier.addPoints(25);
        
        RallyRaceResult race1 = new RallyRaceResult();
        race1.recordResults("Rally Finland", race1Standings); 
        manager.addRaceResult(race1);

        System.out.println("===== CHAMPIONSHIP STANDINGS =====");
        manager.getDrivers().forEach(d -> 
            System.out.println(d.getName() + " (" + d.getCountry() + "): " + d.getTotalPoints())); 
            
        System.out.println("Average Points: " + 
            ChampionshipStatistics.calculateAveragePoints(manager.getDrivers())); 
    }
}
