package main;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ChampionshipStatistics {
    // Static class-level data members, shared across all instances (per course static definition)
    private static int totalDrivers = 0;
    private static int totalRaces = 0;

    // Private constructor to prevent instantiation of utility class
    private ChampionshipStatistics() {}

    /**
     * Increment total driver count, called when a new Driver is created
     */
    public static void incrementTotalDrivers() {
        totalDrivers++;
    }

    /**
     * Increment total race count, called when a new RaceResult is created
     */
    public static void incrementTotalRaces() {
        totalRaces++;
    }

    /**
     * Static method to calculate average points per driver
     * @return Average points as double
     */
    public static double calculateAveragePointsPerDriver() {
        if (totalDrivers == 0) return 0.0;
        return (double) ChampionshipManager.getTotalChampionshipPoints() / totalDrivers;
    }

    /**
     * Static method to find the most successful country (highest total points)
     * @return Country name, or "N/A" if no drivers
     */
    public static String findMostSuccessfulCountry() {
        List<Driver> drivers = ChampionshipManager.getInstance().getRegisteredDrivers();
        if (drivers.isEmpty()) return "N/A";

        Map<String, Integer> countryPoints = new HashMap<>();
        for (Driver driver : drivers) {
            countryPoints.put(driver.getCountry(),
                    countryPoints.getOrDefault(driver.getCountry(), 0) + driver.getTotalPoints());
        }

        return countryPoints.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed()
                        .thenComparing(Map.Entry.comparingByKey()))
                .findFirst()
                .get()
                .getKey();
    }

    /**
     * Static method to get total number of races held
     * @return Total race count
     */
    public static int getTotalRacesHeld() {
        return totalRaces;
    }

    /**
     * Static method to get total number of registered drivers
     * @return Total driver count
     */
    public static int getTotalDriversRegistered() {
        return totalDrivers;
    }
}