package main;

public class AsphaltCar extends RallyCar {
    private final double aerodynamicEfficiency;

    /**
     * Constructor for AsphaltCar
     * @param make Car manufacturer
     * @param model Car model name
     * @param horsepower Engine horsepower
     * @param aerodynamicEfficiency Aerodynamic efficiency coefficient, critical for asphalt performance
     */
    public AsphaltCar(String make, String model, int horsepower, double aerodynamicEfficiency) {
        super(make, model, horsepower);
        this.aerodynamicEfficiency = aerodynamicEfficiency;
    }

    /**
     * Calculate performance rating for asphalt surfaces
     * @return Asphalt performance rating
     */
    @Override
    public double calculatePerformance() {
        return getHorsepower() * 0.9 + aerodynamicEfficiency * 20;
    }
}