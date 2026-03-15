package main;

public class GravelCar extends RallyCar{
    private final double suspensionTravel;

    public GravelCar(String make, String model, int horsepower, double suspensionTravel) {
        super(make, model, horsepower);
        this.suspensionTravel = suspensionTravel;
    }

    //GETTER
    public double getSuspensionTravel() {
        return this.suspensionTravel;
    }

    // CALCULATE PERFORMANCE BASED ON GUESSING THE FORMULA
    @Override
    public double calculatePerformance() {
        return this.getHorsepower()/this.suspensionTravel;
    }
}
