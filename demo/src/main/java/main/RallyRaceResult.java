package main;
import java.util.Map;

public class RallyRaceResult implements RaceResult {
    private String raceName;
    private Map<Driver, Integer> standings;

    @Override
    public void recordResults(String raceName, Map<Driver, Integer> standings) {
        this.raceName = raceName; 
        this.standings = standings; 
    }

    @Override
    public Map<Driver, Integer> getResults() { return standings; } 

    @Override
    public String getRaceName() { return raceName; } 
}
