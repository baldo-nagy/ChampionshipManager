package main;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ChampionshipManager {
    private static ChampionshipManager instance;
    private final List<Driver> drivers;
    private final List<RallyRaceResult> races;
    public static int totalDrivers;
    public static int totalRaces;

    //CONSTRACTOR
    private ChampionshipManager() {
        this.drivers = new ArrayList<>();
        this.races = new ArrayList<>();
    }
    //SINGELTON INSTANCE CREATION
    public static ChampionshipManager getInstance() {
        if (instance == null) {
            instance = new ChampionshipManager();
        }
        return instance;
    }

    //REGISTERING DRIVERS
    public void registerDriver(Driver driver) {
        drivers.add(driver);
        ChampionshipManager.totalDrivers ++;
    }

    //ADDING THE RESULT OF THE RACE TO THE RACES LIST
    public void addRaceResult(RallyRaceResult result) {
        races.add(result);
        ChampionshipManager.totalRaces ++;
    }

    //CREATEING THE SORTED DRIVER STANDINGS OVER ALL THE RACES
    public static List<Driver> getDriverStandings() {
        List<Driver> sortedDrivers = new ArrayList<>(getInstance().drivers);
        // use Collections.sort() with a custom Comparator
        Collections.sort(sortedDrivers, new Comparator<Driver>() {
            @Override
            public int compare(Driver d1, Driver d2) {
                //compare
                return Integer.compare(d2.getPoints(), d1.getPoints());
            }
        });
        // return the sorted list
        return sortedDrivers;
    }

    //tAKING THE FIRST POSITION OF THE STANDINGS
    public static Driver getLeadingDriver() {
        return getDriverStandings().get(0);
    }

    //SUMMING THE POINTS OF THE WHOLE CHAMPIONSHIP
    public static int getTotalChampionshipPoints() {
        int totalPoints = 0;
        for (Driver driver : ChampionshipManager.getInstance().drivers) {
            totalPoints += driver.getPoints();
        }
        return totalPoints;
    }
}
