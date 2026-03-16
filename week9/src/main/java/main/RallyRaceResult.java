package main;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RallyRaceResult implements RaceResult {
    private final String raceName;
    private final Map<Driver, Integer> driverPoints;

    /**
     * Constructor for RallyRaceResult
     * @param raceName Name of the rally race
     */
    public RallyRaceResult(String raceName) {
        this.raceName = raceName;
        this.driverPoints = new HashMap<>();
        ChampionshipStatistics.incrementTotalRaces();
    }

    @Override
    public String getRaceName() {
        return raceName;
    }

    @Override
    public void addDriverResult(Driver driver, int position, int points) {
        driverPoints.put(driver, points);
        driver.addPoints(points);
    }

    @Override
    public List<Map.Entry<Driver, Integer>> getSortedResults() {
        List<Map.Entry<Driver, Integer>> sortedList = new ArrayList<>(driverPoints.entrySet());
        sortedList.sort((a, b) -> b.getValue().compareTo(a.getValue()));
        return sortedList;
    }
}