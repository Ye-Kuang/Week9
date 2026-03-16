package main;

public class GravelCar extends RallyCar {
    private final double suspensionTravel;

    /**
     * Constructor for GravelCar
     * @param make Car manufacturer
     * @param model Car model name
     * @param horsepower Engine horsepower
     * @param suspensionTravel Suspension travel in mm, critical for gravel performance
     */
    public GravelCar(String make, String model, int horsepower, double suspensionTravel) {
        super(make, model, horsepower);
        this.suspensionTravel = suspensionTravel;
    }

    /**
     * Calculate performance rating for gravel surfaces
     * @return Gravel performance rating
     */
    @Override
    public double calculatePerformance() {
        return getHorsepower() * 0.7 + suspensionTravel * 2.5;
    }
}