package main;

import java.util.List;
import java.util.Map;

public interface RaceResult {
    String getRaceName();
    void addDriverResult(Driver driver, int position, int points);
    List<Map.Entry<Driver, Integer>> getSortedResults();
}