package main;
import java.util.*;

public class ChampionshipStatistics {
    public static double calculateAveragePoints(List<Driver> drivers) {
        if (drivers.isEmpty()) return 0; 
        return (double) calculateTotalPoints(drivers) / drivers.size(); 
    }

    public static int calculateTotalPoints(List<Driver> drivers) {
        return drivers.stream().mapToInt(Driver::getTotalPoints).sum(); 
    }

    public static String findMostSuccessfulCountry(List<Driver> drivers) {
        return drivers.stream()
            .collect(java.util.stream.Collectors.groupingBy(Driver::getCountry, 
                     java.util.stream.Collectors.summingInt(Driver::getTotalPoints)))
            .entrySet().stream()
            .max(Map.Entry.comparingByValue())
            .map(Map.Entry::getKey).orElse("N/A"); 
    }

    public static int countTotalRaces(List<RaceResult> results) {
        return results.size(); 
    }
}