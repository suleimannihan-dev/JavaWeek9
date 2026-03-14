package main;
import java.util.ArrayList;
import java.util.List;

public class ChampionshipManager {
    private static ChampionshipManager instance; 
    private List<Driver> drivers = new ArrayList<>(); 
    private List<RaceResult> raceResults = new ArrayList<>(); 

    private ChampionshipManager() {} 

    public static ChampionshipManager getInstance() {
        if (instance == null) {
            instance = new ChampionshipManager(); 
        }
        return instance;
    }

    public void registerDriver(Driver driver) {
        drivers.add(driver); 
    }

    public void addRaceResult(RaceResult result) {
        raceResults.add(result); 
    }

    public List<Driver> getDrivers() { return drivers; }
    public List<RaceResult> getRaceResults() { return raceResults; }
}
