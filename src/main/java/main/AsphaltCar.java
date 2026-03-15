package main;

public class AsphaltCar extends RallyCar{
    private final double downforce;

    public AsphaltCar(String make, String model, int horsepower, double downforce) {
        super(make, model, horsepower);
        this.downforce = downforce;
    }

    //GETTER
    public double getDownforce() {
        return this.downforce;
    }

    // CALCULATE PERFORMANCE BASED ON GUESSING THE FORMULA
    @Override
    public double calculatePerformance() {
        return this.getHorsepower()/this.downforce;
    }
}
