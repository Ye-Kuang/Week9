package main;

public class Driver {
    private final String name;
    private final String country;
    private int totalPoints;
    private RallyCar assignedCar;

    /**
     * Constructor for Driver
     * @param name Driver's full name
     * @param country Driver's country
     */
    public Driver(String name, String country) {
        this.name = name;
        this.country = country;
        this.totalPoints = 0;
        ChampionshipStatistics.incrementTotalDrivers();
    }

    /**
     * Add points to the driver's total championship points
     * @param points Points to add
     */
    public void addPoints(int points) {
        this.totalPoints += points;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public int getTotalPoints() {
        return totalPoints;
    }

    public RallyCar getAssignedCar() {
        return assignedCar;
    }

    /**
     * Assign a car to the driver, follows Dependency Inversion Principle (depends on abstract RallyCar)
     * @param assignedCar RallyCar instance to assign
     */
    public void setAssignedCar(RallyCar assignedCar) {
        this.assignedCar = assignedCar;
    }
}