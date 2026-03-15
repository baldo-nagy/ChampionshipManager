package main;

import java.util.List;


public class ChampionshipStatistics {

    //CALCULATING THE AVERAGE POINTS OVER THE RACES
    public static double calculateAvaragePointsPerDriver(List<Driver> drivers) {
        double sum = 0.0;
        int totalDrivers = 0;
        for (Driver driver : drivers) {
            sum += driver.getPoints();
            totalDrivers ++;
        }
        return sum/ totalDrivers;
    }

    //FIND BEST COUNTRY
    public static String findMostSuccessfulCountry(List<Driver> drivers) {
        return ChampionshipManager.getLeadingDriver().getCountry();
    }

    //CALCULATE TOTAL RACES HELD
    public static int getTotalRacesHeld() {
        return ChampionshipManager.totalRaces;
    }
}
