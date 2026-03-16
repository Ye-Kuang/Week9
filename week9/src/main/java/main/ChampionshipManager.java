package main;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ChampionshipManager {
    // Static instance for Singleton pattern, strictly follows course material
    private static ChampionshipManager instance;
    private final List<Driver> registeredDrivers;
    private final List<RaceResult> completedRaces;

    /**
     * Private constructor to prevent external instantiation, core of Singleton pattern
     */
    private ChampionshipManager() {
        this.registeredDrivers = new ArrayList<>();
        this.completedRaces = new ArrayList<>();
    }

    /**
     * Static method to get the single instance of ChampionshipManager
     * @return The only ChampionshipManager instance
     */
    public static ChampionshipManager getInstance() {
        if (instance == null) {
            instance = new ChampionshipManager();
        }
        return instance;
    }

    /**
     * Register a driver to the championship
     * @param driver Driver to register
     */
    public void registerDriver(Driver driver) {
        registeredDrivers.add(driver);
    }

    /**
     * Add a completed race result to the championship
     * @param raceResult Completed race result
     */
    public void addRaceResult(RaceResult raceResult) {
        completedRaces.add(raceResult);
    }

    // Getters
    public List<Driver> getRegisteredDrivers() {
        return new ArrayList<>(registeredDrivers);
    }

    public List<RaceResult> getCompletedRaces() {
        return new ArrayList<>(completedRaces);
    }

    // Static methods as per task requirements
    /**
     * Static method to get championship standings sorted by total points descending
     * @return Sorted list of drivers
     */
    public static List<Driver> getChampionshipStandings() {
        List<Driver> drivers = getInstance().getRegisteredDrivers();
        drivers.sort(Comparator.comparingInt(Driver::getTotalPoints).reversed());
        return drivers;
    }

    /**
     * Static method to find the current leading driver
     * @return Leading driver, or null if no drivers
     */
    public static Driver getLeadingDriver() {
        List<Driver> standings = getChampionshipStandings();
        return standings.isEmpty() ? null : standings.get(0);
    }

    /**
     * Static method to calculate total championship points across all drivers
     * @return Total championship points
     */
    public static int getTotalChampionshipPoints() {
        return getInstance().getRegisteredDrivers().stream()
                .mapToInt(Driver::getTotalPoints)
                .sum();
    }
}