package main;

public abstract class RallyCar {
    private final String make;
    private final String model;
    private final int horsepower;

    /**
     * Constructor for RallyCar
     * @param make Car manufacturer
     * @param model Car model name
     * @param horsepower Engine horsepower
     */
    public RallyCar(String make, String model, int horsepower) {
        this.make = make;
        this.model = model;
        this.horsepower = horsepower;
    }

    /**
     * Abstract method to calculate car performance rating, to be implemented by subclasses
     * @return Performance rating as double
     */
    public abstract double calculatePerformance();

    // Getters
    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public int getHorsepower() {
        return horsepower;
    }
}