package main;

public abstract class RallyCar {
    private final String make;
    private final String model;
    private final int horsepower;

    public RallyCar(String make,String model, int horsepower) {
        this.horsepower = horsepower;
        this.make = make;
        this.model = model;
    }

    public String getMake() {
        return this.make;
    }
    
    public String getModel() {
        return this.model;
    }

    public int getHorsepower() {
        return this.horsepower;
    }

    public abstract double calculatePerformance();
}
