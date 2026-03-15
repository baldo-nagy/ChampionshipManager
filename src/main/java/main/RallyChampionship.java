package main;

import java.util.List;


public class RallyChampionship 
{
    public static void main( String[] args )
    {

        //CREATE CHAMPIONSHIP MANAGER
        ChampionshipManager championshipManager = ChampionshipManager.getInstance();

        //CREATE CARS
        AsphaltCar asphaltCar = new AsphaltCar("4wheel", "extra", 600, 1.305);
        GravelCar gravelCar = new GravelCar("wroomwroom", "gigamega", 500 , 1.37);

        //CREATE DRIVERS
        Driver driver1 = new Driver("Tom Thompson", "England", 0, asphaltCar);
        Driver driver2 = new Driver("Jack Jackson", "Australia", 0, gravelCar);
        Driver driver3 = new Driver("Sam Samson", "USA", 0, gravelCar);
        Driver driver4 = new Driver("Lance Lanceson", "Russia", 0, asphaltCar);

        //REGISTER DRIVERS TO THE SYSTEM
        championshipManager.registerDriver(driver4);
        championshipManager.registerDriver(driver3);
        championshipManager.registerDriver(driver2);
        championshipManager.registerDriver(driver1);

        //FIRST RACE
        driver1.addPoints(10);
        driver3.addPoints(14);
        driver2.addPoints(19);
        driver4.addPoints(8);

        
        //CREATE RALLY RACE RESULTS
        RallyRaceResult results1 = new RallyRaceResult("Hungaroring", "Hungary");
        results1.recordResult(driver4, 8);
        results1.recordResult(driver1, 10);
        results1.recordResult(driver2, 19);
        results1.recordResult(driver3, 14);

        //RECORD THE RESULTS OF THE RACE
        championshipManager.addRaceResult(results1);

        //CHANGING CARS
        driver1.setCar(gravelCar);
        driver2.setCar(asphaltCar);

        //SECOND RACE
        driver1.addPoints(14);
        driver3.addPoints(9);
        driver2.addPoints(20);
        driver4.addPoints(10);

        //CREATE RALLY RACE RESULTS
        RallyRaceResult results2 = new RallyRaceResult("Denver", "USA");

        results2.recordResult(driver4, 10);
        results2.recordResult(driver1, 14);
        results2.recordResult(driver2, 20);
        results2.recordResult(driver3, 10);

        //GET DRIVER STANDINGS AFTER THE RACES
        List<Driver> standing = ChampionshipManager.getDriverStandings();

        //RECORD THE RESULTS OF THE RACE
        championshipManager.addRaceResult(results2);

        //DISPLAY 
        int position = 0;
        for (Driver driver : ChampionshipManager.getDriverStandings()) {
            System.out.println(++position+". "+driver.getName()+" ("+driver.getCountry()+"): "+driver.getPoints()+" points");
        }

        System.out.println("\n===== CHAMPIONSHIP LEADER =====\n"+ChampionshipManager.getLeadingDriver().getName()+" with "+ChampionshipManager.getLeadingDriver().getPoints()+" points");

        System.out.println("\n===== CHAMPIONSHIP STATISTICS =====");
        System.out.println("Total Drivers: "+ChampionshipManager.totalDrivers);
        System.out.println("Total Races: "+ChampionshipStatistics.getTotalRacesHeld());
        System.out.println("Average Points Per Driver: "+ChampionshipStatistics.calculateAvaragePointsPerDriver(standing));
        System.out.println("Most Successful Country: "+ChampionshipStatistics.findMostSuccessfulCountry(standing));
        System.out.println("Total Championship Points: "+ChampionshipManager.getTotalChampionshipPoints());

        //RACE RESULTS
        System.out.println("\n===== RACE RESULTS =====");

        //RACE 1
        System.out.println("Race: "+results1.getRaceName()+" ("+results1.getLocation()+")");
        int pos = 0;
        for (Driver driver : results1.getResults().keySet()) {
            System.out.println("Position "+(++pos)+": "+driver.getName()+" - "+results1.getResults().get(driver)+" points");
        }
        //RACE 2
        System.out.println("\nRace: "+results2.getRaceName()+" ("+results2.getLocation()+")");
        int pos2 = 0;
        for (Driver driver : results2.getResults().keySet()) {
            System.out.println("Position "+(++pos2)+": "+driver.getName()+" - "+results2.getResults().get(driver)+" points");
        }

        // CAR PERFORMANCE
        System.out.println("\n===== CAR PERFORMANCE RATINGS =====");
        System.out.println("Gravel Car Performance: "+gravelCar.calculatePerformance());
        System.out.println("Asphalt Car Performance: "+asphaltCar.calculatePerformance());
    }
}
