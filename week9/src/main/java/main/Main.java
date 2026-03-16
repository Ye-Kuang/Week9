package main;

import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        // 1. Get singleton ChampionshipManager instance
        ChampionshipManager championship = ChampionshipManager.getInstance();

        // 2. Create cars (demonstrate Open/Closed & Liskov Substitution Principles)
        RallyCar gravelCar = new GravelCar("Toyota", "GR Yaris Rally1", 550, 15.4);
        RallyCar asphaltCar = new AsphaltCar("Toyota", "GR Yaris Rally1", 500, 1.1);

        // 3. Create and register drivers
        Driver ogier = new Driver("Sébastien Ogier", "France");
        Driver rovanpera = new Driver("Kalle Rovanpera", "Finland");
        Driver tanak = new Driver("Ott Tanak", "Estonia");
        Driver neuville = new Driver("Thierry Neuville", "Belgium");

        championship.registerDriver(ogier);
        championship.registerDriver(rovanpera);
        championship.registerDriver(tanak);
        championship.registerDriver(neuville);

        // 4. Simulate Race 1: Rally Finland (Gravel surface)
        ogier.setAssignedCar(gravelCar);
        rovanpera.setAssignedCar(gravelCar);
        tanak.setAssignedCar(gravelCar);
        neuville.setAssignedCar(gravelCar);

        RaceResult rallyFinland = new RallyRaceResult("Rally Finland (Jyvaskyla)");
        rallyFinland.addDriverResult(ogier, 1, 25);
        rallyFinland.addDriverResult(tanak, 2, 18);
        rallyFinland.addDriverResult(rovanpera, 3, 15);
        rallyFinland.addDriverResult(neuville, 4, 12);
        championship.addRaceResult(rallyFinland);

        // 5. Simulate Race 2: Monte Carlo Rally (Asphalt surface) - demonstrate car switching
        ogier.setAssignedCar(asphaltCar);
        rovanpera.setAssignedCar(asphaltCar);
        tanak.setAssignedCar(asphaltCar);
        neuville.setAssignedCar(asphaltCar);

        RaceResult monteCarlo = new RallyRaceResult("Monte Carlo Rally (Monaco)");
        monteCarlo.addDriverResult(rovanpera, 1, 25);
        monteCarlo.addDriverResult(neuville, 2, 18);
        monteCarlo.addDriverResult(ogier, 3, 15);
        monteCarlo.addDriverResult(tanak, 4, 12);
        championship.addRaceResult(monteCarlo);

        // 6. Generate output exactly matching the task example format
        // Championship Standings
        List<Driver> standings = ChampionshipManager.getChampionshipStandings();
        for (int i = 0; i < standings.size(); i++) {
            Driver driver = standings.get(i);
            System.out.printf("%d. %s (%s): %d points %n", i+1, driver.getName(), driver.getCountry(), driver.getTotalPoints());
        }

        // Championship Leader
        System.out.println("\n===== CHAMPIONSHIP LEADER =====");
        Driver leader = ChampionshipManager.getLeadingDriver();
        System.out.printf("%s with %d points %n", leader.getName(), leader.getTotalPoints());

        // Championship Statistics
        System.out.println("\n===== CHAMPIONSHIP STATISTICS =====");
        System.out.printf("Total Drivers: %d %n", ChampionshipStatistics.getTotalDriversRegistered());
        String avgPoints = String.format("%.2f", ChampionshipStatistics.calculateAveragePointsPerDriver()).replace('.', ',');
        System.out.printf("Total Races: %d Average Points Per Driver: %s %n", ChampionshipStatistics.getTotalRacesHeld(), avgPoints);
        System.out.printf("Most Successful Country: %s Total Championship Points: %d %n", ChampionshipStatistics.findMostSuccessfulCountry(), ChampionshipManager.getTotalChampionshipPoints());

        // Race Results
        System.out.println("\n===== RACE RESULTS =====");
        for (RaceResult race : championship.getCompletedRaces()) {
            System.out.println();
            System.out.printf("Race: %s %n", race.getRaceName());
            List<Map.Entry<Driver, Integer>> results = race.getSortedResults();
            for (int i = 0; i < results.size(); i++) {
                Map.Entry<Driver, Integer> result = results.get(i);
                System.out.printf("Position %d: %s - %d points %n", i+1, result.getKey().getName(), result.getValue());
            }
        }

        // Car Performance Ratings
        System.out.println("\n===== CAR PERFORMANCE RATINGS =====");
        System.out.println();
        System.out.printf("Gravel Car Performance: %.1f %n", gravelCar.calculatePerformance());
        System.out.printf("Asphalt Car Performance: %.1f %n", asphaltCar.calculatePerformance());
    }
}