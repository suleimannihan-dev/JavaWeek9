package main;
import java.util.Map;

public interface RaceResult {
    void recordResults(String raceName, Map<Driver, Integer> standings); 
    Map<Driver, Integer> getResults(); 
    String getRaceName(); 
}