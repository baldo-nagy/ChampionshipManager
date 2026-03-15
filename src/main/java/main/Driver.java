package main;

public class Driver {
    private final String name;
    private final String country;
    private int points;
    private RallyCar car;

    public Driver(String name,String country,int points, RallyCar car) {
        this.car = car;
        this.country = country;
        this.name = name;
        this.points = points;
        }

    //GETTERS
    public String getName() {
        return this.name;
    }
    public String getCountry() {
        return this.country;
    }
    public RallyCar getCar() {
        return this.car;
    }
    public int getPoints() {
        return this.points;
    }

    //SETTER
    public void setCar(RallyCar car) {
        this.car = car;
    }

    //ADDING POINTS
    public void addPoints(int points) {
        this.points += points;
    }
}
