package main;

import java.util.Map;

public interface RaceResult {
    public void recordResult(Driver driver,int points);

    public int getDriverPoints(Driver driver);

    public Map<Driver, Integer> getResults();
}
